// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class p07 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public p07(Context context, xu4 xu4Var) {
        this.e = new d1(this, (byte) 10);
        if (context == null) {
            eg6.i("context must not be null");
            throw null;
        }
        this.a = context;
        if (xu4Var == null) {
            this.d = new xu4((Object) new ComponentName(context, getClass()), (byte) 14);
        } else {
            this.d = xu4Var;
        }
    }

    public n07 c(String str) {
        if (str != null) {
            return null;
        }
        eg6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract o07 d(String str);

    public o07 e(String str, String str2) {
        if (str == null) {
            eg6.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        eg6.i("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(uz6 uz6Var);

    public final void g(jr4 jr4Var) {
        z07.b();
        if (((jr4) this.n) != jr4Var) {
            this.n = jr4Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((d1) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(uz6 uz6Var) {
        z07.b();
        if (Objects.equals((uz6) this.h, uz6Var)) {
            return;
        }
        this.h = uz6Var;
        if (this.b) {
            return;
        }
        this.b = true;
        ((d1) this.e).sendEmptyMessage(2);
    }

    public abstract Object i(dv3 dv3Var, Context context);

    public abstract void j();

    public final boolean k() {
        return m() != null;
    }

    public final void l() {
        synchronized (this.d) {
            if (this.n == null) {
                return;
            }
            try {
                j();
            } catch (RemoteException e) {
                Log.e((String) this.e, "Could not finalize native handle", e);
            }
        }
    }

    public final Object m() {
        dv3 dv3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                dv3Var = dv3.c(this.a, dv3.c, (String) this.f);
            } catch (av3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    dv3Var = dv3.c(this.a, dv3.b, concat);
                } catch (av3 e) {
                    pze.a(e, "Error loading optional module %s", concat);
                    if (!this.b) {
                        String str = (String) this.h;
                        if (Log.isLoggable("Vision", 3)) {
                            Log.d("Vision", "Broadcasting download intent for dependency ".concat(str));
                        }
                        String str2 = (String) this.h;
                        Intent intent = new Intent();
                        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
                        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", str2);
                        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
                        this.a.sendBroadcast(intent);
                        this.b = true;
                    }
                    dv3Var = null;
                }
            }
            if (dv3Var != null) {
                try {
                    this.n = i(dv3Var, this.a);
                } catch (RemoteException | av3 e2) {
                    Log.e((String) this.e, "Error creating remote native handle", e2);
                }
            }
            boolean z = this.c;
            Object obj2 = this.n;
            if (z) {
                if (obj2 != null) {
                    Log.w((String) this.e, "Native handle is now available.");
                }
            } else if (obj2 == null) {
                Log.w((String) this.e, "Native handle not yet available. Reverting to no-op handle.");
                this.c = true;
            }
            return this.n;
        }
    }

    public p07(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}

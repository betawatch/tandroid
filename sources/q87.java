// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class q87 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public q87(Context context, jc5 jc5Var) {
        byte b = 10;
        this.e = new c1(this, b);
        if (context == null) {
            no6.j("context must not be null");
            throw null;
        }
        this.a = context;
        if (jc5Var == null) {
            this.d = new jc5(new ComponentName(context, getClass()), b);
        } else {
            this.d = jc5Var;
        }
    }

    public o87 c(String str) {
        if (str != null) {
            return null;
        }
        no6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract p87 d(String str);

    public p87 e(String str, String str2) {
        if (str == null) {
            no6.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        no6.j("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(v77 v77Var);

    public final void g(ww4 ww4Var) {
        z87.b();
        if (((ww4) this.n) != ww4Var) {
            this.n = ww4Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((c1) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(v77 v77Var) {
        z87.b();
        if (Objects.equals((v77) this.h, v77Var)) {
            return;
        }
        this.h = v77Var;
        if (this.b) {
            return;
        }
        this.b = true;
        ((c1) this.e).sendEmptyMessage(2);
    }

    public abstract Object i(kz3 kz3Var, Context context);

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
        kz3 kz3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                kz3Var = kz3.c(this.a, kz3.c, (String) this.f);
            } catch (hz3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    kz3Var = kz3.c(this.a, kz3.b, concat);
                } catch (hz3 e) {
                    yxg.a(e, "Error loading optional module %s", concat);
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
                    kz3Var = null;
                }
            }
            if (kz3Var != null) {
                try {
                    this.n = i(kz3Var, this.a);
                } catch (RemoteException | hz3 e2) {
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

    public q87(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}

// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class i17 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public i17(Context context, fj4 fj4Var) {
        this.e = new d1(this, (byte) 10);
        if (context == null) {
            ih6.i("context must not be null");
            throw null;
        }
        this.a = context;
        if (fj4Var == null) {
            this.d = new fj4((Object) new ComponentName(context, getClass()), (byte) 19);
        } else {
            this.d = fj4Var;
        }
    }

    public g17 c(String str) {
        if (str != null) {
            return null;
        }
        ih6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract h17 d(String str);

    public h17 e(String str, String str2) {
        if (str == null) {
            ih6.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        ih6.i("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(n07 n07Var);

    public final void g(nr4 nr4Var) {
        r17.b();
        if (((nr4) this.n) != nr4Var) {
            this.n = nr4Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((d1) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(n07 n07Var) {
        r17.b();
        if (Objects.equals((n07) this.h, n07Var)) {
            return;
        }
        this.h = n07Var;
        if (this.b) {
            return;
        }
        this.b = true;
        ((d1) this.e).sendEmptyMessage(2);
    }

    public abstract Object i(fv3 fv3Var, Context context);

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
        fv3 fv3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                fv3Var = fv3.c(this.a, fv3.c, (String) this.f);
            } catch (cv3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    fv3Var = fv3.c(this.a, fv3.b, concat);
                } catch (cv3 e) {
                    p0f.a(e, "Error loading optional module %s", concat);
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
                    fv3Var = null;
                }
            }
            if (fv3Var != null) {
                try {
                    this.n = i(fv3Var, this.a);
                } catch (RemoteException | cv3 e2) {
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

    public i17(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}

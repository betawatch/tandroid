// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class g27 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public g27(Context context, yl4 yl4Var) {
        this.e = new d1(this, (byte) 10);
        if (context == null) {
            hi6.j("context must not be null");
            throw null;
        }
        this.a = context;
        if (yl4Var == null) {
            this.d = new yl4((Object) new ComponentName(context, getClass()), (byte) 18);
        } else {
            this.d = yl4Var;
        }
    }

    public e27 c(String str) {
        if (str != null) {
            return null;
        }
        hi6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract f27 d(String str);

    public f27 e(String str, String str2) {
        if (str == null) {
            hi6.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        hi6.j("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(l17 l17Var);

    public final void g(ds4 ds4Var) {
        p27.b();
        if (((ds4) this.n) != ds4Var) {
            this.n = ds4Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((d1) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(l17 l17Var) {
        p27.b();
        if (Objects.equals((l17) this.h, l17Var)) {
            return;
        }
        this.h = l17Var;
        if (this.b) {
            return;
        }
        this.b = true;
        ((d1) this.e).sendEmptyMessage(2);
    }

    public abstract Object i(wv3 wv3Var, Context context);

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
        wv3 wv3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                wv3Var = wv3.c(this.a, wv3.c, (String) this.f);
            } catch (tv3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    wv3Var = wv3.c(this.a, wv3.b, concat);
                } catch (tv3 e) {
                    v2f.a(e, "Error loading optional module %s", concat);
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
                    wv3Var = null;
                }
            }
            if (wv3Var != null) {
                try {
                    this.n = i(wv3Var, this.a);
                } catch (RemoteException | tv3 e2) {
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

    public g27(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}

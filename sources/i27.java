// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class i27 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public i27(Context context, yl4 yl4Var) {
        this.e = new d1(this, (byte) 10);
        if (context == null) {
            ji6.j("context must not be null");
            throw null;
        }
        this.a = context;
        if (yl4Var == null) {
            this.d = new yl4((Object) new ComponentName(context, getClass()), (byte) 18);
        } else {
            this.d = yl4Var;
        }
    }

    public g27 c(String str) {
        if (str != null) {
            return null;
        }
        ji6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract h27 d(String str);

    public h27 e(String str, String str2) {
        if (str == null) {
            ji6.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        ji6.j("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(n17 n17Var);

    public final void g(ds4 ds4Var) {
        r27.b();
        if (((ds4) this.n) != ds4Var) {
            this.n = ds4Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((d1) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(n17 n17Var) {
        r27.b();
        if (Objects.equals((n17) this.h, n17Var)) {
            return;
        }
        this.h = n17Var;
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
                    x2f.a(e, "Error loading optional module %s", concat);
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

    public i27(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}

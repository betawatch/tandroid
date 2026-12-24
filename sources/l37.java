// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class l37 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public l37(Context context, gm3 gm3Var) {
        this.e = new d1(this, (byte) 10);
        if (context == null) {
            vi6.i("context must not be null");
            throw null;
        }
        this.a = context;
        if (gm3Var == null) {
            this.d = new gm3((Object) new ComponentName(context, getClass()), (byte) 21);
        } else {
            this.d = gm3Var;
        }
    }

    public j37 c(String str) {
        if (str != null) {
            return null;
        }
        vi6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract k37 d(String str);

    public k37 e(String str, String str2) {
        if (str == null) {
            vi6.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        vi6.i("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(q27 q27Var);

    public final void g(ds4 ds4Var) {
        u37.b();
        if (((ds4) this.n) != ds4Var) {
            this.n = ds4Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((d1) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(q27 q27Var) {
        u37.b();
        if (Objects.equals((q27) this.h, q27Var)) {
            return;
        }
        this.h = q27Var;
        if (this.b) {
            return;
        }
        this.b = true;
        ((d1) this.e).sendEmptyMessage(2);
    }

    public abstract Object i(xv3 xv3Var, Context context);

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
        xv3 xv3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                xv3Var = xv3.c(this.a, xv3.c, (String) this.f);
            } catch (uv3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    xv3Var = xv3.c(this.a, xv3.b, concat);
                } catch (uv3 e) {
                    p5f.a(e, "Error loading optional module %s", concat);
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
                    xv3Var = null;
                }
            }
            if (xv3Var != null) {
                try {
                    this.n = i(xv3Var, this.a);
                } catch (RemoteException | uv3 e2) {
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

    public l37(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}

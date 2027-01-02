// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ix6 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public ix6(Context context, se3 se3Var) {
        this.e = new c1(this, (byte) 10);
        if (context == null) {
            ld6.l("context must not be null");
            throw null;
        }
        this.a = context;
        if (se3Var == null) {
            this.d = new se3((Object) new ComponentName(context, getClass()), (byte) 25);
        } else {
            this.d = se3Var;
        }
    }

    public gx6 c(String str) {
        if (str != null) {
            return null;
        }
        ld6.l("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract hx6 d(String str);

    public hx6 e(String str, String str2) {
        if (str == null) {
            ld6.l("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        ld6.l("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(nw6 nw6Var);

    public final void g(ro4 ro4Var) {
        sx6.b();
        if (((ro4) this.n) != ro4Var) {
            this.n = ro4Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((c1) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(nw6 nw6Var) {
        sx6.b();
        if (Objects.equals((nw6) this.h, nw6Var)) {
            return;
        }
        this.h = nw6Var;
        if (this.b) {
            return;
        }
        this.b = true;
        ((c1) this.e).sendEmptyMessage(2);
    }

    public abstract Object i(lt3 lt3Var, Context context);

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
        lt3 lt3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                lt3Var = lt3.c(this.a, lt3.c, (String) this.f);
            } catch (it3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    lt3Var = lt3.c(this.a, lt3.b, concat);
                } catch (it3 e) {
                    a2i.a(e, "Error loading optional module %s", concat);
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
                    lt3Var = null;
                }
            }
            if (lt3Var != null) {
                try {
                    this.n = i(lt3Var, this.a);
                } catch (RemoteException | it3 e2) {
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

    public ix6(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}

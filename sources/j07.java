// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class j07 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public j07(Context context, qj4 qj4Var) {
        this.e = new d1(this, (byte) 10);
        if (context == null) {
            zf6.i("context must not be null");
            throw null;
        }
        this.a = context;
        if (qj4Var == null) {
            this.d = new qj4((Object) new ComponentName(context, getClass()), (byte) 17);
        } else {
            this.d = qj4Var;
        }
    }

    public h07 c(String str) {
        if (str != null) {
            return null;
        }
        zf6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract i07 d(String str);

    public i07 e(String str, String str2) {
        if (str == null) {
            zf6.i("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        zf6.i("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(oz6 oz6Var);

    public final void g(hr4 hr4Var) {
        t07.b();
        if (((hr4) this.n) != hr4Var) {
            this.n = hr4Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((d1) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(oz6 oz6Var) {
        t07.b();
        if (Objects.equals((oz6) this.h, oz6Var)) {
            return;
        }
        this.h = oz6Var;
        if (this.b) {
            return;
        }
        this.b = true;
        ((d1) this.e).sendEmptyMessage(2);
    }

    public abstract Object i(zu3 zu3Var, Context context);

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
        zu3 zu3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                zu3Var = zu3.c(this.a, zu3.c, (String) this.f);
            } catch (wu3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    zu3Var = zu3.c(this.a, zu3.b, concat);
                } catch (wu3 e) {
                    lze.a(e, "Error loading optional module %s", concat);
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
                    zu3Var = null;
                }
            }
            if (zu3Var != null) {
                try {
                    this.n = i(zu3Var, this.a);
                } catch (RemoteException | wu3 e2) {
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

    public j07(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}

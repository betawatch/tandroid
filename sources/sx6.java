// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sx6 {
    public static x25 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public sx6(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        fce.b("The media router service must only be accessed on the application's main thread.");
    }

    public static x25 c() {
        x25 x25Var = c;
        if (x25Var != null) {
            return x25Var;
        }
        fce.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static sx6 d(Context context) {
        if (context == null) {
            ld6.l("context must not be null");
            return null;
        }
        b();
        x25 x25Var = c;
        if (x25Var == null) {
            x25Var = new x25(context.getApplicationContext());
            c = x25Var;
        }
        ArrayList arrayList = x25Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                sx6 sx6Var = new sx6(context);
                arrayList.add(new WeakReference(sx6Var));
                return sx6Var;
            }
            sx6 sx6Var2 = (sx6) ((WeakReference) arrayList.get(size)).get();
            if (sx6Var2 == null) {
                arrayList.remove(size);
            } else if (sx6Var2.a == context) {
                return sx6Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        x25 x25Var = c;
        if (x25Var == null) {
            return null;
        }
        qg2 qg2Var = x25Var.C;
        if (qg2Var != null) {
            yy6 yy6Var = (yy6) qg2Var.b;
            if (yy6Var != null) {
                return ((ly6) yy6Var.b).c;
            }
            return null;
        }
        yy6 yy6Var2 = x25Var.D;
        if (yy6Var2 != null) {
            return ((ly6) yy6Var2.b).c;
        }
        return null;
    }

    public static qx6 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        ux6 ux6Var = c().u;
        return ux6Var == null || (bundle = ux6Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(ux6 ux6Var) {
        b();
        x25 c2 = c();
        ux6 ux6Var2 = c2.u;
        u25 u25Var = c2.a;
        c2.u = ux6Var;
        boolean f = c2.f();
        tv6 tv6Var = c2.r;
        if (f) {
            if (tv6Var == null) {
                tv6 tv6Var2 = new tv6(c2.h, new se3((Object) c2, (byte) 11));
                c2.r = tv6Var2;
                c2.a(tv6Var2, true);
                c2.k();
                pf3 pf3Var = c2.c;
                ((Handler) pf3Var.d).post((ci6) pf3Var.h);
            }
            if ((ux6Var2 != null && ux6Var2.d) != ux6Var.d) {
                tv6 tv6Var3 = c2.r;
                tv6Var3.h = c2.A;
                if (!tv6Var3.b) {
                    tv6Var3.b = true;
                    ((c1) tv6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (tv6Var != null) {
            px6 d = c2.d(tv6Var);
            if (d != null) {
                b();
                tv6Var.f = null;
                tv6Var.h(null);
                c2.m(d, null);
                u25Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            pf3 pf3Var2 = c2.c;
            ((Handler) pf3Var2.d).post((ci6) pf3Var2.h);
        }
        u25Var.b(769, ux6Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            ld6.l("Unsupported reason to unselect route");
            return;
        }
        b();
        x25 c2 = c();
        qx6 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(kx6 kx6Var, lx6 lx6Var, int i) {
        mx6 mx6Var;
        if (kx6Var == null) {
            ld6.l("selector must not be null");
            return;
        }
        if (lx6Var == null) {
            ld6.l("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((mx6) arrayList.get(i2)).b == lx6Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            mx6Var = new mx6(this, lx6Var);
            arrayList.add(mx6Var);
        } else {
            mx6Var = (mx6) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != mx6Var.d) {
            mx6Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        mx6Var.e = elapsedRealtime;
        kx6 kx6Var2 = mx6Var.c;
        kx6Var2.a();
        kx6Var.a();
        if (kx6Var2.b.containsAll(kx6Var.b)) {
            z2 = z;
        } else {
            kx6 kx6Var3 = mx6Var.c;
            jx6 jx6Var = new jx6();
            if (kx6Var3 == null) {
                ld6.l("selector must not be null");
                return;
            }
            kx6Var3.a();
            if (!kx6Var3.b.isEmpty()) {
                jx6Var.a = new ArrayList(kx6Var3.b);
            }
            jx6Var.a(kx6Var.c());
            mx6Var.c = jx6Var.b();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(lx6 lx6Var) {
        if (lx6Var == null) {
            ld6.l("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((mx6) arrayList.get(i)).b == lx6Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.remove(i);
            c().k();
        }
    }
}

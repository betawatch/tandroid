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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class oz6 {
    public static p25 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public oz6(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        rmb.g("The media router service must only be accessed on the application's main thread.");
    }

    public static p25 c() {
        p25 p25Var = c;
        if (p25Var != null) {
            return p25Var;
        }
        rmb.g("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static oz6 d(Context context) {
        if (context == null) {
            te6.i("context must not be null");
            return null;
        }
        b();
        p25 p25Var = c;
        if (p25Var == null) {
            p25Var = new p25(context.getApplicationContext());
            c = p25Var;
        }
        ArrayList arrayList = p25Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                oz6 oz6Var = new oz6(context);
                arrayList.add(new WeakReference(oz6Var));
                return oz6Var;
            }
            oz6 oz6Var2 = (oz6) ((WeakReference) arrayList.get(size)).get();
            if (oz6Var2 == null) {
                arrayList.remove(size);
            } else if (oz6Var2.a == context) {
                return oz6Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        p25 p25Var = c;
        if (p25Var == null) {
            return null;
        }
        un3 un3Var = p25Var.C;
        if (un3Var != null) {
            u07 u07Var = (u07) un3Var.b;
            if (u07Var != null) {
                return ((h07) u07Var.b).c;
            }
            return null;
        }
        u07 u07Var2 = p25Var.D;
        if (u07Var2 != null) {
            return ((h07) u07Var2.b).c;
        }
        return null;
    }

    public static mz6 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        qz6 qz6Var = c().u;
        return qz6Var == null || (bundle = qz6Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(qz6 qz6Var) {
        b();
        p25 c2 = c();
        qz6 qz6Var2 = c2.u;
        m25 m25Var = c2.a;
        c2.u = qz6Var;
        boolean f = c2.f();
        ox6 ox6Var = c2.r;
        if (f) {
            if (ox6Var == null) {
                ox6 ox6Var2 = new ox6(c2.h, new sq3(c2));
                c2.r = ox6Var2;
                c2.a(ox6Var2, true);
                c2.k();
                dg3 dg3Var = c2.c;
                ((Handler) dg3Var.d).post((f87) dg3Var.h);
            }
            if ((qz6Var2 != null && qz6Var2.d) != qz6Var.d) {
                ox6 ox6Var3 = c2.r;
                ox6Var3.h = c2.A;
                if (!ox6Var3.b) {
                    ox6Var3.b = true;
                    ((d1) ox6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (ox6Var != null) {
            lz6 d = c2.d(ox6Var);
            if (d != null) {
                b();
                ox6Var.f = null;
                ox6Var.h(null);
                c2.m(d, null);
                m25Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            dg3 dg3Var2 = c2.c;
            ((Handler) dg3Var2.d).post((f87) dg3Var2.h);
        }
        m25Var.b(769, qz6Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            te6.i("Unsupported reason to unselect route");
            return;
        }
        b();
        p25 c2 = c();
        mz6 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(gz6 gz6Var, hz6 hz6Var, int i) {
        iz6 iz6Var;
        if (gz6Var == null) {
            te6.i("selector must not be null");
            return;
        }
        if (hz6Var == null) {
            te6.i("callback must not be null");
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
            } else if (((iz6) arrayList.get(i2)).b == hz6Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            iz6Var = new iz6(this, hz6Var);
            arrayList.add(iz6Var);
        } else {
            iz6Var = (iz6) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != iz6Var.d) {
            iz6Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        iz6Var.e = elapsedRealtime;
        gz6 gz6Var2 = iz6Var.c;
        gz6Var2.a();
        gz6Var.a();
        if (gz6Var2.b.containsAll(gz6Var.b)) {
            z2 = z;
        } else {
            gz6 gz6Var3 = iz6Var.c;
            fz6 fz6Var = new fz6();
            if (gz6Var3 == null) {
                te6.i("selector must not be null");
                return;
            }
            gz6Var3.a();
            if (!gz6Var3.b.isEmpty()) {
                fz6Var.a = new ArrayList(gz6Var3.b);
            }
            fz6Var.a(gz6Var.c());
            iz6Var.c = fz6Var.b();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(hz6 hz6Var) {
        if (hz6Var == null) {
            te6.i("callback must not be null");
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
            } else if (((iz6) arrayList.get(i)).b == hz6Var) {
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

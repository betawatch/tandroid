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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l27 {
    public static t55 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public l27(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        irb.b("The media router service must only be accessed on the application's main thread.");
    }

    public static t55 c() {
        t55 t55Var = c;
        if (t55Var != null) {
            return t55Var;
        }
        irb.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static l27 d(Context context) {
        if (context == null) {
            ei6.j("context must not be null");
            return null;
        }
        b();
        t55 t55Var = c;
        if (t55Var == null) {
            t55Var = new t55(context.getApplicationContext());
            c = t55Var;
        }
        ArrayList arrayList = t55Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                l27 l27Var = new l27(context);
                arrayList.add(new WeakReference(l27Var));
                return l27Var;
            }
            l27 l27Var2 = (l27) ((WeakReference) arrayList.get(size)).get();
            if (l27Var2 == null) {
                arrayList.remove(size);
            } else if (l27Var2.a == context) {
                return l27Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        t55 t55Var = c;
        if (t55Var == null) {
            return null;
        }
        jp3 jp3Var = t55Var.C;
        if (jp3Var != null) {
            s37 s37Var = (s37) jp3Var.b;
            if (s37Var != null) {
                return ((f37) s37Var.b).c;
            }
            return null;
        }
        s37 s37Var2 = t55Var.D;
        if (s37Var2 != null) {
            return ((f37) s37Var2.b).c;
        }
        return null;
    }

    public static j27 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        n27 n27Var = c().u;
        return n27Var == null || (bundle = n27Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(n27 n27Var) {
        b();
        t55 c2 = c();
        n27 n27Var2 = c2.u;
        q55 q55Var = c2.a;
        c2.u = n27Var;
        boolean f = c2.f();
        m07 m07Var = c2.r;
        if (f) {
            if (m07Var == null) {
                m07 m07Var2 = new m07(c2.h, new pd3(c2, (byte) 11));
                c2.r = m07Var2;
                c2.a(m07Var2, true);
                c2.k();
                sh3 sh3Var = c2.c;
                ((Handler) sh3Var.d).post((dd7) sh3Var.h);
            }
            if ((n27Var2 != null && n27Var2.d) != n27Var.d) {
                m07 m07Var3 = c2.r;
                m07Var3.h = c2.A;
                if (!m07Var3.b) {
                    m07Var3.b = true;
                    ((d1) m07Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (m07Var != null) {
            i27 d = c2.d(m07Var);
            if (d != null) {
                b();
                m07Var.f = null;
                m07Var.h(null);
                c2.m(d, null);
                q55Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            sh3 sh3Var2 = c2.c;
            ((Handler) sh3Var2.d).post((dd7) sh3Var2.h);
        }
        q55Var.b(769, n27Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            ei6.j("Unsupported reason to unselect route");
            return;
        }
        b();
        t55 c2 = c();
        j27 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(d27 d27Var, e27 e27Var, int i) {
        f27 f27Var;
        if (d27Var == null) {
            ei6.j("selector must not be null");
            return;
        }
        if (e27Var == null) {
            ei6.j("callback must not be null");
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
            } else if (((f27) arrayList.get(i2)).b == e27Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            f27Var = new f27(this, e27Var);
            arrayList.add(f27Var);
        } else {
            f27Var = (f27) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != f27Var.d) {
            f27Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        f27Var.e = elapsedRealtime;
        d27 d27Var2 = f27Var.c;
        d27Var2.a();
        d27Var.a();
        if (d27Var2.b.containsAll(d27Var.b)) {
            z2 = z;
        } else {
            d27 d27Var3 = f27Var.c;
            ak2 ak2Var = new ak2();
            if (d27Var3 == null) {
                ei6.j("selector must not be null");
                return;
            }
            d27Var3.a();
            if (!d27Var3.b.isEmpty()) {
                ak2Var.a = new ArrayList(d27Var3.b);
            }
            ak2Var.a(d27Var.c());
            f27Var.c = ak2Var.b();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(e27 e27Var) {
        if (e27Var == null) {
            ei6.j("callback must not be null");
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
            } else if (((f27) arrayList.get(i)).b == e27Var) {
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

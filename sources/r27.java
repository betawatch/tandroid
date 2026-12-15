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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class r27 {
    public static y55 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public r27(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        vrb.b("The media router service must only be accessed on the application's main thread.");
    }

    public static y55 c() {
        y55 y55Var = c;
        if (y55Var != null) {
            return y55Var;
        }
        vrb.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static r27 d(Context context) {
        if (context == null) {
            ji6.j("context must not be null");
            return null;
        }
        b();
        y55 y55Var = c;
        if (y55Var == null) {
            y55Var = new y55(context.getApplicationContext());
            c = y55Var;
        }
        ArrayList arrayList = y55Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                r27 r27Var = new r27(context);
                arrayList.add(new WeakReference(r27Var));
                return r27Var;
            }
            r27 r27Var2 = (r27) ((WeakReference) arrayList.get(size)).get();
            if (r27Var2 == null) {
                arrayList.remove(size);
            } else if (r27Var2.a == context) {
                return r27Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        y55 y55Var = c;
        if (y55Var == null) {
            return null;
        }
        lp3 lp3Var = y55Var.C;
        if (lp3Var != null) {
            y37 y37Var = (y37) lp3Var.b;
            if (y37Var != null) {
                return ((l37) y37Var.b).c;
            }
            return null;
        }
        y37 y37Var2 = y55Var.D;
        if (y37Var2 != null) {
            return ((l37) y37Var2.b).c;
        }
        return null;
    }

    public static p27 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        t27 t27Var = c().u;
        return t27Var == null || (bundle = t27Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(t27 t27Var) {
        b();
        y55 c2 = c();
        t27 t27Var2 = c2.u;
        v55 v55Var = c2.a;
        c2.u = t27Var;
        boolean f = c2.f();
        s07 s07Var = c2.r;
        if (f) {
            if (s07Var == null) {
                s07 s07Var2 = new s07(c2.h, new pd3(c2, (byte) 11));
                c2.r = s07Var2;
                c2.a(s07Var2, true);
                c2.k();
                sh3 sh3Var = c2.c;
                ((Handler) sh3Var.d).post((jd7) sh3Var.h);
            }
            if ((t27Var2 != null && t27Var2.d) != t27Var.d) {
                s07 s07Var3 = c2.r;
                s07Var3.h = c2.A;
                if (!s07Var3.b) {
                    s07Var3.b = true;
                    ((d1) s07Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (s07Var != null) {
            o27 d = c2.d(s07Var);
            if (d != null) {
                b();
                s07Var.f = null;
                s07Var.h(null);
                c2.m(d, null);
                v55Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            sh3 sh3Var2 = c2.c;
            ((Handler) sh3Var2.d).post((jd7) sh3Var2.h);
        }
        v55Var.b(769, t27Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            ji6.j("Unsupported reason to unselect route");
            return;
        }
        b();
        y55 c2 = c();
        p27 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(j27 j27Var, k27 k27Var, int i) {
        l27 l27Var;
        if (j27Var == null) {
            ji6.j("selector must not be null");
            return;
        }
        if (k27Var == null) {
            ji6.j("callback must not be null");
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
            } else if (((l27) arrayList.get(i2)).b == k27Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            l27Var = new l27(this, k27Var);
            arrayList.add(l27Var);
        } else {
            l27Var = (l27) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != l27Var.d) {
            l27Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        l27Var.e = elapsedRealtime;
        j27 j27Var2 = l27Var.c;
        j27Var2.a();
        j27Var.a();
        if (j27Var2.b.containsAll(j27Var.b)) {
            z2 = z;
        } else {
            j27 j27Var3 = l27Var.c;
            ak2 ak2Var = new ak2();
            if (j27Var3 == null) {
                ji6.j("selector must not be null");
                return;
            }
            j27Var3.a();
            if (!j27Var3.b.isEmpty()) {
                ak2Var.a = new ArrayList(j27Var3.b);
            }
            ak2Var.a(j27Var.c());
            l27Var.c = ak2Var.b();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(k27 k27Var) {
        if (k27Var == null) {
            ji6.j("callback must not be null");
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
            } else if (((l27) arrayList.get(i)).b == k27Var) {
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

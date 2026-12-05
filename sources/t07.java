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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class t07 {
    public static t35 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public t07(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        xob.c("The media router service must only be accessed on the application's main thread.");
    }

    public static t35 c() {
        t35 t35Var = c;
        if (t35Var != null) {
            return t35Var;
        }
        xob.c("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static t07 d(Context context) {
        if (context == null) {
            zf6.i("context must not be null");
            return null;
        }
        b();
        t35 t35Var = c;
        if (t35Var == null) {
            t35Var = new t35(context.getApplicationContext());
            c = t35Var;
        }
        ArrayList arrayList = t35Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                t07 t07Var = new t07(context);
                arrayList.add(new WeakReference(t07Var));
                return t07Var;
            }
            t07 t07Var2 = (t07) ((WeakReference) arrayList.get(size)).get();
            if (t07Var2 == null) {
                arrayList.remove(size);
            } else if (t07Var2.a == context) {
                return t07Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        t35 t35Var = c;
        if (t35Var == null) {
            return null;
        }
        oo3 oo3Var = t35Var.C;
        if (oo3Var != null) {
            z17 z17Var = (z17) oo3Var.b;
            if (z17Var != null) {
                return ((m17) z17Var.b).c;
            }
            return null;
        }
        z17 z17Var2 = t35Var.D;
        if (z17Var2 != null) {
            return ((m17) z17Var2.b).c;
        }
        return null;
    }

    public static r07 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        v07 v07Var = c().u;
        return v07Var == null || (bundle = v07Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(v07 v07Var) {
        b();
        t35 c2 = c();
        v07 v07Var2 = c2.u;
        q35 q35Var = c2.a;
        c2.u = v07Var;
        boolean f = c2.f();
        ty6 ty6Var = c2.r;
        if (f) {
            if (ty6Var == null) {
                ty6 ty6Var2 = new ty6(c2.h, new or3(c2));
                c2.r = ty6Var2;
                c2.a(ty6Var2, true);
                c2.k();
                wg3 wg3Var = c2.c;
                ((Handler) wg3Var.d).post((k97) wg3Var.h);
            }
            if ((v07Var2 != null && v07Var2.d) != v07Var.d) {
                ty6 ty6Var3 = c2.r;
                ty6Var3.h = c2.A;
                if (!ty6Var3.b) {
                    ty6Var3.b = true;
                    ((d1) ty6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (ty6Var != null) {
            q07 d = c2.d(ty6Var);
            if (d != null) {
                b();
                ty6Var.f = null;
                ty6Var.h(null);
                c2.m(d, null);
                q35Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            wg3 wg3Var2 = c2.c;
            ((Handler) wg3Var2.d).post((k97) wg3Var2.h);
        }
        q35Var.b(769, v07Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            zf6.i("Unsupported reason to unselect route");
            return;
        }
        b();
        t35 c2 = c();
        r07 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(l07 l07Var, m07 m07Var, int i) {
        n07 n07Var;
        if (l07Var == null) {
            zf6.i("selector must not be null");
            return;
        }
        if (m07Var == null) {
            zf6.i("callback must not be null");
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
            } else if (((n07) arrayList.get(i2)).b == m07Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            n07Var = new n07(this, m07Var);
            arrayList.add(n07Var);
        } else {
            n07Var = (n07) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != n07Var.d) {
            n07Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        n07Var.e = elapsedRealtime;
        l07 l07Var2 = n07Var.c;
        l07Var2.a();
        l07Var.a();
        if (l07Var2.b.containsAll(l07Var.b)) {
            z2 = z;
        } else {
            l07 l07Var3 = n07Var.c;
            k07 k07Var = new k07();
            if (l07Var3 == null) {
                zf6.i("selector must not be null");
                return;
            }
            l07Var3.a();
            if (!l07Var3.b.isEmpty()) {
                k07Var.a = new ArrayList(l07Var3.b);
            }
            k07Var.f(l07Var.c());
            n07Var.c = k07Var.g();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(m07 m07Var) {
        if (m07Var == null) {
            zf6.i("callback must not be null");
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
            } else if (((n07) arrayList.get(i)).b == m07Var) {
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

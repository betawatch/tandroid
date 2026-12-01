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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pz6 {
    public static q25 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public pz6(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        qmb.g("The media router service must only be accessed on the application's main thread.");
    }

    public static q25 c() {
        q25 q25Var = c;
        if (q25Var != null) {
            return q25Var;
        }
        qmb.g("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static pz6 d(Context context) {
        if (context == null) {
            ue6.j("context must not be null");
            return null;
        }
        b();
        q25 q25Var = c;
        if (q25Var == null) {
            q25Var = new q25(context.getApplicationContext());
            c = q25Var;
        }
        ArrayList arrayList = q25Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                pz6 pz6Var = new pz6(context);
                arrayList.add(new WeakReference(pz6Var));
                return pz6Var;
            }
            pz6 pz6Var2 = (pz6) ((WeakReference) arrayList.get(size)).get();
            if (pz6Var2 == null) {
                arrayList.remove(size);
            } else if (pz6Var2.a == context) {
                return pz6Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        q25 q25Var = c;
        if (q25Var == null) {
            return null;
        }
        vn3 vn3Var = q25Var.C;
        if (vn3Var != null) {
            v07 v07Var = (v07) vn3Var.b;
            if (v07Var != null) {
                return ((i07) v07Var.b).c;
            }
            return null;
        }
        v07 v07Var2 = q25Var.D;
        if (v07Var2 != null) {
            return ((i07) v07Var2.b).c;
        }
        return null;
    }

    public static nz6 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        rz6 rz6Var = c().u;
        return rz6Var == null || (bundle = rz6Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(rz6 rz6Var) {
        b();
        q25 c2 = c();
        rz6 rz6Var2 = c2.u;
        n25 n25Var = c2.a;
        c2.u = rz6Var;
        boolean f = c2.f();
        px6 px6Var = c2.r;
        if (f) {
            if (px6Var == null) {
                px6 px6Var2 = new px6(c2.h, new tq3(c2));
                c2.r = px6Var2;
                c2.a(px6Var2, true);
                c2.k();
                dg3 dg3Var = c2.c;
                ((Handler) dg3Var.d).post((g87) dg3Var.h);
            }
            if ((rz6Var2 != null && rz6Var2.d) != rz6Var.d) {
                px6 px6Var3 = c2.r;
                px6Var3.h = c2.A;
                if (!px6Var3.b) {
                    px6Var3.b = true;
                    ((d1) px6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (px6Var != null) {
            mz6 d = c2.d(px6Var);
            if (d != null) {
                b();
                px6Var.f = null;
                px6Var.h(null);
                c2.m(d, null);
                n25Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            dg3 dg3Var2 = c2.c;
            ((Handler) dg3Var2.d).post((g87) dg3Var2.h);
        }
        n25Var.b(769, rz6Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            ue6.j("Unsupported reason to unselect route");
            return;
        }
        b();
        q25 c2 = c();
        nz6 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(hz6 hz6Var, iz6 iz6Var, int i) {
        jz6 jz6Var;
        if (hz6Var == null) {
            ue6.j("selector must not be null");
            return;
        }
        if (iz6Var == null) {
            ue6.j("callback must not be null");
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
            } else if (((jz6) arrayList.get(i2)).b == iz6Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            jz6Var = new jz6(this, iz6Var);
            arrayList.add(jz6Var);
        } else {
            jz6Var = (jz6) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != jz6Var.d) {
            jz6Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        jz6Var.e = elapsedRealtime;
        hz6 hz6Var2 = jz6Var.c;
        hz6Var2.a();
        hz6Var.a();
        if (hz6Var2.b.containsAll(hz6Var.b)) {
            z2 = z;
        } else {
            hz6 hz6Var3 = jz6Var.c;
            gz6 gz6Var = new gz6();
            if (hz6Var3 == null) {
                ue6.j("selector must not be null");
                return;
            }
            hz6Var3.a();
            if (!hz6Var3.b.isEmpty()) {
                gz6Var.a = new ArrayList(hz6Var3.b);
            }
            gz6Var.a(hz6Var.c());
            jz6Var.c = gz6Var.b();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(iz6 iz6Var) {
        if (iz6Var == null) {
            ue6.j("callback must not be null");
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
            } else if (((jz6) arrayList.get(i)).b == iz6Var) {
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

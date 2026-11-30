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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qy6 {
    public static s15 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public qy6(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        llb.g("The media router service must only be accessed on the application's main thread.");
    }

    public static s15 c() {
        s15 s15Var = c;
        if (s15Var != null) {
            return s15Var;
        }
        llb.g("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static qy6 d(Context context) {
        if (context == null) {
            wd6.i("context must not be null");
            return null;
        }
        b();
        s15 s15Var = c;
        if (s15Var == null) {
            s15Var = new s15(context.getApplicationContext());
            c = s15Var;
        }
        ArrayList arrayList = s15Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                qy6 qy6Var = new qy6(context);
                arrayList.add(new WeakReference(qy6Var));
                return qy6Var;
            }
            qy6 qy6Var2 = (qy6) ((WeakReference) arrayList.get(size)).get();
            if (qy6Var2 == null) {
                arrayList.remove(size);
            } else if (qy6Var2.a == context) {
                return qy6Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        s15 s15Var = c;
        if (s15Var == null) {
            return null;
        }
        cn3 cn3Var = s15Var.C;
        if (cn3Var != null) {
            wz6 wz6Var = (wz6) cn3Var.b;
            if (wz6Var != null) {
                return ((jz6) wz6Var.b).c;
            }
            return null;
        }
        wz6 wz6Var2 = s15Var.D;
        if (wz6Var2 != null) {
            return ((jz6) wz6Var2.b).c;
        }
        return null;
    }

    public static oy6 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        sy6 sy6Var = c().u;
        return sy6Var == null || (bundle = sy6Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(sy6 sy6Var) {
        b();
        s15 c2 = c();
        sy6 sy6Var2 = c2.u;
        p15 p15Var = c2.a;
        c2.u = sy6Var;
        boolean f = c2.f();
        rw6 rw6Var = c2.r;
        if (f) {
            if (rw6Var == null) {
                rw6 rw6Var2 = new rw6(c2.h, new bj4((Object) c2, (byte) 4));
                c2.r = rw6Var2;
                c2.a(rw6Var2, true);
                c2.k();
                kf3 kf3Var = c2.c;
                ((Handler) kf3Var.d).post((wk7) kf3Var.h);
            }
            if ((sy6Var2 != null && sy6Var2.d) != sy6Var.d) {
                rw6 rw6Var3 = c2.r;
                rw6Var3.h = c2.A;
                if (!rw6Var3.b) {
                    rw6Var3.b = true;
                    ((d1) rw6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (rw6Var != null) {
            ny6 d = c2.d(rw6Var);
            if (d != null) {
                b();
                rw6Var.f = null;
                rw6Var.h(null);
                c2.m(d, null);
                p15Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            kf3 kf3Var2 = c2.c;
            ((Handler) kf3Var2.d).post((wk7) kf3Var2.h);
        }
        p15Var.b(769, sy6Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            wd6.i("Unsupported reason to unselect route");
            return;
        }
        b();
        s15 c2 = c();
        oy6 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(iy6 iy6Var, jy6 jy6Var, int i) {
        ky6 ky6Var;
        if (iy6Var == null) {
            wd6.i("selector must not be null");
            return;
        }
        if (jy6Var == null) {
            wd6.i("callback must not be null");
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
            } else if (((ky6) arrayList.get(i2)).b == jy6Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            ky6Var = new ky6(this, jy6Var);
            arrayList.add(ky6Var);
        } else {
            ky6Var = (ky6) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != ky6Var.d) {
            ky6Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        ky6Var.e = elapsedRealtime;
        iy6 iy6Var2 = ky6Var.c;
        iy6Var2.a();
        iy6Var.a();
        if (iy6Var2.b.containsAll(iy6Var.b)) {
            z2 = z;
        } else {
            iy6 iy6Var3 = ky6Var.c;
            zh2 zh2Var = new zh2();
            if (iy6Var3 == null) {
                wd6.i("selector must not be null");
                return;
            }
            iy6Var3.a();
            if (!iy6Var3.b.isEmpty()) {
                zh2Var.a = new ArrayList(iy6Var3.b);
            }
            zh2Var.a(iy6Var.c());
            ky6Var.c = zh2Var.b();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(jy6 jy6Var) {
        if (jy6Var == null) {
            wd6.i("callback must not be null");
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
            } else if (((ky6) arrayList.get(i)).b == jy6Var) {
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

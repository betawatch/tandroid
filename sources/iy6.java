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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class iy6 {
    public static t15 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public iy6(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        okb.g("The media router service must only be accessed on the application's main thread.");
    }

    public static t15 c() {
        t15 t15Var = c;
        if (t15Var != null) {
            return t15Var;
        }
        okb.g("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static iy6 d(Context context) {
        if (context == null) {
            no5.i("context must not be null");
            return null;
        }
        b();
        t15 t15Var = c;
        if (t15Var == null) {
            t15Var = new t15(context.getApplicationContext());
            c = t15Var;
        }
        ArrayList arrayList = t15Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                iy6 iy6Var = new iy6(context);
                arrayList.add(new WeakReference(iy6Var));
                return iy6Var;
            }
            iy6 iy6Var2 = (iy6) ((WeakReference) arrayList.get(size)).get();
            if (iy6Var2 == null) {
                arrayList.remove(size);
            } else if (iy6Var2.a == context) {
                return iy6Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        t15 t15Var = c;
        if (t15Var == null) {
            return null;
        }
        wn3 wn3Var = t15Var.C;
        if (wn3Var != null) {
            oz6 oz6Var = (oz6) wn3Var.b;
            if (oz6Var != null) {
                return ((bz6) oz6Var.b).c;
            }
            return null;
        }
        oz6 oz6Var2 = t15Var.D;
        if (oz6Var2 != null) {
            return ((bz6) oz6Var2.b).c;
        }
        return null;
    }

    public static gy6 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        ky6 ky6Var = c().u;
        return ky6Var == null || (bundle = ky6Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(ky6 ky6Var) {
        b();
        t15 c2 = c();
        ky6 ky6Var2 = c2.u;
        q15 q15Var = c2.a;
        c2.u = ky6Var;
        boolean f = c2.f();
        iw6 iw6Var = c2.r;
        if (f) {
            if (iw6Var == null) {
                iw6 iw6Var2 = new iw6(c2.h, new dj4((Object) c2, (byte) 4));
                c2.r = iw6Var2;
                c2.a(iw6Var2, true);
                c2.k();
                gg3 gg3Var = c2.c;
                ((Handler) gg3Var.d).post((pk7) gg3Var.h);
            }
            if ((ky6Var2 != null && ky6Var2.d) != ky6Var.d) {
                iw6 iw6Var3 = c2.r;
                iw6Var3.h = c2.A;
                if (!iw6Var3.b) {
                    iw6Var3.b = true;
                    ((d1) iw6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (iw6Var != null) {
            fy6 d = c2.d(iw6Var);
            if (d != null) {
                b();
                iw6Var.f = null;
                iw6Var.h(null);
                c2.m(d, null);
                q15Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            gg3 gg3Var2 = c2.c;
            ((Handler) gg3Var2.d).post((pk7) gg3Var2.h);
        }
        q15Var.b(769, ky6Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            no5.i("Unsupported reason to unselect route");
            return;
        }
        b();
        t15 c2 = c();
        gy6 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(ay6 ay6Var, by6 by6Var, int i) {
        cy6 cy6Var;
        if (ay6Var == null) {
            no5.i("selector must not be null");
            return;
        }
        if (by6Var == null) {
            no5.i("callback must not be null");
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
            } else if (((cy6) arrayList.get(i2)).b == by6Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            cy6Var = new cy6(this, by6Var);
            arrayList.add(cy6Var);
        } else {
            cy6Var = (cy6) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != cy6Var.d) {
            cy6Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        cy6Var.e = elapsedRealtime;
        ay6 ay6Var2 = cy6Var.c;
        ay6Var2.a();
        ay6Var.a();
        if (ay6Var2.b.containsAll(ay6Var.b)) {
            z2 = z;
        } else {
            ay6 ay6Var3 = cy6Var.c;
            xi2 xi2Var = new xi2();
            if (ay6Var3 == null) {
                no5.i("selector must not be null");
                return;
            }
            ay6Var3.a();
            if (!ay6Var3.b.isEmpty()) {
                xi2Var.a = new ArrayList(ay6Var3.b);
            }
            xi2Var.a(ay6Var.c());
            cy6Var.c = xi2Var.b();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(by6 by6Var) {
        if (by6Var == null) {
            no5.i("callback must not be null");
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
            } else if (((cy6) arrayList.get(i)).b == by6Var) {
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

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class px6 {
    public static x05 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public px6(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        wtb.i("The media router service must only be accessed on the application's main thread.");
    }

    public static x05 c() {
        x05 x05Var = c;
        if (x05Var != null) {
            return x05Var;
        }
        wtb.i("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static px6 d(Context context) {
        if (context == null) {
            kr5.i("context must not be null");
            return null;
        }
        b();
        x05 x05Var = c;
        if (x05Var == null) {
            x05Var = new x05(context.getApplicationContext());
            c = x05Var;
        }
        ArrayList arrayList = x05Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                px6 px6Var = new px6(context);
                arrayList.add(new WeakReference(px6Var));
                return px6Var;
            }
            px6 px6Var2 = (px6) ((WeakReference) arrayList.get(size)).get();
            if (px6Var2 == null) {
                arrayList.remove(size);
            } else if (px6Var2.a == context) {
                return px6Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        x05 x05Var = c;
        if (x05Var == null) {
            return null;
        }
        zm3 zm3Var = x05Var.C;
        if (zm3Var != null) {
            vy6 vy6Var = (vy6) zm3Var.b;
            if (vy6Var != null) {
                return ((iy6) vy6Var.b).c;
            }
            return null;
        }
        vy6 vy6Var2 = x05Var.D;
        if (vy6Var2 != null) {
            return ((iy6) vy6Var2.b).c;
        }
        return null;
    }

    public static nx6 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        rx6 rx6Var = c().u;
        return rx6Var == null || (bundle = rx6Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(rx6 rx6Var) {
        b();
        x05 c2 = c();
        rx6 rx6Var2 = c2.u;
        u05 u05Var = c2.a;
        c2.u = rx6Var;
        boolean f = c2.f();
        ov6 ov6Var = c2.r;
        if (f) {
            if (ov6Var == null) {
                ov6 ov6Var2 = new ov6(c2.h, new hk4((Object) c2, (byte) 4));
                c2.r = ov6Var2;
                c2.a(ov6Var2, true);
                c2.k();
                hf3 hf3Var = c2.c;
                ((Handler) hf3Var.d).post((uj7) hf3Var.h);
            }
            if ((rx6Var2 != null && rx6Var2.d) != rx6Var.d) {
                ov6 ov6Var3 = c2.r;
                ov6Var3.h = c2.A;
                if (!ov6Var3.b) {
                    ov6Var3.b = true;
                    ((d1) ov6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (ov6Var != null) {
            mx6 d = c2.d(ov6Var);
            if (d != null) {
                b();
                ov6Var.f = null;
                ov6Var.h(null);
                c2.m(d, null);
                u05Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            hf3 hf3Var2 = c2.c;
            ((Handler) hf3Var2.d).post((uj7) hf3Var2.h);
        }
        u05Var.b(769, rx6Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            kr5.i("Unsupported reason to unselect route");
            return;
        }
        b();
        x05 c2 = c();
        nx6 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(hx6 hx6Var, ix6 ix6Var, int i) {
        jx6 jx6Var;
        if (hx6Var == null) {
            kr5.i("selector must not be null");
            return;
        }
        if (ix6Var == null) {
            kr5.i("callback must not be null");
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
            } else if (((jx6) arrayList.get(i2)).b == ix6Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            jx6Var = new jx6(this, ix6Var);
            arrayList.add(jx6Var);
        } else {
            jx6Var = (jx6) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != jx6Var.d) {
            jx6Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        jx6Var.e = elapsedRealtime;
        hx6 hx6Var2 = jx6Var.c;
        hx6Var2.a();
        hx6Var.a();
        if (hx6Var2.b.containsAll(hx6Var.b)) {
            z2 = z;
        } else {
            hx6 hx6Var3 = jx6Var.c;
            gx6 gx6Var = new gx6();
            if (hx6Var3 == null) {
                kr5.i("selector must not be null");
                return;
            }
            hx6Var3.a();
            if (!hx6Var3.b.isEmpty()) {
                gx6Var.a = new ArrayList(hx6Var3.b);
            }
            gx6Var.a(hx6Var.c());
            jx6Var.c = gx6Var.b();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(ix6 ix6Var) {
        if (ix6Var == null) {
            kr5.i("callback must not be null");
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
            } else if (((jx6) arrayList.get(i)).b == ix6Var) {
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

// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class f5f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        ih6.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        dc8.i();
    }

    public static void c(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void d(Handler handler) {
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            String name = myLooper != null ? myLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            xz6.u(sb, "Must be called on ", name2, " thread, but got ", name);
            odc.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        xpb.d(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            ih6.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ih6.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        t8d.i("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        t8d.i(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        xpb.d(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        xpb.b();
    }
}

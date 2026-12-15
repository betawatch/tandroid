// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class l7f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        hi6.j(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        jd8.h();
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
            e37.u(sb, "Must be called on ", name2, " thread, but got ", name);
            pfc.i(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        trb.b(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            hi6.j("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            hi6.j(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        zad.f("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        zad.f(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        trb.b(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        trb.a();
    }
}

// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class raf {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        vi6.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        ze8.h();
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
            j47.u(sb, "Must be called on ", name2, " thread, but got ", name);
            gic.i(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        cub.b(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            vi6.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            vi6.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        hed.f("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        hed.f(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        cub.b(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        cub.a();
    }
}

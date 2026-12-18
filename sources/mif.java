// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class mif {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        nn6.k(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        ce8.d();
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
            ny6.v(sb, "Must be called on ", name2, " thread, but got ", name);
            nhc.l(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        wzb.b(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            nn6.k("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            nn6.k(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        ild.c("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ild.c(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        wzb.b(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        wzb.a();
    }
}

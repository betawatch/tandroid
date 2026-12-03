// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class u2f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        nf6.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        yf8.d();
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
            my6.u(sb, "Must be called on ", name2, " thread, but got ", name);
            qkc.g(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        jnb.g(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            nf6.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            nf6.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        g7d.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        g7d.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        jnb.g(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        jnb.c();
    }
}

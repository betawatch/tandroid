// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class hze {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        no5.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        vr8.c();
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
            ow6.u(sb, "Must be called on ", name2, " thread, but got ", name);
            xjc.g(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        okb.g(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            no5.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            no5.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        w3d.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        w3d.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        okb.g(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        okb.c();
    }
}

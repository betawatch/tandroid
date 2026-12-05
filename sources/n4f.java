// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class n4f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        zf6.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        ab8.i();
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
            wx6.v(sb, "Must be called on ", name2, " thread, but got ", name);
            ucc.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        xob.c(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            zf6.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            zf6.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        b8d.i("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        b8d.i(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        xob.c(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        xob.b();
    }
}

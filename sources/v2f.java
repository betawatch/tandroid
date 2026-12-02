// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class v2f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        of6.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        zf8.d();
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
            ny6.u(sb, "Must be called on ", name2, " thread, but got ", name);
            rkc.g(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        knb.g(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            of6.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            of6.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        h7d.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        h7d.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        knb.g(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        knb.c();
    }
}

// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class t2h {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        no6.j(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        le8.d();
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
            cz6.w(sb, "Must be called on ", name2, " thread, but got ", name);
            mvd.i(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        ujd.b(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            no6.j("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            no6.j(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        j9f.i("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j9f.i(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        ujd.b(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        ujd.a();
    }
}

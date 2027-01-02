// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class c7i {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        ld6.l(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        r28.d();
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
            s98.r(sb, "Must be called on ", name2, " thread, but got ", name);
            o7f.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        fce.b(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            ld6.l("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ld6.l(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        tag.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        tag.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        fce.b(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        fce.a();
    }
}

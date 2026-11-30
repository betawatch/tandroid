// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class r0f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        wd6.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        vd8.d();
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
            uv6.v(sb, "Must be called on ", name2, " thread, but got ", name);
            fhc.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        llb.g(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            wd6.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            wd6.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        p4d.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        p4d.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        llb.g(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        llb.c();
    }
}

// default package

import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class s05 implements tx7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        r06 r06Var = new r06(4);
        r06Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            r06Var.c("video/hevc");
        }
        if (i >= 33) {
            r06Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            r06Var.c("video/av01");
        }
        if (i >= 36) {
            r06Var.c("video/apv");
        }
        r06Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        u2h.a(3, objArr);
        t06.o(3, objArr);
    }
}

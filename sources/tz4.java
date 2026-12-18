// default package

import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class tz4 implements mw7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        sz5 sz5Var = new sz5(4);
        sz5Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            sz5Var.c("video/hevc");
        }
        if (i >= 33) {
            sz5Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            sz5Var.c("video/av01");
        }
        if (i >= 36) {
            sz5Var.c("video/apv");
        }
        sz5Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        ygf.a(3, objArr);
        uz5.o(3, objArr);
    }
}

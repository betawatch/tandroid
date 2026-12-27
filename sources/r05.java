// default package

import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class r05 implements fx7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        p06 p06Var = new p06(4);
        p06Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            p06Var.c("video/hevc");
        }
        if (i >= 33) {
            p06Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            p06Var.c("video/av01");
        }
        if (i >= 36) {
            p06Var.c("video/apv");
        }
        p06Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        g1h.a(3, objArr);
        r06.o(3, objArr);
    }
}

// default package

import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class sw4 implements pq7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        bv5 bv5Var = new bv5(4);
        bv5Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            bv5Var.c("video/hevc");
        }
        if (i >= 33) {
            bv5Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            bv5Var.c("video/av01");
        }
        if (i >= 36) {
            bv5Var.c("video/apv");
        }
        bv5Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        oth.a(3, objArr);
        dv5.o(3, objArr);
    }
}

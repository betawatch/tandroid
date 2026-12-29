// default package

import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class tw4 implements ur7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        dv5 dv5Var = new dv5(4);
        dv5Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            dv5Var.c("video/hevc");
        }
        if (i >= 33) {
            dv5Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            dv5Var.c("video/av01");
        }
        if (i >= 36) {
            dv5Var.c("video/apv");
        }
        dv5Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        fxh.a(3, objArr);
        fv5.o(3, objArr);
    }
}

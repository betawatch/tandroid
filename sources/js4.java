// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class js4 implements al7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        vp5 vp5Var = new vp5(4);
        vp5Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            vp5Var.c("video/hevc");
        }
        if (i >= 33) {
            vp5Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            vp5Var.c("video/av01");
        }
        if (i >= 36) {
            vp5Var.c("video/apv");
        }
        vp5Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        s5i.a(3, objArr);
        xp5.o(3, objArr);
    }
}

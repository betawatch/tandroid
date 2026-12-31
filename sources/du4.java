// default package

import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class du4 implements pn7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        tr5 tr5Var = new tr5(4);
        tr5Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            tr5Var.c("video/hevc");
        }
        if (i >= 33) {
            tr5Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            tr5Var.c("video/av01");
        }
        if (i >= 36) {
            tr5Var.c("video/apv");
        }
        tr5Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        q5i.a(3, objArr);
        vr5.o(3, objArr);
    }
}

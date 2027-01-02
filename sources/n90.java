// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n90 implements vt7 {
    public static final n90 a = new n90();
    public static final ob4 b = ob4.c("appId");
    public static final ob4 c = ob4.c("deviceModel");
    public static final ob4 d = ob4.c("sessionSdkVersion");
    public static final ob4 e = ob4.c("osVersion");
    public static final ob4 f = ob4.c("logEnvironment");
    public static final ob4 g = ob4.c("androidAppInfo");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        ft ftVar = (ft) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, ftVar.a);
        wt7Var.a(c, Build.MODEL);
        wt7Var.a(d, "3.0.8");
        wt7Var.a(e, Build.VERSION.RELEASE);
        wt7Var.a(f, vf6.b);
        wt7Var.a(g, ftVar.b);
    }
}

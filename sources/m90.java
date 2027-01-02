// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m90 implements vt7 {
    public static final m90 a = new m90();
    public static final ob4 b = ob4.c("packageName");
    public static final ob4 c = ob4.c("versionName");
    public static final ob4 d = ob4.c("appBuildVersion");
    public static final ob4 e = ob4.c("deviceManufacturer");
    public static final ob4 f = ob4.c("currentProcessDetails");
    public static final ob4 g = ob4.c("appProcessDetails");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        gl glVar = (gl) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, glVar.a);
        wt7Var.a(c, glVar.b);
        wt7Var.a(d, glVar.c);
        wt7Var.a(e, Build.MANUFACTURER);
        wt7Var.a(f, glVar.d);
        wt7Var.a(g, glVar.e);
    }
}

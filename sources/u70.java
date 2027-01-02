// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u70 implements vt7 {
    public static final u70 a = new u70();
    public static final ob4 b = ob4.c("identifier");
    public static final ob4 c = ob4.c("version");
    public static final ob4 d = ob4.c("displayVersion");
    public static final ob4 e = ob4.c("organization");
    public static final ob4 f = ob4.c("installationUuid");
    public static final ob4 g = ob4.c("developmentPlatform");
    public static final ob4 h = ob4.c("developmentPlatformVersion");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        qy2 qy2Var = (qy2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, ((ka0) qy2Var).a);
        ka0 ka0Var = (ka0) qy2Var;
        wt7Var.a(c, ka0Var.b);
        wt7Var.a(d, ka0Var.c);
        wt7Var.a(e, null);
        wt7Var.a(f, ka0Var.d);
        wt7Var.a(g, ka0Var.e);
        wt7Var.a(h, ka0Var.f);
    }
}

// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n70 implements vt7 {
    public static final n70 a = new n70();
    public static final ob4 b = ob4.c("pid");
    public static final ob4 c = ob4.c("processName");
    public static final ob4 d = ob4.c("reasonCode");
    public static final ob4 e = ob4.c("importance");
    public static final ob4 f = ob4.c("pss");
    public static final ob4 g = ob4.c("rss");
    public static final ob4 h = ob4.c("timestamp");
    public static final ob4 i = ob4.c("traceFile");
    public static final ob4 j = ob4.c("buildIdMappingForArch");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        jy2 jy2Var = (jy2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.e(b, ((ba0) jy2Var).a);
        ba0 ba0Var = (ba0) jy2Var;
        wt7Var.a(c, ba0Var.b);
        wt7Var.e(d, ba0Var.c);
        wt7Var.e(e, ba0Var.d);
        wt7Var.g(f, ba0Var.e);
        wt7Var.g(g, ba0Var.f);
        wt7Var.g(h, ba0Var.g);
        wt7Var.a(i, ba0Var.h);
        wt7Var.a(j, ba0Var.i);
    }
}

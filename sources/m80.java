// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m80 implements vt7 {
    public static final m80 a = new m80();
    public static final ob4 b = ob4.c("platform");
    public static final ob4 c = ob4.c("version");
    public static final ob4 d = ob4.c("buildVersion");
    public static final ob4 e = ob4.c("jailbroken");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        gz2 gz2Var = (gz2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.e(b, ((ib0) gz2Var).a);
        ib0 ib0Var = (ib0) gz2Var;
        wt7Var.a(c, ib0Var.b);
        wt7Var.a(d, ib0Var.c);
        wt7Var.d(e, ib0Var.d);
    }
}

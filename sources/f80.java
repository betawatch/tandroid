// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f80 implements vt7 {
    public static final f80 a = new f80();
    public static final ob4 b = ob4.c("processName");
    public static final ob4 c = ob4.c("pid");
    public static final ob4 d = ob4.c("importance");
    public static final ob4 e = ob4.c("defaultProcess");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        yy2 yy2Var = (yy2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, ((za0) yy2Var).a);
        za0 za0Var = (za0) yy2Var;
        wt7Var.e(c, za0Var.b);
        wt7Var.e(d, za0Var.c);
        wt7Var.d(e, za0Var.d);
    }
}

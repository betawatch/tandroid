// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class l70 implements fy7 {
    public static final l70 a = new l70();
    public static final be4 b = be4.c("baseAddress");
    public static final be4 c = be4.c("size");
    public static final be4 d = be4.c("name");
    public static final be4 e = be4.c("uuid");

    @Override // v54
    public final void a(Object obj, Object obj2) {
        p13 p13Var = (p13) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.g(b, ((fa0) p13Var).a);
        fa0 fa0Var = (fa0) p13Var;
        gy7Var.g(c, fa0Var.b);
        gy7Var.a(d, fa0Var.c);
        String str = fa0Var.d;
        gy7Var.a(e, str != null ? str.getBytes(g23.a) : null);
    }
}

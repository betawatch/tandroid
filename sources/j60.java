// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j60 implements us7 {
    public static final j60 a = new j60();
    public static final ob4 b = ob4.c("processName");
    public static final ob4 c = ob4.c("pid");
    public static final ob4 d = ob4.c("importance");
    public static final ob4 e = ob4.c("defaultProcess");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        a03 a03Var = (a03) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((d90) a03Var).a);
        d90 d90Var = (d90) a03Var;
        vs7Var.e(c, d90Var.b);
        vs7Var.e(d, d90Var.c);
        vs7Var.d(e, d90Var.d);
    }
}

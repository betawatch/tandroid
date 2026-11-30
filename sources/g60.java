// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class g60 implements us7 {
    public static final g60 a = new g60();
    public static final ob4 b = ob4.c("name");
    public static final ob4 c = ob4.c("code");
    public static final ob4 d = ob4.c("address");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        wz2 wz2Var = (wz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((z80) wz2Var).a);
        z80 z80Var = (z80) wz2Var;
        vs7Var.a(c, z80Var.b);
        vs7Var.g(d, z80Var.c);
    }
}

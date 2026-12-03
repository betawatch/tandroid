// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class f70 implements xv7 {
    public static final f70 a = new f70();
    public static final ld4 b = ld4.c("name");
    public static final ld4 c = ld4.c("importance");
    public static final ld4 d = ld4.c("frames");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        m13 m13Var = (m13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((y90) m13Var).a);
        y90 y90Var = (y90) m13Var;
        yv7Var.e(c, y90Var.b);
        yv7Var.a(d, y90Var.c);
    }
}

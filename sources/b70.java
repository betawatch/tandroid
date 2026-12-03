// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class b70 implements xv7 {
    public static final b70 a = new b70();
    public static final ld4 b = ld4.c("baseAddress");
    public static final ld4 c = ld4.c("size");
    public static final ld4 d = ld4.c("name");
    public static final ld4 e = ld4.c("uuid");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        i13 i13Var = (i13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((v90) i13Var).a);
        v90 v90Var = (v90) i13Var;
        yv7Var.g(c, v90Var.b);
        yv7Var.a(d, v90Var.c);
        String str = v90Var.d;
        yv7Var.a(e, str != null ? str.getBytes(z13.a) : null);
    }
}

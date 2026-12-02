// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class a70 implements xv7 {
    public static final a70 a = new a70();
    public static final ld4 b = ld4.c("baseAddress");
    public static final ld4 c = ld4.c("size");
    public static final ld4 d = ld4.c("name");
    public static final ld4 e = ld4.c("uuid");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        h13 h13Var = (h13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((u90) h13Var).a);
        u90 u90Var = (u90) h13Var;
        yv7Var.g(c, u90Var.b);
        yv7Var.a(d, u90Var.c);
        String str = u90Var.d;
        yv7Var.a(e, str != null ? str.getBytes(y13.a) : null);
    }
}

// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class q80 implements xv7 {
    public static final q80 a = new q80();
    public static final ld4 b = ld4.c("processName");
    public static final ld4 c = ld4.c("pid");
    public static final ld4 d = ld4.c("importance");
    public static final ld4 e = ld4.c("defaultProcess");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        ut8 ut8Var = (ut8) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ut8Var.a);
        yv7Var.e(c, ut8Var.b);
        yv7Var.e(d, ut8Var.c);
        yv7Var.d(e, ut8Var.d);
    }
}

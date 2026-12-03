// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class r80 implements xv7 {
    public static final r80 a = new r80();
    public static final ld4 b = ld4.c("processName");
    public static final ld4 c = ld4.c("pid");
    public static final ld4 d = ld4.c("importance");
    public static final ld4 e = ld4.c("defaultProcess");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        ut8 ut8Var = (ut8) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ut8Var.a);
        yv7Var.e(c, ut8Var.b);
        yv7Var.e(d, ut8Var.c);
        yv7Var.d(e, ut8Var.d);
    }
}

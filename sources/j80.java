// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class j80 implements xv7 {
    public static final j80 a = new j80();
    public static final ld4 b = new ld4("currentCacheSizeBytes", a10.n(a10.m(x19.class, new jy(1))));
    public static final ld4 c = new ld4("maxCacheSizeBytes", a10.n(a10.m(x19.class, new jy(2))));

    @Override // p54
    public final void a(Object obj, Object obj2) {
        xab xabVar = (xab) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, xabVar.a);
        yv7Var.g(c, xabVar.b);
    }
}

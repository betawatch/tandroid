// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class i80 implements xv7 {
    public static final i80 a = new i80();
    public static final ld4 b = new ld4("currentCacheSizeBytes", z00.n(z00.m(x19.class, new iy(1))));
    public static final ld4 c = new ld4("maxCacheSizeBytes", z00.n(z00.m(x19.class, new iy(2))));

    @Override // o54
    public final void a(Object obj, Object obj2) {
        xab xabVar = (xab) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, xabVar.a);
        yv7Var.g(c, xabVar.b);
    }
}

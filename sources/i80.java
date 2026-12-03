// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class i80 implements wv7 {
    public static final i80 a = new i80();
    public static final kd4 b = new kd4("currentCacheSizeBytes", z00.n(z00.m(w19.class, new iy(1))));
    public static final kd4 c = new kd4("maxCacheSizeBytes", z00.n(z00.m(w19.class, new iy(2))));

    @Override // o54
    public final void a(Object obj, Object obj2) {
        wab wabVar = (wab) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.g(b, wabVar.a);
        xv7Var.g(c, wabVar.b);
    }
}

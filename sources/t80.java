// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class t80 implements fy7 {
    public static final t80 a = new t80();
    public static final be4 b = new be4("currentCacheSizeBytes", j10.n(j10.m(n49.class, new sy(1))));
    public static final be4 c = new be4("maxCacheSizeBytes", j10.n(j10.m(n49.class, new sy(2))));

    @Override // v54
    public final void a(Object obj, Object obj2) {
        ldb ldbVar = (ldb) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.g(b, ldbVar.a);
        gy7Var.g(c, ldbVar.b);
    }
}

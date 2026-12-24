// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class b90 implements m08 {
    public static final b90 a = new b90();
    public static final pe4 b = pe4.c("performance");
    public static final pe4 c = pe4.c("crashlytics");
    public static final pe4 d = pe4.c("sessionSamplingRate");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        j93 j93Var = (j93) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, j93Var.a);
        n08Var.a(c, j93Var.b);
        n08Var.f(d, j93Var.c);
    }
}

// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class p90 implements lw7 {
    public static final p90 a = new p90();
    public static final hd4 b = hd4.c("performance");
    public static final hd4 c = hd4.c("crashlytics");
    public static final hd4 d = hd4.c("sessionSamplingRate");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        f73 f73Var = (f73) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, f73Var.a);
        mw7Var.a(c, f73Var.b);
        mw7Var.f(d, f73Var.c);
    }
}

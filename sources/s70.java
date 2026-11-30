// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class s70 implements us7 {
    public static final s70 a = new s70();
    public static final ob4 b = ob4.c("performance");
    public static final ob4 c = ob4.c("crashlytics");
    public static final ob4 d = ob4.c("sessionSamplingRate");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        c73 c73Var = (c73) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, c73Var.a);
        vs7Var.a(c, c73Var.b);
        vs7Var.f(d, c73Var.c);
    }
}

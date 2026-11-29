// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class s80 implements et7 {
    public static final s80 a = new s80();
    public static final vb4 b = vb4.c("performance");
    public static final vb4 c = vb4.c("crashlytics");
    public static final vb4 d = vb4.c("sessionSamplingRate");

    @Override // q44
    public final void a(Object obj, Object obj2) {
        b83 b83Var = (b83) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, b83Var.a);
        ft7Var.a(c, b83Var.b);
        ft7Var.f(d, b83Var.c);
    }
}

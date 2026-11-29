// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t80 implements et7 {
    public static final t80 a = new t80();
    public static final vb4 b = vb4.c("processName");
    public static final vb4 c = vb4.c("pid");
    public static final vb4 d = vb4.c("importance");
    public static final vb4 e = vb4.c("defaultProcess");

    @Override // q44
    public final void a(Object obj, Object obj2) {
        zq8 zq8Var = (zq8) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, zq8Var.a);
        ft7Var.e(c, zq8Var.b);
        ft7Var.e(d, zq8Var.c);
        ft7Var.d(e, zq8Var.d);
    }
}

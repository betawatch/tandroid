// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class j70 implements et7 {
    public static final j70 a = new j70();
    public static final vb4 b = vb4.c("processName");
    public static final vb4 c = vb4.c("pid");
    public static final vb4 d = vb4.c("importance");
    public static final vb4 e = vb4.c("defaultProcess");

    @Override // q44
    public final void a(Object obj, Object obj2) {
        w03 w03Var = (w03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ((da0) w03Var).a);
        da0 da0Var = (da0) w03Var;
        ft7Var.e(c, da0Var.b);
        ft7Var.e(d, da0Var.c);
        ft7Var.d(e, da0Var.d);
    }
}

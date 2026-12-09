// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l70 implements sy7 {
    public static final l70 a = new l70();
    public static final ce4 b = ce4.c("baseAddress");
    public static final ce4 c = ce4.c("size");
    public static final ce4 d = ce4.c("name");
    public static final ce4 e = ce4.c("uuid");

    @Override // x54
    public final void a(Object obj, Object obj2) {
        r13 r13Var = (r13) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.g(b, ((fa0) r13Var).a);
        fa0 fa0Var = (fa0) r13Var;
        ty7Var.g(c, fa0Var.b);
        ty7Var.a(d, fa0Var.c);
        String str = fa0Var.d;
        ty7Var.a(e, str != null ? str.getBytes(i23.a) : null);
    }
}

// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class r70 implements sy7 {
    public static final r70 a = new r70();
    public static final ce4 b = ce4.c("processName");
    public static final ce4 c = ce4.c("pid");
    public static final ce4 d = ce4.c("importance");
    public static final ce4 e = ce4.c("defaultProcess");

    @Override // x54
    public final void a(Object obj, Object obj2) {
        x13 x13Var = (x13) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, ((la0) x13Var).a);
        la0 la0Var = (la0) x13Var;
        ty7Var.e(c, la0Var.b);
        ty7Var.e(d, la0Var.c);
        ty7Var.d(e, la0Var.d);
    }
}

// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ps5 extends v2 {
    public final rs5 d;

    public ps5(rs5 rs5Var, int i) {
        super(rs5Var.size(), i);
        this.d = rs5Var;
    }

    @Override // v2
    public final Object a(int i) {
        return this.d.get(i);
    }
}

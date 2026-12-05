// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pa5 extends lp {
    public final /* synthetic */ nd5 c;

    public pa5(nd5 nd5Var) {
        this.c = nd5Var;
    }

    @Override // lp
    public final int i(int i) {
        id5 id5Var;
        int i2;
        int i3;
        int i4 = nd5.q5 ? 6 : 2;
        if (nd5.r5 || i < (i2 = (id5Var = this.c.E1).H) || i >= (i3 = id5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!nd5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!nd5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}

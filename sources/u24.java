// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u24 extends lp {
    public final /* synthetic */ s44 c;

    public u24(s44 s44Var) {
        this.c = s44Var;
    }

    @Override // lp
    public final int i(int i) {
        s44 s44Var = this.c;
        c34 c34Var = s44Var.S;
        t24 t24Var = s44Var.R;
        yd9 adapter = s44Var.Q.getAdapter();
        s34 s34Var = s44Var.T;
        if (adapter == s34Var) {
            int d = s34Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return t24Var.J;
            }
        } else if ((s44Var.e0 && i == 0) || i == c34Var.d || i == c34Var.c || i == c34Var.f || c34Var.r.indexOfKey(i) >= 0 || c34Var.w.indexOfKey(i) >= 0) {
            return t24Var.J;
        }
        return 1;
    }
}

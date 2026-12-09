// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class et1 extends z17 {
    public final /* synthetic */ kw1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et1(kw1 kw1Var, hs1 hs1Var, ks1 ks1Var) {
        super(hs1Var, ks1Var);
        this.x = kw1Var;
    }

    @Override // z17
    public final void o(int i) {
        if (this.x.pb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}

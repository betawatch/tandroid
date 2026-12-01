// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class gs1 extends kz6 {
    public final /* synthetic */ ov1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs1(ov1 ov1Var, jr1 jr1Var, mr1 mr1Var) {
        super(jr1Var, mr1Var);
        this.x = ov1Var;
    }

    @Override // kz6
    public final void p(int i) {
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

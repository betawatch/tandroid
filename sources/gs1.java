// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gs1 extends lz6 {
    public final /* synthetic */ ov1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs1(ov1 ov1Var, jr1 jr1Var, mr1 mr1Var) {
        super(jr1Var, mr1Var);
        this.x = ov1Var;
    }

    @Override // lz6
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

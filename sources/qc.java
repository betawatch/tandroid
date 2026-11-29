// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class qc implements z96, tu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ qc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // tu2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        zi8 zi8Var = (zi8) obj;
        switch (b) {
            case 3:
                zi8Var.d(f);
                break;
            default:
                zi8Var.R(f);
                break;
        }
    }

    @Override // z96
    public final void invoke(Object obj) {
        ((mi8) obj).q(this.b);
    }
}

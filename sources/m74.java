// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class m74 implements z96 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v74 b;

    public /* synthetic */ m74(v74 v74Var, byte b) {
        this.a = b;
        this.b = v74Var;
    }

    @Override // z96
    public final void invoke(Object obj) {
        byte b = this.a;
        v74 v74Var = this.b;
        mi8 mi8Var = (mi8) obj;
        switch (b) {
            case 2:
                mi8Var.K(v74Var.P);
                break;
            default:
                mi8Var.C(v74Var.R);
                break;
        }
    }
}

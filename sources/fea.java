// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fea extends plb {
    public final /* synthetic */ byte O;
    public final /* synthetic */ lp3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fea(lp3 lp3Var, Activity activity, nt4 nt4Var, byte b) {
        super(activity, nt4Var, 1, null);
        this.O = b;
        this.P = lp3Var;
    }

    @Override // plb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.O;
        lp3 lp3Var = this.P;
        switch (b) {
            case 0:
                if (lp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (lp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (lp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (lp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

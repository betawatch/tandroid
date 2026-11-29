// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uz9 extends v5b {
    public final /* synthetic */ byte L;
    public final /* synthetic */ hk3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uz9(hk3 hk3Var, Activity activity, xl4 xl4Var, byte b) {
        super(activity, xl4Var, 1, null);
        this.L = b;
        this.M = hk3Var;
    }

    @Override // v5b, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        hk3 hk3Var = this.M;
        switch (b) {
            case 0:
                if (hk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (hk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (hk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (hk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l2a extends s8b {
    public final /* synthetic */ byte L;
    public final /* synthetic */ yk3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l2a(yk3 yk3Var, Activity activity, kn4 kn4Var, byte b) {
        super(activity, kn4Var, 1, null);
        this.L = b;
        this.M = yk3Var;
    }

    @Override // s8b, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        yk3 yk3Var = this.M;
        switch (b) {
            case 0:
                if (yk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (yk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (yk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (yk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

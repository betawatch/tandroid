// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c5a extends zab {
    public final /* synthetic */ byte O;
    public final /* synthetic */ hm3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c5a(hm3 hm3Var, Activity activity, kp4 kp4Var, byte b) {
        super(activity, kp4Var, 1, null);
        this.O = b;
        this.P = hm3Var;
    }

    @Override // zab, android.view.View
    public final void setVisibility(int i) {
        byte b = this.O;
        hm3 hm3Var = this.P;
        switch (b) {
            case 0:
                if (hm3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (hm3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (hm3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (hm3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

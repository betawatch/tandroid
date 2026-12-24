// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ffa extends omb {
    public final /* synthetic */ byte O;
    public final /* synthetic */ np3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ffa(np3 np3Var, Activity activity, pt4 pt4Var, byte b) {
        super(activity, pt4Var, 1, null);
        this.O = b;
        this.P = np3Var;
    }

    @Override // omb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.O;
        np3 np3Var = this.P;
        switch (b) {
            case 0:
                if (np3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (np3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (np3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (np3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

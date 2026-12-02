// default package

import android.app.Activity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m2a extends t8b {
    public final /* synthetic */ byte L;
    public final /* synthetic */ yk3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m2a(yk3 yk3Var, Activity activity, ln4 ln4Var, byte b) {
        super(activity, ln4Var, 1, null);
        this.L = b;
        this.M = yk3Var;
    }

    @Override // t8b, android.view.View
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

// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p4a extends gbb {
    public final /* synthetic */ byte L;
    public final /* synthetic */ hl3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p4a(hl3 hl3Var, Activity activity, ao4 ao4Var, byte b) {
        super(activity, ao4Var, 1, null);
        this.L = b;
        this.M = hl3Var;
    }

    @Override // gbb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        hl3 hl3Var = this.M;
        switch (b) {
            case 0:
                if (hl3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (hl3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (hl3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (hl3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

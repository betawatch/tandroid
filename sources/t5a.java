// default package

import android.app.Activity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t5a extends tcb {
    public final /* synthetic */ byte L;
    public final /* synthetic */ ul3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t5a(ul3 ul3Var, Activity activity, oo4 oo4Var, byte b) {
        super(activity, oo4Var, 1, null);
        this.L = b;
        this.M = ul3Var;
    }

    @Override // tcb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        ul3 ul3Var = this.M;
        switch (b) {
            case 0:
                if (ul3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (ul3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (ul3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (ul3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

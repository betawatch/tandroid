// default package

import android.app.Activity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mz9 extends o5b {
    public final /* synthetic */ byte L;
    public final /* synthetic */ kj3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mz9(kj3 kj3Var, Activity activity, pl4 pl4Var, byte b) {
        super(activity, pl4Var, 1, null);
        this.L = b;
        this.M = kj3Var;
    }

    @Override // o5b, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        kj3 kj3Var = this.M;
        switch (b) {
            case 0:
                if (kj3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (kj3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (kj3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (kj3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

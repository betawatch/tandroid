// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v1a extends z7b {
    public final /* synthetic */ byte L;
    public final /* synthetic */ fk3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v1a(fk3 fk3Var, Activity activity, sm4 sm4Var, byte b) {
        super(activity, sm4Var, 1, null);
        this.L = b;
        this.M = fk3Var;
    }

    @Override // z7b, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        fk3 fk3Var = this.M;
        switch (b) {
            case 0:
                if (fk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (fk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (fk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (fk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

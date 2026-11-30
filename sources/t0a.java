// default package

import android.app.Activity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t0a extends u6b {
    public final /* synthetic */ byte L;
    public final /* synthetic */ mj3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t0a(mj3 mj3Var, Activity activity, ul4 ul4Var, byte b) {
        super(activity, ul4Var, 1, null);
        this.L = b;
        this.M = mj3Var;
    }

    @Override // u6b, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        mj3 mj3Var = this.M;
        switch (b) {
            case 0:
                if (mj3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (mj3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (mj3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (mj3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

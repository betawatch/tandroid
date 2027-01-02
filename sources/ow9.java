// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ow9 extends r0b {
    public final /* synthetic */ byte O;
    public final /* synthetic */ mj3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ow9(mj3 mj3Var, Activity activity, fl4 fl4Var, byte b) {
        super(activity, fl4Var, 1, null);
        this.O = b;
        this.P = mj3Var;
    }

    @Override // r0b, android.view.View
    public final void setVisibility(int i) {
        byte b = this.O;
        mj3 mj3Var = this.P;
        switch (b) {
            case 0:
                if (mj3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (mj3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (mj3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (mj3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

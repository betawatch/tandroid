// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qda extends rkb {
    public final /* synthetic */ byte O;
    public final /* synthetic */ io3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qda(io3 io3Var, Activity activity, js4 js4Var, byte b) {
        super(activity, js4Var, 1, null);
        this.O = b;
        this.P = io3Var;
    }

    @Override // rkb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.O;
        io3 io3Var = this.P;
        switch (b) {
            case 0:
                if (io3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (io3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (io3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (io3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

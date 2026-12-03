// default package

import android.app.Activity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class m2a extends t8b {
    public final /* synthetic */ byte L;
    public final /* synthetic */ zk3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m2a(zk3 zk3Var, Activity activity, mn4 mn4Var, byte b) {
        super(activity, mn4Var, 1, null);
        this.L = b;
        this.M = zk3Var;
    }

    @Override // t8b, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        zk3 zk3Var = this.M;
        switch (b) {
            case 0:
                if (zk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (zk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (zk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (zk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

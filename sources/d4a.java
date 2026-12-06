// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d4a extends pab {
    public final /* synthetic */ byte L;
    public final /* synthetic */ el3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d4a(el3 el3Var, Activity activity, wn4 wn4Var, byte b) {
        super(activity, wn4Var, 1, null);
        this.L = b;
        this.M = el3Var;
    }

    @Override // pab, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        el3 el3Var = this.M;
        switch (b) {
            case 0:
                if (el3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (el3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (el3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (el3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}

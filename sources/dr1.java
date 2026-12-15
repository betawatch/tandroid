// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dr1 extends zb2 {
    public final /* synthetic */ gw1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr1(gw1 gw1Var, Activity activity, int i, TLRPC.Document document, rxb rxbVar) {
        super(activity, i, document, rxbVar);
        this.O = gw1Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        gw1 gw1Var = this.O;
        float y2 = gw1Var.g1.getY() + y;
        this.L = gw1Var.m1.getBackgroundSizeY();
        this.K = y2;
    }
}

// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cr1 extends zb2 {
    public final /* synthetic */ gw1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr1(gw1 gw1Var, Activity activity, int i, TLRPC.Document document, cyb cybVar) {
        super(activity, i, document, cybVar);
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

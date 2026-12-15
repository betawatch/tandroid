// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cr1 extends zb2 {
    public final /* synthetic */ gw1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr1(gw1 gw1Var, Activity activity, int i, TLRPC.Document document, ayb aybVar) {
        super(activity, i, document, aybVar);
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

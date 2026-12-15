// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dr1 extends zb2 {
    public final /* synthetic */ gw1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr1(gw1 gw1Var, Activity activity, int i, TLRPC.Document document, yxb yxbVar) {
        super(activity, i, document, yxbVar);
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

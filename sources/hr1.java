// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hr1 extends xb2 {
    public final /* synthetic */ kw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr1(kw1 kw1Var, Activity activity, int i, TLRPC.Document document, iwb iwbVar) {
        super(activity, i, document, iwbVar);
        this.N = kw1Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        kw1 kw1Var = this.N;
        float y2 = kw1Var.g1.getY() + y;
        this.K = kw1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}

// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jq1 extends ab2 {
    public final /* synthetic */ ov1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq1(ov1 ov1Var, Activity activity, int i, TLRPC.Document document, atb atbVar) {
        super(activity, i, document, atbVar);
        this.N = ov1Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        ov1 ov1Var = this.N;
        float y2 = ov1Var.g1.getY() + y;
        this.K = ov1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}

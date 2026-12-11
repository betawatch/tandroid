// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class er1 extends vb2 {
    public final /* synthetic */ hw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er1(hw1 hw1Var, Activity activity, int i, TLRPC.Document document, ewb ewbVar) {
        super(activity, i, document, ewbVar);
        this.N = hw1Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        hw1 hw1Var = this.N;
        float y2 = hw1Var.g1.getY() + y;
        this.K = hw1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}

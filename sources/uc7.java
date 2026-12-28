// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uc7 extends od2 {
    public int Ke;
    public int Le;
    public int Me;
    public final /* synthetic */ vc7 Ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc7(vc7 vc7Var, Context context, int i, wie wieVar) {
        super(context, i, true, null, wieVar);
        this.Ne = vc7Var;
        this.Ke = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Le = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Me = -1;
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // od2
    public final oxa k3() {
        return oxa.d(1, this, this.Ne.I);
    }

    @Override // od2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Hb.x0 || i2 == 0 || this.Ke == Integer.MAX_VALUE || i4 == 0 || this.Le == Integer.MAX_VALUE) {
            return;
        }
        if (this.Me == (getMessageObject() == null ? 0 : getMessageObject().j1())) {
            if (!this.Ne.D0) {
                setTranslationY(-(i2 - this.Ke));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(h63.h).start();
            }
            this.Ke = getTop();
            this.Le = getBottom();
            this.Me = getMessageObject() != null ? getMessageObject().j1() : 0;
        }
    }
}

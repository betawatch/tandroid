// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ra7 extends ld2 {
    public int Pd;
    public int Qd;
    public int Rd;
    public final /* synthetic */ sa7 Sd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra7(sa7 sa7Var, Context context, int i, rtb rtbVar) {
        super(context, i, true, null, rtbVar);
        this.Sd = sa7Var;
        this.Pd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Qd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Rd = -1;
    }

    @Override // ld2
    public final dva Y2() {
        return dva.d(1, this, this.Sd.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // ld2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.yb.x0 || i2 == 0 || this.Pd == Integer.MAX_VALUE || i4 == 0 || this.Qd == Integer.MAX_VALUE) {
            return;
        }
        if (this.Rd == (getMessageObject() == null ? 0 : getMessageObject().e1())) {
            if (!this.Sd.A0) {
                setTranslationY(-(i2 - this.Pd));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(j63.h).start();
            }
            this.Pd = getTop();
            this.Qd = getBottom();
            this.Rd = getMessageObject() != null ? getMessageObject().e1() : 0;
        }
    }
}

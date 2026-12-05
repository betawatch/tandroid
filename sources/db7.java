// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class db7 extends ld2 {
    public int Pd;
    public int Qd;
    public int Rd;
    public final /* synthetic */ eb7 Sd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db7(eb7 eb7Var, Context context, int i, hvb hvbVar) {
        super(context, i, true, null, hvbVar);
        this.Sd = eb7Var;
        this.Pd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Qd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Rd = -1;
    }

    @Override // ld2
    public final rwa Y2() {
        return rwa.d(1, this, this.Sd.F);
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
        if (this.Rd == (getMessageObject() == null ? 0 : getMessageObject().f1())) {
            if (!this.Sd.A0) {
                setTranslationY(-(i2 - this.Pd));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(j63.h).start();
            }
            this.Pd = getTop();
            this.Qd = getBottom();
            this.Rd = getMessageObject() != null ? getMessageObject().f1() : 0;
        }
    }
}

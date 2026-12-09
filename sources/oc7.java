// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oc7 extends vd2 {
    public int Nd;
    public int Od;
    public int Pd;
    public final /* synthetic */ pc7 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc7(pc7 pc7Var, Context context, int i, iwb iwbVar) {
        super(context, i, true, null, iwbVar);
        this.Qd = pc7Var;
        this.Nd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Od = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Pd = -1;
    }

    @Override // vd2
    public final vxa W2() {
        return vxa.d(1, this, this.Qd.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // vd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.xb.x0 || i2 == 0 || this.Nd == Integer.MAX_VALUE || i4 == 0 || this.Od == Integer.MAX_VALUE) {
            return;
        }
        if (this.Pd == (getMessageObject() == null ? 0 : getMessageObject().f1())) {
            if (!this.Qd.A0) {
                setTranslationY(-(i2 - this.Nd));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(t63.h).start();
            }
            this.Nd = getTop();
            this.Od = getBottom();
            this.Pd = getMessageObject() != null ? getMessageObject().f1() : 0;
        }
    }
}

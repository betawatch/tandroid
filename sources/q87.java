// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q87 extends bd2 {
    public int Md;
    public int Nd;
    public int Od;
    public final /* synthetic */ r87 Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q87(r87 r87Var, Context context, int i, wqb wqbVar) {
        super(context, i, true, null, wqbVar);
        this.Pd = r87Var;
        this.Md = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Nd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Od = -1;
    }

    @Override // bd2
    public final hsa Y2() {
        return hsa.d(1, this, this.Pd.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // bd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.vb.x0 || i2 == 0 || this.Md == Integer.MAX_VALUE || i4 == 0 || this.Nd == Integer.MAX_VALUE) {
            return;
        }
        if (this.Od == (getMessageObject() == null ? 0 : getMessageObject().e1())) {
            if (!this.Pd.A0) {
                setTranslationY(-(i2 - this.Md));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(r53.h).start();
            }
            this.Md = getTop();
            this.Nd = getBottom();
            this.Od = getMessageObject() != null ? getMessageObject().e1() : 0;
        }
    }
}

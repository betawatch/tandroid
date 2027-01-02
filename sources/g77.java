// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g77 extends nb2 {
    public int Ye;
    public int Ze;
    public int af;
    public final /* synthetic */ h77 bf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g77(h77 h77Var, Context context, int i, ave aveVar) {
        super(context, i, true, null, aveVar);
        this.bf = h77Var;
        this.Ye = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Ze = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.af = -1;
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // nb2
    public final vna m3() {
        return vna.d(1, this, this.bf.I);
    }

    @Override // nb2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Vb.x0 || i2 == 0 || this.Ye == Integer.MAX_VALUE || i4 == 0 || this.Ze == Integer.MAX_VALUE) {
            return;
        }
        if (this.af == (getMessageObject() == null ? 0 : getMessageObject().j1())) {
            if (!this.bf.D0) {
                setTranslationY(-(i2 - this.Ye));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(q33.h).start();
            }
            this.Ye = getTop();
            this.Ze = getBottom();
            this.af = getMessageObject() != null ? getMessageObject().j1() : 0;
        }
    }
}

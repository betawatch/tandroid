// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pj7 extends dg2 {
    public int Ke;
    public int Le;
    public int Me;
    public final /* synthetic */ qj7 Ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj7(qj7 qj7Var, Context context, int i, z6c z6cVar) {
        super(context, i, true, null, z6cVar);
        this.Ne = qj7Var;
        this.Ke = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Le = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Me = -1;
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // dg2
    public final y7b j3() {
        return y7b.d(1, this, this.Ne.I);
    }

    @Override // dg2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Hb.x0 || i2 == 0 || this.Ke == Integer.MAX_VALUE || i4 == 0 || this.Le == Integer.MAX_VALUE) {
            return;
        }
        if (this.Me == (getMessageObject() == null ? 0 : getMessageObject().i1())) {
            if (!this.Ne.D0) {
                setTranslationY(-(i2 - this.Ke));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(k93.h).start();
            }
            this.Ke = getTop();
            this.Le = getBottom();
            this.Me = getMessageObject() != null ? getMessageObject().i1() : 0;
        }
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gj7 extends vf2 {
    public int Ke;
    public int Le;
    public int Me;
    public final /* synthetic */ hj7 Ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj7(hj7 hj7Var, Context context, int i, bqd bqdVar) {
        super(context, i, true, null, bqdVar);
        this.Ne = hj7Var;
        this.Ke = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Le = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Me = -1;
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // vf2
    public final r7b k3() {
        return r7b.d(1, this, this.Ne.I);
    }

    @Override // vf2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Hb.x0 || i2 == 0 || this.Ke == Integer.MAX_VALUE || i4 == 0 || this.Le == Integer.MAX_VALUE) {
            return;
        }
        if (this.Me == (getMessageObject() == null ? 0 : getMessageObject().i1())) {
            if (!this.Ne.D0) {
                setTranslationY(-(i2 - this.Ke));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(c93.h).start();
            }
            this.Ke = getTop();
            this.Le = getBottom();
            this.Me = getMessageObject() != null ? getMessageObject().i1() : 0;
        }
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uj7 extends wf2 {
    public int Ke;
    public int Le;
    public int Me;
    public final /* synthetic */ vj7 Ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj7(vj7 vj7Var, Context context, int i, krd krdVar) {
        super(context, i, true, null, krdVar);
        this.Ne = vj7Var;
        this.Ke = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Le = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Me = -1;
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // wf2
    public final q8b k3() {
        return q8b.d(1, this, this.Ne.I);
    }

    @Override // wf2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Hb.x0 || i2 == 0 || this.Ke == Integer.MAX_VALUE || i4 == 0 || this.Le == Integer.MAX_VALUE) {
            return;
        }
        if (this.Me == (getMessageObject() == null ? 0 : getMessageObject().i1())) {
            if (!this.Ne.D0) {
                setTranslationY(-(i2 - this.Ke));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(d93.h).start();
            }
            this.Ke = getTop();
            this.Le = getBottom();
            this.Me = getMessageObject() != null ? getMessageObject().i1() : 0;
        }
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ek7 extends eg2 {
    public int Ke;
    public int Le;
    public int Me;
    public final /* synthetic */ fk7 Ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek7(fk7 fk7Var, Context context, int i, h8c h8cVar) {
        super(context, i, true, null, h8cVar);
        this.Ne = fk7Var;
        this.Ke = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Le = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Me = -1;
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // eg2
    public final x8b j3() {
        return x8b.d(1, this, this.Ne.I);
    }

    @Override // eg2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Hb.x0 || i2 == 0 || this.Ke == Integer.MAX_VALUE || i4 == 0 || this.Le == Integer.MAX_VALUE) {
            return;
        }
        if (this.Me == (getMessageObject() == null ? 0 : getMessageObject().i1())) {
            if (!this.Ne.D0) {
                setTranslationY(-(i2 - this.Ke));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(m93.h).start();
            }
            this.Ke = getTop();
            this.Le = getBottom();
            this.Me = getMessageObject() != null ? getMessageObject().i1() : 0;
        }
    }
}

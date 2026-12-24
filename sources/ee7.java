// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ee7 extends yd2 {
    public int Ae;
    public int Be;
    public final /* synthetic */ fe7 Ce;
    public int ze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee7(fe7 fe7Var, Context context, int i, k0c k0cVar) {
        super(context, i, true, null, k0cVar);
        this.Ce = fe7Var;
        this.ze = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Ae = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Be = -1;
    }

    @Override // yd2
    public final c1b i3() {
        return c1b.d(1, this, this.Ce.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // yd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Ab.x0 || i2 == 0 || this.ze == Integer.MAX_VALUE || i4 == 0 || this.Ae == Integer.MAX_VALUE) {
            return;
        }
        if (this.Be == (getMessageObject() == null ? 0 : getMessageObject().i1())) {
            if (!this.Ce.A0) {
                setTranslationY(-(i2 - this.ze));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(a73.h).start();
            }
            this.ze = getTop();
            this.Ae = getBottom();
            this.Be = getMessageObject() != null ? getMessageObject().i1() : 0;
        }
    }
}

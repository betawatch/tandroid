// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bd7 extends yd2 {
    public int je;
    public int ke;
    public int le;
    public final /* synthetic */ cd7 me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd7(cd7 cd7Var, Context context, int i, ayb aybVar) {
        super(context, i, true, null, aybVar);
        this.me = cd7Var;
        this.je = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.ke = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.le = -1;
    }

    @Override // yd2
    public final cza Z2() {
        return cza.d(1, this, this.me.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // yd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Ab.x0 || i2 == 0 || this.je == Integer.MAX_VALUE || i4 == 0 || this.ke == Integer.MAX_VALUE) {
            return;
        }
        if (this.le == (getMessageObject() == null ? 0 : getMessageObject().f1())) {
            if (!this.me.A0) {
                setTranslationY(-(i2 - this.je));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(f73.h).start();
            }
            this.je = getTop();
            this.ke = getBottom();
            this.le = getMessageObject() != null ? getMessageObject().f1() : 0;
        }
    }
}

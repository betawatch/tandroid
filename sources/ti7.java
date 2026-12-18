// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ti7 extends bf2 {
    public int qe;
    public int re;
    public int se;
    public final /* synthetic */ ui7 te;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti7(ui7 ui7Var, Context context, int i, f6c f6cVar) {
        super(context, i, true, null, f6cVar);
        this.te = ui7Var;
        this.qe = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.re = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.se = -1;
    }

    @Override // bf2
    public final a7b b3() {
        return a7b.d(1, this, this.te.I);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // bf2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Hb.x0 || i2 == 0 || this.qe == Integer.MAX_VALUE || i4 == 0 || this.re == Integer.MAX_VALUE) {
            return;
        }
        if (this.se == (getMessageObject() == null ? 0 : getMessageObject().f1())) {
            if (!this.te.D0) {
                setTranslationY(-(i2 - this.qe));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(i83.h).start();
            }
            this.qe = getTop();
            this.re = getBottom();
            this.se = getMessageObject() != null ? getMessageObject().f1() : 0;
        }
    }
}

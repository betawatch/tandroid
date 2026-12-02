// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sa7 extends ld2 {
    public int Pd;
    public int Qd;
    public int Rd;
    public final /* synthetic */ ta7 Sd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa7(ta7 ta7Var, Context context, int i, stb stbVar) {
        super(context, i, true, null, stbVar);
        this.Sd = ta7Var;
        this.Pd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Qd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Rd = -1;
    }

    @Override // ld2
    public final eva Y2() {
        return eva.d(1, this, this.Sd.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // ld2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.yb.x0 || i2 == 0 || this.Pd == Integer.MAX_VALUE || i4 == 0 || this.Qd == Integer.MAX_VALUE) {
            return;
        }
        if (this.Rd == (getMessageObject() == null ? 0 : getMessageObject().e1())) {
            if (!this.Sd.A0) {
                setTranslationY(-(i2 - this.Pd));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(j63.h).start();
            }
            this.Pd = getTop();
            this.Qd = getBottom();
            this.Rd = getMessageObject() != null ? getMessageObject().e1() : 0;
        }
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ta7 extends md2 {
    public int Pd;
    public int Qd;
    public int Rd;
    public final /* synthetic */ ua7 Sd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta7(ua7 ua7Var, Context context, int i, stb stbVar) {
        super(context, i, true, null, stbVar);
        this.Sd = ua7Var;
        this.Pd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Qd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Rd = -1;
    }

    @Override // md2
    public final eva Y2() {
        return eva.d(1, this, this.Sd.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // md2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.yb.x0 || i2 == 0 || this.Pd == Integer.MAX_VALUE || i4 == 0 || this.Qd == Integer.MAX_VALUE) {
            return;
        }
        if (this.Rd == (getMessageObject() == null ? 0 : getMessageObject().f1())) {
            if (!this.Sd.A0) {
                setTranslationY(-(i2 - this.Pd));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(k63.h).start();
            }
            this.Pd = getTop();
            this.Qd = getBottom();
            this.Rd = getMessageObject() != null ? getMessageObject().f1() : 0;
        }
    }
}

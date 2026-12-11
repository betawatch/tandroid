// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cc7 extends td2 {
    public int Yd;
    public int Zd;
    public int ae;
    public final /* synthetic */ dc7 be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc7(dc7 dc7Var, Context context, int i, ewb ewbVar) {
        super(context, i, true, null, ewbVar);
        this.be = dc7Var;
        this.Yd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Zd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.ae = -1;
    }

    @Override // td2
    public final pxa a3() {
        return pxa.d(1, this, this.be.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // td2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.xb.x0 || i2 == 0 || this.Yd == Integer.MAX_VALUE || i4 == 0 || this.Zd == Integer.MAX_VALUE) {
            return;
        }
        if (this.ae == (getMessageObject() == null ? 0 : getMessageObject().f1())) {
            if (!this.be.A0) {
                setTranslationY(-(i2 - this.Yd));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(r63.h).start();
            }
            this.Yd = getTop();
            this.Zd = getBottom();
            this.ae = getMessageObject() != null ? getMessageObject().f1() : 0;
        }
    }
}

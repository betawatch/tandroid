// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jb7 extends qd2 {
    public int Nd;
    public int Od;
    public int Pd;
    public final /* synthetic */ kb7 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb7(kb7 kb7Var, Context context, int i, nvb nvbVar) {
        super(context, i, true, null, nvbVar);
        this.Qd = kb7Var;
        this.Nd = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Od = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Pd = -1;
    }

    @Override // qd2
    public final zwa W2() {
        return zwa.d(1, this, this.Qd.F);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // qd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.xb.x0 || i2 == 0 || this.Nd == Integer.MAX_VALUE || i4 == 0 || this.Od == Integer.MAX_VALUE) {
            return;
        }
        if (this.Pd == (getMessageObject() == null ? 0 : getMessageObject().f1())) {
            if (!this.Qd.A0) {
                setTranslationY(-(i2 - this.Nd));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(n63.h).start();
            }
            this.Nd = getTop();
            this.Od = getBottom();
            this.Pd = getMessageObject() != null ? getMessageObject().f1() : 0;
        }
    }
}

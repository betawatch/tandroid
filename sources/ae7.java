// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ae7 extends pd2 {
    public int Ye;
    public int Ze;
    public int af;
    public final /* synthetic */ be7 bf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae7(be7 be7Var, Context context, int i, ule uleVar) {
        super(context, i, true, null, uleVar);
        this.bf = be7Var;
        this.Ye = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.Ze = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.af = -1;
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // pd2
    public final jza m3() {
        return jza.d(1, this, this.bf.I);
    }

    @Override // pd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.Vb.x0 || i2 == 0 || this.Ye == Integer.MAX_VALUE || i4 == 0 || this.Ze == Integer.MAX_VALUE) {
            return;
        }
        if (this.af == (getMessageObject() == null ? 0 : getMessageObject().j1())) {
            if (!this.bf.D0) {
                setTranslationY(-(i2 - this.Ye));
                animate().translationY(0.0f).setDuration(320L).setInterpolator(i63.h).start();
            }
            this.Ye = getTop();
            this.Ze = getBottom();
            this.af = getMessageObject() != null ? getMessageObject().j1() : 0;
        }
    }
}

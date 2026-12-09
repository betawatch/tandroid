// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hy8 extends nma {
    public final /* synthetic */ iy8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy8(iy8 iy8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = iy8Var;
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new kk8(this, wn6Var, i, (byte) 28), 250L);
        }
    }
}

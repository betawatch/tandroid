// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sb3 extends nma {
    public final /* synthetic */ tb3 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb3(tb3 tb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = tb3Var;
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new ix2(this, wn6Var, i), 250L);
        }
    }
}

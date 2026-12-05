// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tw8 extends fla {
    public final /* synthetic */ uw8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw8(uw8 uw8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = uw8Var;
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            pl.f3(new ro8(this, lm6Var, i, (byte) 25), 250L);
        }
    }
}

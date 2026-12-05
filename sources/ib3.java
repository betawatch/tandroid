// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ib3 extends fla {
    public final /* synthetic */ jb3 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib3(jb3 jb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = jb3Var;
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            pl.f3(new yw2(this, lm6Var, i), 250L);
        }
    }
}

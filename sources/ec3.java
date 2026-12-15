// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ec3 extends wna {
    public final /* synthetic */ fc3 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec3(fc3 fc3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = fc3Var;
    }

    @Override // wna
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new ty2(this, wo6Var, i), 250L);
        }
    }
}

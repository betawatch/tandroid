// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ec3 extends qna {
    public final /* synthetic */ fc3 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec3(fc3 fc3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = fc3Var;
    }

    @Override // qna
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new ty2(this, ro6Var, i), 250L);
        }
    }
}

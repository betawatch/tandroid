// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cz8 extends tna {
    public final /* synthetic */ dz8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz8(dz8 dz8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = dz8Var;
    }

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new el8(this, to6Var, i), 250L);
        }
    }
}

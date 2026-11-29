// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ra3 extends dha {
    public final /* synthetic */ sa3 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra3(sa3 sa3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = sa3Var;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            hm.d3(new hw2(this, zj6Var, i), 250L);
        }
    }
}

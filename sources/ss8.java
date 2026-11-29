// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ss8 extends dha {
    public final /* synthetic */ ts8 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss8(ts8 ts8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = ts8Var;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            hm.d3(new lr8(this, zj6Var, i, (byte) 11), 250L);
        }
    }
}

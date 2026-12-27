// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i69 extends bwa {
    public final /* synthetic */ j69 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i69(j69 j69Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = j69Var;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            an.i3(new s39(this, dv6Var, i, (byte) 13), 250L);
        }
    }
}

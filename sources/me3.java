// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class me3 extends jwa {
    public final /* synthetic */ ne3 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me3(ne3 ne3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = ne3Var;
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            cn.h3(new yz2(this, jv6Var, i), 250L);
        }
    }
}

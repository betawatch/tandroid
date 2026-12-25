// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gza extends jwa {
    public final /* synthetic */ e T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gza(Context context, String str, String str2, z6c z6cVar, e eVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = eVar;
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        cn.h3(new v79(this.T2, jv6Var, i, (byte) 11), 100L);
    }
}

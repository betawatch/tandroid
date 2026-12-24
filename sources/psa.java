// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class psa extends tpa {
    public final /* synthetic */ e Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public psa(Context context, String str, String str2, k0c k0cVar, e eVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = eVar;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.h3(new b29(this.Q2, kp6Var, i, (byte) 11), 100L);
    }
}

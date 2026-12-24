// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jf5 extends tpa {
    public final /* synthetic */ jg5 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf5(jg5 jg5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = jg5Var;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = kp6Var.m();
            jg5 jg5Var = this.Q2;
            if (m == 1) {
                jg5Var.Y0().m(((TLRPC.Dialog) kp6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                jg5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(kp6Var.m()), null, null);
            }
        }
    }
}

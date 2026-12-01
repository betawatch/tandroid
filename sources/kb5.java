// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kb5 extends ija {
    public final /* synthetic */ jc5 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb5(jc5 jc5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = jc5Var;
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = gl6Var.m();
            jc5 jc5Var = this.Q2;
            if (m == 1) {
                jc5Var.X0().m(((TLRPC.Dialog) gl6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                jc5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(gl6Var.m()), null, null);
            }
        }
    }
}

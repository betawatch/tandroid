// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fn6 extends ija {
    public final /* synthetic */ gn6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn6(gn6 gn6Var, Context context, String str, String str2, ysb ysbVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.Q2 = gn6Var;
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        jn6 jn6Var = this.Q2.L;
        if (z) {
            if (gl6Var == null || gl6Var.m() != 1) {
                a0 = ve6.a0(null, null, 2131748933, ve6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) gl6Var.n(0)).id;
                a0 = (j == 0 || j == jn6Var.getUserConfig().e()) ? ve6.M0(2131748931, null) : ve6.a0(null, null, 2131748930, jn6Var.getMessagesController().A1(j, true));
            }
            h31 Q = p31.b0(jn6Var).Q(R.raw.forward, 36, gl.T2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}

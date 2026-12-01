// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p91 extends ija {
    public final /* synthetic */ yx0 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p91(Context context, String str, String str2, ysb ysbVar, yx0 yx0Var) {
        super(context, null, str, false, str2, false, ysbVar);
        this.Q2 = yx0Var;
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (gl6Var == null || gl6Var.m() != 1) {
                a0 = ve6.a0(null, null, 2131748933, ve6.G(gl6Var == null ? 1 : gl6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) gl6Var.n(0)).id;
                a0 = (j == 0 || j == bgc.h(this.a).e()) ? ve6.M0(2131748931, null) : ve6.a0(null, null, 2131748930, fg7.s1(this.a).A1(j, true));
            }
            h31 Q = new p31(this.Q2.E, this.H0).Q(R.raw.forward, 36, gl.T2(a0));
            Q.s = false;
            Q.j();
        }
    }
}

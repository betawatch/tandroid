// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gy8 extends ija {
    public final /* synthetic */ e Q2;
    public final /* synthetic */ bla R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy8(bla blaVar, Context context, String str, String str2, ysb ysbVar, e eVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.R2 = blaVar;
        this.Q2 = eVar;
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        p31 b0;
        if (!z || (b0 = p31.b0(this.Q2)) == null) {
            return;
        }
        if (gl6Var.m() == 1) {
            long j = gl6Var.j(0);
            if (j == bgc.h(this.a).n) {
                h31 G = b0.G(R.raw.saved_messages, 5000, gl.T2(ve6.a0(null, null, 2131749740, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    h31 G2 = b0.G(R.raw.forward, 5000, gl.T2(ve6.a0(null, null, 2131749744, tL_forumTopic != null ? tL_forumTopic.title : fg7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    h31 G3 = b0.G(R.raw.forward, 5000, gl.T2(ve6.a0(null, null, 2131749744, fg7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            h31 Q = b0.Q(R.raw.forward, 36, gl.T2(ve6.G(gl6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(gl6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.R2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}

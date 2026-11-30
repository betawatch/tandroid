// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uv8 extends xga {
    public final /* synthetic */ e U2;
    public final /* synthetic */ pia V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv8(pia piaVar, Context context, String str, String str2, kqb kqbVar, e eVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.V2 = piaVar;
        this.U2 = eVar;
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        e31 b0;
        if (!z || (b0 = e31.b0(this.U2)) == null) {
            return;
        }
        if (ej6Var.m() == 1) {
            long j = ej6Var.j(0);
            if (j == pdc.h(this.a).n) {
                w21 G = b0.G(R.raw.saved_messages, 5000, gl.T2(sc6.a0(null, null, 2131749740, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    w21 G2 = b0.G(R.raw.forward, 5000, gl.T2(sc6.a0(null, null, 2131749744, tL_forumTopic != null ? tL_forumTopic.title : ce7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    w21 G3 = b0.G(R.raw.forward, 5000, gl.T2(sc6.a0(null, null, 2131749744, ce7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            w21 Q = b0.Q(R.raw.forward, 36, gl.T2(sc6.G(ej6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(ej6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.V2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}

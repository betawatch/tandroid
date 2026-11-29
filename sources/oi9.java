// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class oi9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new oi9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        s67 s67Var;
        n27 n27Var;
        pi9 pi9Var = (pi9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        cl9 cl9Var = (cl9) ebcVar.I;
        pi9Var.a = ml0Var;
        pi9Var.T = cl9Var;
        pi9Var.N = nd6.a0;
        pi9Var.c(ml0Var);
        pi9Var.G.b();
        TLRPC.Document i = pi9Var.i();
        if (pi9Var.V != i) {
            pi9Var.V = i;
            if (i == null) {
                s67Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = pi9Var.n;
                long e = aec.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                ml0 ml0Var2 = pi9Var.a;
                if (ml0Var2 != null && (n27Var = ml0Var2.g) != null && !TextUtils.isEmpty(n27Var.e)) {
                    tL_message.attachPath = pi9Var.a.g.e;
                }
                s67Var = new s67(i2, tL_message, false, true);
            }
            pi9Var.U = s67Var;
        }
        pi9Var.g(i);
        pi9Var.m();
        if (pi9Var.O) {
            pi9Var.n(false);
        }
        pi9Var.requestLayout();
        pi9Var.invalidate();
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        pi9 pi9Var = new pi9(i, wqbVar, context);
        pi9Var.setBackground(new nj9(brb.v0(brb.d6, wqbVar)));
        pi9Var.a0 = true;
        return pi9Var;
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}

// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cw9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new cw9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        hh7 hh7Var;
        ed7 ed7Var;
        dw9 dw9Var = (dw9) view;
        jn0 jn0Var = (jn0) zaeVar.H;
        py9 py9Var = (py9) zaeVar.I;
        dw9Var.a = jn0Var;
        dw9Var.W = py9Var;
        dw9Var.Q = oo6.a0;
        dw9Var.c(jn0Var);
        dw9Var.J.b();
        TLRPC.Document j = dw9Var.j();
        if (dw9Var.b0 != j) {
            dw9Var.b0 = j;
            if (j == null) {
                hh7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(j.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i = dw9Var.n;
                long e = aee.h(i).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = j;
                tL_message.flags |= 768;
                jn0 jn0Var2 = dw9Var.a;
                if (jn0Var2 != null && (ed7Var = jn0Var2.g) != null && !TextUtils.isEmpty(ed7Var.e)) {
                    tL_message.attachPath = dw9Var.a.g.e;
                }
                hh7Var = new hh7(i, tL_message, false, true);
            }
            dw9Var.a0 = hh7Var;
        }
        dw9Var.h(j);
        dw9Var.l();
        if (dw9Var.R) {
            dw9Var.m(false);
        }
        dw9Var.requestLayout();
        dw9Var.invalidate();
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        dw9 dw9Var = new dw9(i, bqdVar, context);
        dw9Var.setBackground(new cx9(fqd.u0(fqd.X5, bqdVar)));
        dw9Var.d0 = true;
        return dw9Var;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}

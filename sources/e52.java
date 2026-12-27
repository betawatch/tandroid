// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n52 b;

    public /* synthetic */ e52(n52 n52Var, byte b) {
        this.a = b;
        this.b = n52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.ChatFull P0;
        TLRPC.Peer peer;
        byte b = this.a;
        n52 n52Var = this.b;
        switch (b) {
            case 0:
                n52Var.M.O();
                break;
            case 1:
                n52Var.d0();
                break;
            case 2:
                if (!n52Var.j0) {
                    d9d d9dVar = new d9d();
                    d9dVar.bot = kq7.w1(n52Var.T).s1(n52Var.O);
                    d9dVar.peer = kq7.w1(n52Var.T).n1(n52Var.P);
                    d9dVar.query_id = n52Var.Q;
                    d9dVar.silent = false;
                    if (n52Var.R != 0) {
                        wpa.B(n52Var.T);
                        int i = n52Var.R;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        d9dVar.reply_to = tL_inputReplyToMessage;
                        if (n52Var.S != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = kq7.w1(n52Var.T).n1(n52Var.S);
                            d9dVar.reply_to.flags |= 32;
                        }
                    } else if (n52Var.S != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        d9dVar.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = kq7.w1(n52Var.T).n1(n52Var.S);
                    }
                    if (n52Var.P < 0 && (P0 = kq7.w1(n52Var.T).P0(-n52Var.P)) != null && (peer = P0.default_send_as) != null) {
                        d9dVar.send_as = kq7.w1(n52Var.T).q1(peer);
                    }
                    ConnectionsManager.getInstance(n52Var.T).sendRequest(d9dVar, new sg(n52Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                n52Var.d.q1(n52Var, 0);
                n52Var.M.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                n52Var.M.l(true, false);
                break;
        }
    }
}

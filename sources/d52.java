// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m52 b;

    public /* synthetic */ d52(m52 m52Var, byte b) {
        this.a = b;
        this.b = m52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.ChatFull P0;
        TLRPC.Peer peer;
        byte b = this.a;
        m52 m52Var = this.b;
        switch (b) {
            case 0:
                m52Var.M.O();
                break;
            case 1:
                m52Var.d0();
                break;
            case 2:
                if (!m52Var.j0) {
                    t7d t7dVar = new t7d();
                    t7dVar.bot = wp7.w1(m52Var.T).s1(m52Var.O);
                    t7dVar.peer = wp7.w1(m52Var.T).n1(m52Var.P);
                    t7dVar.query_id = m52Var.Q;
                    t7dVar.silent = false;
                    if (m52Var.R != 0) {
                        xoa.B(m52Var.T);
                        int i = m52Var.R;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        t7dVar.reply_to = tL_inputReplyToMessage;
                        if (m52Var.S != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = wp7.w1(m52Var.T).n1(m52Var.S);
                            t7dVar.reply_to.flags |= 32;
                        }
                    } else if (m52Var.S != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        t7dVar.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = wp7.w1(m52Var.T).n1(m52Var.S);
                    }
                    if (m52Var.P < 0 && (P0 = wp7.w1(m52Var.T).P0(-m52Var.P)) != null && (peer = P0.default_send_as) != null) {
                        t7dVar.send_as = wp7.w1(m52Var.T).q1(peer);
                    }
                    ConnectionsManager.getInstance(m52Var.T).sendRequest(t7dVar, new sg(m52Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                m52Var.d.q1(m52Var, 0);
                m52Var.M.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                m52Var.M.l(true, false);
                break;
        }
    }
}

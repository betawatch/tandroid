// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;

    public /* synthetic */ o42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                x42Var.M.O();
                break;
            case 1:
                x42Var.d0();
                break;
            case 2:
                if (!x42Var.j0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = ep7.s1(x42Var.T).o1(x42Var.O);
                    tL_messages_prolongWebView.peer = ep7.s1(x42Var.T).j1(x42Var.P);
                    tL_messages_prolongWebView.query_id = x42Var.Q;
                    tL_messages_prolongWebView.silent = false;
                    if (x42Var.R != 0) {
                        noa.B(x42Var.T);
                        int i = x42Var.R;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (x42Var.S != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = ep7.s1(x42Var.T).j1(x42Var.S);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (x42Var.S != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = ep7.s1(x42Var.T).j1(x42Var.S);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (x42Var.P < 0 && (N0 = ep7.s1(x42Var.T).N0(-x42Var.P)) != null && (peer = N0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = ep7.s1(x42Var.T).m1(peer);
                        tL_messages_prolongWebView.flags |= TLObject.FLAG_13;
                    }
                    ConnectionsManager.getInstance(x42Var.T).sendRequest(tL_messages_prolongWebView, new uf(x42Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                x42Var.d.q1(x42Var, 0);
                x42Var.M.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                x42Var.M.l(true, false);
                break;
        }
    }
}

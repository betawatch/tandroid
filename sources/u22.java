// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u22 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e32 b;

    public /* synthetic */ u22(e32 e32Var, byte b) {
        this.a = b;
        this.b = e32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        e32 e32Var = this.b;
        switch (b) {
            case 0:
                e32Var.J.O();
                break;
            case 1:
                e32Var.d0();
                break;
            case 2:
                if (!e32Var.g0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = fg7.s1(e32Var.Q).o1(e32Var.L);
                    tL_messages_prolongWebView.peer = fg7.s1(e32Var.Q).j1(e32Var.M);
                    tL_messages_prolongWebView.query_id = e32Var.N;
                    tL_messages_prolongWebView.silent = false;
                    if (e32Var.O != 0) {
                        oca.B(e32Var.Q);
                        int i = e32Var.O;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (e32Var.P != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = fg7.s1(e32Var.Q).j1(e32Var.P);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (e32Var.P != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = fg7.s1(e32Var.Q).j1(e32Var.P);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (e32Var.M < 0 && (N0 = fg7.s1(e32Var.Q).N0(-e32Var.M)) != null && (peer = N0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = fg7.s1(e32Var.Q).m1(peer);
                        tL_messages_prolongWebView.flags |= TLObject.FLAG_13;
                    }
                    ConnectionsManager.getInstance(e32Var.Q).sendRequest(tL_messages_prolongWebView, new xe(e32Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                e32Var.d.q1(e32Var, 0);
                e32Var.J.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                e32Var.J.l(true, false);
                break;
        }
    }
}

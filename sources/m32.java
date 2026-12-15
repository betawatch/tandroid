// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w32 b;

    public /* synthetic */ m32(w32 w32Var, byte b) {
        this.a = b;
        this.b = w32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        w32 w32Var = this.b;
        switch (b) {
            case 0:
                w32Var.J.O();
                break;
            case 1:
                w32Var.e0();
                break;
            case 2:
                if (!w32Var.g0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = lj7.s1(w32Var.Q).o1(w32Var.L);
                    tL_messages_prolongWebView.peer = lj7.s1(w32Var.Q).j1(w32Var.M);
                    tL_messages_prolongWebView.query_id = w32Var.N;
                    tL_messages_prolongWebView.silent = false;
                    if (w32Var.O != 0) {
                        qga.B(w32Var.Q);
                        int i = w32Var.O;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (w32Var.P != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = lj7.s1(w32Var.Q).j1(w32Var.P);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (w32Var.P != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = lj7.s1(w32Var.Q).j1(w32Var.P);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (w32Var.M < 0 && (N0 = lj7.s1(w32Var.Q).N0(-w32Var.M)) != null && (peer = N0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = lj7.s1(w32Var.Q).m1(peer);
                        tL_messages_prolongWebView.flags |= TLObject.FLAG_13;
                    }
                    ConnectionsManager.getInstance(w32Var.Q).sendRequest(tL_messages_prolongWebView, new tf(w32Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                w32Var.d.q1(w32Var, 0);
                w32Var.J.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                w32Var.J.l(true, false);
                break;
        }
    }
}

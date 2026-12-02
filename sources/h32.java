// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r32 b;

    public /* synthetic */ h32(r32 r32Var, byte b) {
        this.a = b;
        this.b = r32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        r32 r32Var = this.b;
        switch (b) {
            case 0:
                r32Var.J.O();
                break;
            case 1:
                r32Var.d0();
                break;
            case 2:
                if (!r32Var.g0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = zg7.s1(r32Var.Q).o1(r32Var.L);
                    tL_messages_prolongWebView.peer = zg7.s1(r32Var.Q).j1(r32Var.M);
                    tL_messages_prolongWebView.query_id = r32Var.N;
                    tL_messages_prolongWebView.silent = false;
                    if (r32Var.O != 0) {
                        dda.B(r32Var.Q);
                        int i = r32Var.O;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (r32Var.P != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = zg7.s1(r32Var.Q).j1(r32Var.P);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (r32Var.P != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = zg7.s1(r32Var.Q).j1(r32Var.P);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (r32Var.M < 0 && (N0 = zg7.s1(r32Var.Q).N0(-r32Var.M)) != null && (peer = N0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = zg7.s1(r32Var.Q).m1(peer);
                        tL_messages_prolongWebView.flags |= TLObject.FLAG_13;
                    }
                    ConnectionsManager.getInstance(r32Var.Q).sendRequest(tL_messages_prolongWebView, new ff(r32Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                r32Var.d.q1(r32Var, 0);
                r32Var.J.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                r32Var.J.l(true, false);
                break;
        }
    }
}

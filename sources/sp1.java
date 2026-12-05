// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ e97 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ e97 w;

    public /* synthetic */ sp1(bw1 bw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, e97 e97Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, e97 e97Var2, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = e97Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = e97Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bw1 bw1Var = this.b;
                bw1Var.z6(new sp1(bw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                bw1 bw1Var2 = this.b;
                if (this.c == bw1Var2.jd) {
                    bw1Var2.ld = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            kh7.g5(ag6.M0(2131752411, null), bw1Var2);
                            bw1Var2.md = 0;
                            bw1Var2.nd = false;
                            bw1Var2.A0.l1();
                            break;
                        }
                    } else {
                        bw1Var2.qd = (TLRPC.messages_Messages) tLObject;
                    }
                    bw1Var2.Pa(bw1Var2.pd, bw1Var2.qd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ u87 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ u87 w;

    public /* synthetic */ up1(cw1 cw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, u87 u87Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, u87 u87Var2, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = u87Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = u87Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cw1 cw1Var = this.b;
                cw1Var.z6(new up1(cw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                cw1 cw1Var2 = this.b;
                if (this.c == cw1Var2.ed) {
                    cw1Var2.gd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            ah7.g5(qf6.M0(2131752411, null), cw1Var2);
                            cw1Var2.hd = 0;
                            cw1Var2.id = false;
                            cw1Var2.A0.m1();
                            break;
                        }
                    } else {
                        cw1Var2.ld = (TLRPC.messages_Messages) tLObject;
                    }
                    cw1Var2.Pa(cw1Var2.kd, cw1Var2.ld, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

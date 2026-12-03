// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ s87 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ s87 w;

    public /* synthetic */ tp1(bw1 bw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, s87 s87Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, s87 s87Var2, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = s87Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = s87Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bw1 bw1Var = this.b;
                bw1Var.z6(new tp1(bw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                bw1 bw1Var2 = this.b;
                if (this.c == bw1Var2.ed) {
                    bw1Var2.gd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            yg7.e5(of6.M0(2131752411, null), bw1Var2);
                            bw1Var2.hd = 0;
                            bw1Var2.id = false;
                            bw1Var2.A0.m1();
                            break;
                        }
                    } else {
                        bw1Var2.ld = (TLRPC.messages_Messages) tLObject;
                    }
                    bw1Var2.Pa(bw1Var2.kd, bw1Var2.ld, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

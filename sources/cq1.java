// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ pa7 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ pa7 w;

    public /* synthetic */ cq1(kw1 kw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, pa7 pa7Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, pa7 pa7Var2, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = pa7Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = pa7Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                kw1 kw1Var = this.b;
                kw1Var.z6(new cq1(kw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                kw1 kw1Var2 = this.b;
                if (this.c == kw1Var2.jd) {
                    kw1Var2.ld = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            xi7.g5(kh6.M0(2131752412, null), kw1Var2);
                            kw1Var2.md = 0;
                            kw1Var2.nd = false;
                            kw1Var2.A0.m1();
                            break;
                        }
                    } else {
                        kw1Var2.qd = (TLRPC.messages_Messages) tLObject;
                    }
                    kw1Var2.Pa(kw1Var2.pd, kw1Var2.qd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

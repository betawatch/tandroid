// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ t87 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ t87 w;

    public /* synthetic */ tp1(bw1 bw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, t87 t87Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, t87 t87Var2, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = t87Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = t87Var2;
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
                            zg7.e5(pf6.M0(2131752411, null), bw1Var2);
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

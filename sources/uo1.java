// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ a77 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ a77 w;

    public /* synthetic */ uo1(cv1 cv1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, a77 a77Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, a77 a77Var2, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = a77Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = a77Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cv1 cv1Var = this.b;
                cv1Var.y6(new uo1(cv1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                cv1 cv1Var2 = this.b;
                if (this.c == cv1Var2.ed) {
                    cv1Var2.gd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            ef7.f5(xd6.M0(2131752411, null), cv1Var2);
                            cv1Var2.hd = 0;
                            cv1Var2.id = false;
                            cv1Var2.A0.k1();
                            break;
                        }
                    } else {
                        cv1Var2.ld = (TLRPC.messages_Messages) tLObject;
                    }
                    cv1Var2.Oa(cv1Var2.kd, cv1Var2.ld, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

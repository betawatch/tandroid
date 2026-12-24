// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getDiscussionMessage;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ fi7 h;
    public final /* synthetic */ TLMethod_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ fi7 w;

    public /* synthetic */ tr1(yx1 yx1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, fi7 fi7Var, TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, fi7 fi7Var2, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = fi7Var;
        this.n = tLMethod_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = fi7Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yx1 yx1Var = this.b;
                yx1Var.F6(new tr1(yx1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                yx1 yx1Var2 = this.b;
                if (this.c == yx1Var2.ud) {
                    yx1Var2.wd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            pq7.k5(xo6.M0(2131752381, null), yx1Var2);
                            yx1Var2.xd = 0;
                            yx1Var2.yd = false;
                            yx1Var2.E0.n1();
                            break;
                        }
                    } else {
                        yx1Var2.Bd = (TLRPC.messages_Messages) tLObject;
                    }
                    yx1Var2.Wa(yx1Var2.Ad, yx1Var2.Bd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

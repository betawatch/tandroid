// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ y57 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ y57 w;

    public /* synthetic */ uo1(cv1 cv1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, y57 y57Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, y57 y57Var2, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = y57Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = y57Var2;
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
                if (this.c == cv1Var2.bd) {
                    cv1Var2.dd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            ce7.f5(sc6.M0(2131752411, null), cv1Var2);
                            cv1Var2.ed = 0;
                            cv1Var2.fd = false;
                            cv1Var2.A0.k1();
                            break;
                        }
                    } else {
                        cv1Var2.id = (TLRPC.messages_Messages) tLObject;
                    }
                    cv1Var2.Pa(cv1Var2.hd, cv1Var2.id, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

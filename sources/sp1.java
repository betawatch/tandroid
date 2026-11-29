// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ s67 h;
    public final /* synthetic */ TLRPC.TL_messages_getDiscussionMessage n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ s67 w;

    public /* synthetic */ sp1(zv1 zv1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, s67 s67Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, s67 s67Var2, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = s67Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = s67Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zv1 zv1Var = this.b;
                zv1Var.z6(new sp1(zv1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                zv1 zv1Var2 = this.b;
                if (this.c == zv1Var2.dd) {
                    zv1Var2.fd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            ye7.g5(nd6.M0(2131752387, null), zv1Var2);
                            zv1Var2.gd = 0;
                            zv1Var2.hd = false;
                            zv1Var2.A0.j1();
                            break;
                        }
                    } else {
                        zv1Var2.kd = (TLRPC.messages_Messages) tLObject;
                    }
                    zv1Var2.Qa(zv1Var2.jd, zv1Var2.kd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

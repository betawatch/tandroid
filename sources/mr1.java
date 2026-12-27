// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ hh7 h;
    public final /* synthetic */ r4d n;
    public final /* synthetic */ TLRPC.Chat r;
    public final /* synthetic */ int s;
    public final /* synthetic */ hh7 w;

    public /* synthetic */ mr1(qx1 qx1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, hh7 hh7Var, r4d r4dVar, TLRPC.Chat chat, int i3, hh7 hh7Var2, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = hh7Var;
        this.n = r4dVar;
        this.r = chat;
        this.s = i3;
        this.w = hh7Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qx1 qx1Var = this.b;
                qx1Var.G6(new mr1(qx1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                qx1 qx1Var2 = this.b;
                if (this.c == qx1Var2.vd) {
                    qx1Var2.xd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            wp7.m5(oo6.M0(2131752381, null), qx1Var2);
                            qx1Var2.yd = 0;
                            qx1Var2.zd = false;
                            qx1Var2.E0.n1();
                            break;
                        }
                    } else {
                        qx1Var2.Cd = (TLRPC.messages_Messages) tLObject;
                    }
                    qx1Var2.ab(qx1Var2.Bd, qx1Var2.Cd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

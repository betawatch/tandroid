// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ dc7 h;
    public final /* synthetic */ w0e n;
    public final /* synthetic */ bxb r;
    public final /* synthetic */ int s;
    public final /* synthetic */ dc7 w;

    public /* synthetic */ gq1(yv1 yv1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, dc7 dc7Var, w0e w0eVar, bxb bxbVar, int i3, dc7 dc7Var2, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = dc7Var;
        this.n = w0eVar;
        this.r = bxbVar;
        this.s = i3;
        this.w = dc7Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                yv1Var.G6(new gq1(yv1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                yv1 yv1Var2 = this.b;
                if (this.c == yv1Var2.vd) {
                    yv1Var2.xd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            mk7.k5(fj6.M0(2131752381, null), yv1Var2);
                            yv1Var2.yd = 0;
                            yv1Var2.zd = false;
                            yv1Var2.E0.n1();
                            break;
                        }
                    } else {
                        yv1Var2.Cd = (ifd) tLObject;
                    }
                    yv1Var2.ab(yv1Var2.Bd, yv1Var2.Cd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

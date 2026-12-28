// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ int f;
    public final /* synthetic */ xa7 h;
    public final /* synthetic */ byd n;
    public final /* synthetic */ tub r;
    public final /* synthetic */ int s;
    public final /* synthetic */ xa7 w;

    public /* synthetic */ bq1(yv1 yv1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, xa7 xa7Var, byd bydVar, tub tubVar, int i3, xa7 xa7Var2, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = xa7Var;
        this.n = bydVar;
        this.r = tubVar;
        this.s = i3;
        this.w = xa7Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                yv1Var.G6(new bq1(yv1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                yv1 yv1Var2 = this.b;
                if (this.c == yv1Var2.vd) {
                    yv1Var2.xd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            gj7.m5(ki6.M0(2131752381, null), yv1Var2);
                            yv1Var2.yd = 0;
                            yv1Var2.zd = false;
                            yv1Var2.E0.n1();
                            break;
                        }
                    } else {
                        yv1Var2.Cd = (pcd) tLObject;
                    }
                    yv1Var2.ab(yv1Var2.Bd, yv1Var2.Cd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

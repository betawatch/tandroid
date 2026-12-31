// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ jxb e;
    public final /* synthetic */ int f;
    public final /* synthetic */ z77 h;
    public final /* synthetic */ x9e n;
    public final /* synthetic */ iqb r;
    public final /* synthetic */ int s;
    public final /* synthetic */ z77 w;

    public /* synthetic */ kp1(wu1 wu1Var, int i, TLObject tLObject, jxb jxbVar, int i2, z77 z77Var, x9e x9eVar, iqb iqbVar, int i3, z77 z77Var2, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = i;
        this.d = tLObject;
        this.e = jxbVar;
        this.f = i2;
        this.h = z77Var;
        this.n = x9eVar;
        this.r = iqbVar;
        this.s = i3;
        this.w = z77Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wu1 wu1Var = this.b;
                wu1Var.G6(new kp1(wu1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                wu1 wu1Var2 = this.b;
                if (this.c == wu1Var2.vd) {
                    wu1Var2.xd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            gg7.k5(rf6.M0(2131752381, null), wu1Var2);
                            wu1Var2.yd = 0;
                            wu1Var2.zd = false;
                            wu1Var2.E0.n1();
                            break;
                        }
                    } else {
                        wu1Var2.Cd = (pnd) tLObject;
                    }
                    wu1Var2.ab(wu1Var2.Bd, wu1Var2.Cd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

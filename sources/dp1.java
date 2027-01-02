// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ bvb e;
    public final /* synthetic */ int f;
    public final /* synthetic */ n57 h;
    public final /* synthetic */ cae n;
    public final /* synthetic */ jlb r;
    public final /* synthetic */ int s;
    public final /* synthetic */ n57 w;

    public /* synthetic */ dp1(ku1 ku1Var, int i, TLObject tLObject, bvb bvbVar, int i2, n57 n57Var, cae caeVar, jlb jlbVar, int i3, n57 n57Var2, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = i;
        this.d = tLObject;
        this.e = bvbVar;
        this.f = i2;
        this.h = n57Var;
        this.n = caeVar;
        this.r = jlbVar;
        this.s = i3;
        this.w = n57Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ku1 ku1Var = this.b;
                ku1Var.G6(new dp1(ku1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                break;
            default:
                ku1 ku1Var2 = this.b;
                if (this.c == ku1Var2.vd) {
                    ku1Var2.xd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject == null) {
                        if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                            rd7.k5(md6.M0(2131752381, null), ku1Var2);
                            ku1Var2.yd = 0;
                            ku1Var2.zd = false;
                            ku1Var2.E0.n1();
                            break;
                        }
                    } else {
                        ku1Var2.Cd = (und) tLObject;
                    }
                    ku1Var2.ab(ku1Var2.Bd, ku1Var2.Cd, this.f, this.h, this.n, this.r, this.s, this.w);
                    break;
                }
                break;
        }
    }
}

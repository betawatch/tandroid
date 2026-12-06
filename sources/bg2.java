// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg2 implements iyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cg2 b;

    public /* synthetic */ bg2(cg2 cg2Var, byte b) {
        this.a = b;
        this.b = cg2Var;
    }

    @Override // iyb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        cg2 cg2Var = this.b;
        switch (b) {
            case 0:
                jg2 jg2Var = cg2Var.a;
                jg2Var.N1.d();
                jg2Var.dismiss();
                break;
            default:
                jg2 jg2Var2 = cg2Var.a;
                jg2Var2.N1.d();
                jg2Var2.dismiss();
                break;
        }
    }
}

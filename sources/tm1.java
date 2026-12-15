// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements umc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ tm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // umc
    public final Object run() {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                return gw1Var.getSimpleMenuOverlay();
            default:
                if (bf6.e(65536) && pxb.c()) {
                    pxb pxbVar = gw1Var.y0;
                    if (pxbVar == null || pxbVar.e) {
                        if (gw1Var.getParentActivity() != null && pxb.c() && gw1Var.A0 != null && gw1Var.m1 != null) {
                            pxb pxbVar2 = gw1Var.y0;
                            if (pxbVar2 != null) {
                                bm.E2(pxbVar2);
                            }
                            pxb pxbVar3 = new pxb(gw1Var.getParentActivity(), new hk1(gw1Var, r1, (byte) 3));
                            gw1Var.y0 = pxbVar3;
                            pxb[] pxbVarArr = {pxbVar3};
                            uu1 uu1Var = gw1Var.m1;
                            uu1Var.addView(pxbVar3, uu1Var.indexOfChild(gw1Var.A0) + 1, l3f.c(-1.0f, -1));
                        }
                    }
                    return gw1Var.y0;
                }
                return null;
        }
    }
}

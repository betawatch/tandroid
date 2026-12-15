// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements rmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ tm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // rmc
    public final Object run() {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                return gw1Var.getSimpleMenuOverlay();
            default:
                if (ze6.e(65536) && nxb.c()) {
                    nxb nxbVar = gw1Var.y0;
                    if (nxbVar == null || nxbVar.e) {
                        if (gw1Var.getParentActivity() != null && nxb.c() && gw1Var.A0 != null && gw1Var.m1 != null) {
                            nxb nxbVar2 = gw1Var.y0;
                            if (nxbVar2 != null) {
                                bm.E2(nxbVar2);
                            }
                            nxb nxbVar3 = new nxb(gw1Var.getParentActivity(), new hk1(gw1Var, r1, (byte) 3));
                            gw1Var.y0 = nxbVar3;
                            nxb[] nxbVarArr = {nxbVar3};
                            uu1 uu1Var = gw1Var.m1;
                            uu1Var.addView(nxbVar3, uu1Var.indexOfChild(gw1Var.A0) + 1, j3f.c(-1.0f, -1));
                        }
                    }
                    return gw1Var.y0;
                }
                return null;
        }
    }
}

// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj6 implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im6 b;

    public /* synthetic */ cj6(im6 im6Var, byte b) {
        this.a = b;
        this.b = im6Var;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        im6 im6Var = this.b;
        switch (b) {
            case 0:
                im6Var.b[im6Var.a].d();
                im6Var.y1(true, true);
                break;
            default:
                im6Var.m0 = true;
                if (im6Var.a != 0) {
                    im6Var.J1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}

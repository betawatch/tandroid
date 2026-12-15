// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng2 implements o0c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og2 b;

    public /* synthetic */ ng2(og2 og2Var, byte b) {
        this.a = b;
        this.b = og2Var;
    }

    @Override // o0c
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        og2 og2Var = this.b;
        switch (b) {
            case 0:
                vg2 vg2Var = og2Var.a;
                vg2Var.N1.d();
                vg2Var.dismiss();
                break;
            default:
                vg2 vg2Var2 = og2Var.a;
                vg2Var2.N1.d();
                vg2Var2.dismiss();
                break;
        }
    }
}

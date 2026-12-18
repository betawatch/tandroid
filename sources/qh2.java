// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh2 implements e9c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh2 b;

    public /* synthetic */ qh2(rh2 rh2Var, byte b) {
        this.a = b;
        this.b = rh2Var;
    }

    @Override // e9c
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        rh2 rh2Var = this.b;
        switch (b) {
            case 0:
                yh2 yh2Var = rh2Var.a;
                yh2Var.Q1.d();
                yh2Var.dismiss();
                break;
            default:
                yh2 yh2Var2 = rh2Var.a;
                yh2Var2.Q1.d();
                yh2Var2.dismiss();
                break;
        }
    }
}

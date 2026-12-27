// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji2 implements zsd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki2 b;

    public /* synthetic */ ji2(ki2 ki2Var, byte b) {
        this.a = b;
        this.b = ki2Var;
    }

    @Override // zsd
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ki2 ki2Var = this.b;
        switch (b) {
            case 0:
                si2 si2Var = ki2Var.a;
                si2Var.Q1.d();
                si2Var.dismiss();
                break;
            default:
                si2 si2Var2 = ki2Var.a;
                si2Var2.Q1.d();
                si2Var2.dismiss();
                break;
        }
    }
}

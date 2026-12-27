// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi2 implements zsd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s42 b;
    public final /* synthetic */ xj1 c;

    public /* synthetic */ gi2(s42 s42Var, xj1 xj1Var, byte b) {
        this.a = b;
        this.b = s42Var;
        this.c = xj1Var;
    }

    @Override // zsd
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        xj1 xj1Var = this.c;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                s42Var.d();
                xj1Var.a(wallPaper);
                break;
            default:
                s42Var.d();
                xj1Var.a(wallPaper);
                break;
        }
    }
}

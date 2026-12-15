// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg2 implements v0c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;
    public final /* synthetic */ mi1 c;

    public /* synthetic */ kg2(b32 b32Var, mi1 mi1Var, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = mi1Var;
    }

    @Override // v0c
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        mi1 mi1Var = this.c;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.d();
                mi1Var.a(wallPaper);
                break;
            default:
                b32Var.d();
                mi1Var.a(wallPaper);
                break;
        }
    }
}

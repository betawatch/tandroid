// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe2 implements mub {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re2 b;

    public /* synthetic */ qe2(re2 re2Var, byte b) {
        this.a = b;
        this.b = re2Var;
    }

    @Override // mub
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        re2 re2Var = this.b;
        switch (b) {
            case 0:
                ye2 ye2Var = re2Var.a;
                ye2Var.R1.H();
                ye2Var.dismiss();
                break;
            default:
                ye2 ye2Var2 = re2Var.a;
                ye2Var2.R1.H();
                ye2Var2.dismiss();
                break;
        }
    }
}

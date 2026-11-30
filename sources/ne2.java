// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne2 implements mub {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;
    public final /* synthetic */ ch1 c;

    public /* synthetic */ ne2(s12 s12Var, ch1 ch1Var, byte b) {
        this.a = b;
        this.b = s12Var;
        this.c = ch1Var;
    }

    @Override // mub
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ch1 ch1Var = this.c;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.H();
                ch1Var.a(wallPaper);
                break;
            default:
                s12Var.H();
                ch1Var.a(wallPaper);
                break;
        }
    }
}

// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me2 implements etb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;
    public final /* synthetic */ ch1 c;

    public /* synthetic */ me2(s12 s12Var, ch1 ch1Var, byte b) {
        this.a = b;
        this.b = s12Var;
        this.c = ch1Var;
    }

    @Override // etb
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

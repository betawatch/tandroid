// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i52 implements gj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p52 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ i52(p52 p52Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = p52Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                p52Var.F0.b(this.c, p52Var.G0, z, i, 0L);
                p52Var.d.W(true);
                break;
            default:
                p52Var.F0.b(this.c, p52Var.G0, z, i, 0L);
                p52Var.d.W(true);
                break;
        }
    }
}

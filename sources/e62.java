// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e62 implements bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l62 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ e62(l62 l62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = l62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        l62 l62Var = this.b;
        switch (b) {
            case 0:
                l62Var.F0.b(this.c, l62Var.G0, z, i, 0L);
                l62Var.d.W(true);
                break;
            default:
                l62Var.F0.b(this.c, l62Var.G0, z, i, 0L);
                l62Var.d.W(true);
                break;
        }
    }
}

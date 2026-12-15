// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b62 implements bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ b62(i62 i62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                i62Var.F0.b(this.c, i62Var.G0, z, i, 0L);
                i62Var.d.W(true);
                break;
            default:
                i62Var.F0.b(this.c, i62Var.G0, z, i, 0L);
                i62Var.d.W(true);
                break;
        }
    }
}

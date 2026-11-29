// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n52 implements hk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t52 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ n52(t52 t52Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = t52Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        t52 t52Var = this.b;
        switch (b) {
            case 0:
                t52Var.o0.b(this.c, t52Var.p0, z, i, 0L);
                t52Var.b.a(true);
                break;
            default:
                t52Var.o0.b(this.c, t52Var.p0, z, i, 0L);
                t52Var.b.a(true);
                break;
        }
    }
}

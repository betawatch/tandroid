// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t52 implements ok {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a62 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ t52(a62 a62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = a62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        a62 a62Var = this.b;
        switch (b) {
            case 0:
                a62Var.I0.c(this.c, a62Var.J0, z, i, 0L);
                a62Var.d.V(true);
                break;
            default:
                a62Var.I0.c(this.c, a62Var.J0, z, i, 0L);
                a62Var.d.V(true);
                break;
        }
    }
}

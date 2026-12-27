// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s72 implements bl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z72 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ s72(z72 z72Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = z72Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        z72 z72Var = this.b;
        switch (b) {
            case 0:
                z72Var.I0.b(this.c, z72Var.J0, z, i, 0L);
                z72Var.d.V(true);
                break;
            default:
                z72Var.I0.b(this.c, z72Var.J0, z, i, 0L);
                z72Var.d.V(true);
                break;
        }
    }
}

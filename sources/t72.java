// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements bl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a82 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ t72(a82 a82Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = a82Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        a82 a82Var = this.b;
        switch (b) {
            case 0:
                a82Var.I0.b(this.c, a82Var.J0, z, i, 0L);
                a82Var.d.V(true);
                break;
            default:
                a82Var.I0.b(this.c, a82Var.J0, z, i, 0L);
                a82Var.d.V(true);
                break;
        }
    }
}

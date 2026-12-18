// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d72 implements ck {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k72 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ d72(k72 k72Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = k72Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
                k72Var.I0.b(this.c, k72Var.J0, z, i, 0L);
                k72Var.d.V(true);
                break;
            default:
                k72Var.I0.b(this.c, k72Var.J0, z, i, 0L);
                k72Var.d.V(true);
                break;
        }
    }
}

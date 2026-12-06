// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements vj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h62 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ a62(h62 h62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = h62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
                h62Var.F0.b(this.c, h62Var.G0, z, i, 0L);
                h62Var.d.W(true);
                break;
            default:
                h62Var.F0.b(this.c, h62Var.G0, z, i, 0L);
                h62Var.d.W(true);
                break;
        }
    }
}

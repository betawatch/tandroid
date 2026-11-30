// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r42 implements gj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ r42(x42 x42Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = x42Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                x42Var.o0.b(this.c, x42Var.p0, z, i, 0L);
                x42Var.b.a(true);
                break;
            default:
                x42Var.o0.b(this.c, x42Var.p0, z, i, 0L);
                x42Var.b.a(true);
                break;
        }
    }
}

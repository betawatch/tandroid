// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u52 implements ok {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b62 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ u52(b62 b62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = b62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        b62 b62Var = this.b;
        switch (b) {
            case 0:
                b62Var.I0.c(this.c, b62Var.J0, z, i, 0L);
                b62Var.d.W(true);
                break;
            default:
                b62Var.I0.c(this.c, b62Var.J0, z, i, 0L);
                b62Var.d.W(true);
                break;
        }
    }
}

// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bc b;

    public /* synthetic */ nb(bc bcVar, byte b) {
        this.a = b;
        this.b = bcVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        bc bcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new yf2(bcVar, (TLRPC.UserFull) obj, (byte) 22));
                break;
            case 1:
                bcVar.b0.commission_permille = ((Integer) obj).intValue();
                bcVar.L0();
                break;
            default:
                bcVar.b0.duration_months = ((Integer) bcVar.d0.get(((Integer) obj).intValue())).intValue();
                bcVar.L0();
                break;
        }
    }
}

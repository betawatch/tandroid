// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rzc implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vzc b;

    public /* synthetic */ rzc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override // shc
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                vzcVar.e0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!vzcVar.isFinished && (l7Var = vzcVar.O) != null) {
                    if (user != null) {
                        gl.u1(l7Var);
                        vzcVar.l0(null, user);
                        break;
                    } else {
                        gl.d3(new szc(vzcVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}

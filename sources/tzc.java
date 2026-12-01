// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tzc implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xzc b;

    public /* synthetic */ tzc(xzc xzcVar, byte b) {
        this.a = b;
        this.b = xzcVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        xzc xzcVar = this.b;
        switch (b) {
            case 0:
                xzcVar.f0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!xzcVar.isFinished && (l7Var = xzcVar.O) != null) {
                    if (user != null) {
                        gl.u1(l7Var);
                        xzcVar.m0(null, user);
                        break;
                    } else {
                        gl.d3(new uzc(xzcVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}

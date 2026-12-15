// default package

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ab5 implements cnc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ab5(ib5 ib5Var, eb5 eb5Var, o85 o85Var, boolean z, b95 b95Var) {
        this.c = ib5Var;
        this.d = eb5Var;
        this.e = o85Var;
        this.b = z;
        this.f = b95Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ib5 ib5Var = (ib5) obj5;
                eb5 eb5Var = (eb5) obj4;
                o85 o85Var = (o85) obj3;
                b95 b95Var = (b95) obj2;
                byte[] bArr = (byte[]) obj;
                if (!ib5Var.i(eb5Var) && ib5Var.A(eb5Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = eb5Var.a.id;
                    tonconnectclaimrequest.msg_id = eb5Var.b;
                    tonconnectclaimrequest.app_request_id = eb5Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    ib5Var.f.sendRequestTyped(tonconnectclaimrequest, new tc((byte) 0), new za5(ib5Var, bArr, eb5Var, o85Var, z, b95Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    o85Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                v4b v4bVar = (v4b) obj5;
                u11 u11Var = (u11) obj4;
                Runnable runnable = (Runnable) obj3;
                de deVar = (de) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    u11Var.c(false);
                    deVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    ilc h = ilc.h(v4bVar.a);
                    h.y = null;
                    h.u(false);
                    v4bVar.W1(this.b, u11Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ ab5(v4b v4bVar, boolean z, u11 u11Var, Runnable runnable, de deVar) {
        this.c = v4bVar;
        this.b = z;
        this.d = u11Var;
        this.e = runnable;
        this.f = deVar;
    }
}

// default package

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t85 implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ t85(b95 b95Var, x85 x85Var, d75 d75Var, boolean z, v65 v65Var) {
        this.c = b95Var;
        this.d = x85Var;
        this.e = d75Var;
        this.b = z;
        this.f = v65Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                b95 b95Var = (b95) obj5;
                x85 x85Var = (x85) obj4;
                d75 d75Var = (d75) obj3;
                v65 v65Var = (v65) obj2;
                byte[] bArr = (byte[]) obj;
                if (!b95Var.i(x85Var) && b95Var.A(x85Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = x85Var.a.id;
                    tonconnectclaimrequest.msg_id = x85Var.b;
                    tonconnectclaimrequest.app_request_id = x85Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    b95Var.f.sendRequestTyped(tonconnectclaimrequest, new qc((byte) 0), new s85(b95Var, bArr, x85Var, d75Var, z, v65Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    d75Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                d2b d2bVar = (d2b) obj5;
                k11 k11Var = (k11) obj4;
                Runnable runnable = (Runnable) obj3;
                qd qdVar = (qd) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    k11Var.c(false);
                    qdVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    nic h = nic.h(d2bVar.a);
                    h.y = null;
                    h.u(false);
                    d2bVar.U1(this.b, k11Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ t85(d2b d2bVar, boolean z, k11 k11Var, Runnable runnable, qd qdVar) {
        this.c = d2bVar;
        this.b = z;
        this.d = k11Var;
        this.e = runnable;
        this.f = qdVar;
    }
}

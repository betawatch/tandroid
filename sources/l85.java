// default package

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l85 implements qic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l85(t85 t85Var, p85 p85Var, v65 v65Var, boolean z, n65 n65Var) {
        this.c = t85Var;
        this.d = p85Var;
        this.e = v65Var;
        this.b = z;
        this.f = n65Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                t85 t85Var = (t85) obj5;
                p85 p85Var = (p85) obj4;
                v65 v65Var = (v65) obj3;
                n65 n65Var = (n65) obj2;
                byte[] bArr = (byte[]) obj;
                if (!t85Var.i(p85Var) && t85Var.A(p85Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = p85Var.a.id;
                    tonconnectclaimrequest.msg_id = p85Var.b;
                    tonconnectclaimrequest.app_request_id = p85Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    t85Var.f.sendRequestTyped(tonconnectclaimrequest, new qc((byte) 0), new k85(t85Var, bArr, p85Var, v65Var, z, n65Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    v65Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                q0b q0bVar = (q0b) obj5;
                k11 k11Var = (k11) obj4;
                Runnable runnable = (Runnable) obj3;
                qd qdVar = (qd) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    k11Var.c(false);
                    qdVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    ygc h = ygc.h(q0bVar.a);
                    h.y = null;
                    h.u(false);
                    q0bVar.U1(this.b, k11Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ l85(q0b q0bVar, boolean z, k11 k11Var, Runnable runnable, qd qdVar) {
        this.c = q0bVar;
        this.b = z;
        this.d = k11Var;
        this.e = runnable;
        this.f = qdVar;
    }
}

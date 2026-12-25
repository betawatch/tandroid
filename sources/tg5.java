// default package

import java.util.Arrays;
import org.telegram.tlgen.TLMethod_wallet_tonConnectClaimRequest;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tg5 implements cxc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tg5(bh5 bh5Var, xg5 xg5Var, fe5 fe5Var, boolean z, ue5 ue5Var) {
        this.c = bh5Var;
        this.d = xg5Var;
        this.e = fe5Var;
        this.b = z;
        this.f = ue5Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                bh5 bh5Var = (bh5) obj5;
                xg5 xg5Var = (xg5) obj4;
                fe5 fe5Var = (fe5) obj3;
                ue5 ue5Var = (ue5) obj2;
                byte[] bArr = (byte[]) obj;
                if (!bh5Var.i(xg5Var) && bh5Var.A(xg5Var)) {
                    TLMethod_wallet_tonConnectClaimRequest tLMethod_wallet_tonConnectClaimRequest = new TLMethod_wallet_tonConnectClaimRequest();
                    tLMethod_wallet_tonConnectClaimRequest.session_id = xg5Var.a.id;
                    tLMethod_wallet_tonConnectClaimRequest.msg_id = xg5Var.b;
                    tLMethod_wallet_tonConnectClaimRequest.app_request_id = xg5Var.d;
                    boolean z = this.b;
                    tLMethod_wallet_tonConnectClaimRequest.declined = z;
                    tLMethod_wallet_tonConnectClaimRequest.challenge_answer = bArr;
                    bh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectClaimRequest, new oc((byte) 0), new sg5(bh5Var, bArr, xg5Var, fe5Var, z, ue5Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    fe5Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                ndb ndbVar = (ndb) obj5;
                j31 j31Var = (j31) obj4;
                Runnable runnable = (Runnable) obj3;
                ef efVar = (ef) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    j31Var.c(false);
                    efVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    yuc h = yuc.h(ndbVar.a);
                    h.y = null;
                    h.u(false);
                    ndbVar.Z1(this.b, j31Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ tg5(ndb ndbVar, boolean z, j31 j31Var, Runnable runnable, ef efVar) {
        this.c = ndbVar;
        this.b = z;
        this.d = j31Var;
        this.e = runnable;
        this.f = efVar;
    }
}

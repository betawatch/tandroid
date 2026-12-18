// default package

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of5 implements yvc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ of5(wf5 wf5Var, sf5 sf5Var, cd5 cd5Var, boolean z, pd5 pd5Var) {
        this.c = wf5Var;
        this.d = sf5Var;
        this.e = cd5Var;
        this.b = z;
        this.f = pd5Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                wf5 wf5Var = (wf5) obj5;
                sf5 sf5Var = (sf5) obj4;
                cd5 cd5Var = (cd5) obj3;
                pd5 pd5Var = (pd5) obj2;
                byte[] bArr = (byte[]) obj;
                if (!wf5Var.i(sf5Var) && wf5Var.A(sf5Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = sf5Var.a.id;
                    tonconnectclaimrequest.msg_id = sf5Var.b;
                    tonconnectclaimrequest.app_request_id = sf5Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    wf5Var.f.sendRequestTyped(tonconnectclaimrequest, new tc((byte) 0), new nf5(wf5Var, bArr, sf5Var, cd5Var, z, pd5Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    cd5Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                pcb pcbVar = (pcb) obj5;
                k21 k21Var = (k21) obj4;
                Runnable runnable = (Runnable) obj3;
                ee eeVar = (ee) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    k21Var.c(false);
                    eeVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    ztc h = ztc.h(pcbVar.a);
                    h.y = null;
                    h.u(false);
                    pcbVar.X1(this.b, k21Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ of5(pcb pcbVar, boolean z, k21 k21Var, Runnable runnable, ee eeVar) {
        this.c = pcbVar;
        this.b = z;
        this.d = k21Var;
        this.e = runnable;
        this.f = eeVar;
    }
}

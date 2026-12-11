// default package

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class da5 implements xkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ da5(la5 la5Var, ha5 ha5Var, t75 t75Var, boolean z, g85 g85Var) {
        this.c = la5Var;
        this.d = ha5Var;
        this.e = t75Var;
        this.b = z;
        this.f = g85Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                la5 la5Var = (la5) obj5;
                ha5 ha5Var = (ha5) obj4;
                t75 t75Var = (t75) obj3;
                g85 g85Var = (g85) obj2;
                byte[] bArr = (byte[]) obj;
                if (!la5Var.i(ha5Var) && la5Var.A(ha5Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = ha5Var.a.id;
                    tonconnectclaimrequest.msg_id = ha5Var.b;
                    tonconnectclaimrequest.app_request_id = ha5Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    la5Var.f.sendRequestTyped(tonconnectclaimrequest, new sc((byte) 0), new ca5(la5Var, bArr, ha5Var, t75Var, z, g85Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    t75Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                d3b d3bVar = (d3b) obj5;
                u11 u11Var = (u11) obj4;
                Runnable runnable = (Runnable) obj3;
                ce ceVar = (ce) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    u11Var.c(false);
                    ceVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    djc h = djc.h(d3bVar.a);
                    h.y = null;
                    h.u(false);
                    d3bVar.W1(this.b, u11Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ da5(d3b d3bVar, boolean z, u11 u11Var, Runnable runnable, ce ceVar) {
        this.c = d3bVar;
        this.b = z;
        this.d = u11Var;
        this.e = runnable;
        this.f = ceVar;
    }
}

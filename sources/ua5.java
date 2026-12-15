// default package

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ua5 implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ua5(cb5 cb5Var, ya5 ya5Var, j85 j85Var, boolean z, w85 w85Var) {
        this.c = cb5Var;
        this.d = ya5Var;
        this.e = j85Var;
        this.b = z;
        this.f = w85Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                cb5 cb5Var = (cb5) obj5;
                ya5 ya5Var = (ya5) obj4;
                j85 j85Var = (j85) obj3;
                w85 w85Var = (w85) obj2;
                byte[] bArr = (byte[]) obj;
                if (!cb5Var.i(ya5Var) && cb5Var.A(ya5Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = ya5Var.a.id;
                    tonconnectclaimrequest.msg_id = ya5Var.b;
                    tonconnectclaimrequest.app_request_id = ya5Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    cb5Var.f.sendRequestTyped(tonconnectclaimrequest, new tc((byte) 0), new ta5(cb5Var, bArr, ya5Var, j85Var, z, w85Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    j85Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                p4b p4bVar = (p4b) obj5;
                u11 u11Var = (u11) obj4;
                Runnable runnable = (Runnable) obj3;
                de deVar = (de) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    u11Var.c(false);
                    deVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    wkc h = wkc.h(p4bVar.a);
                    h.y = null;
                    h.u(false);
                    p4bVar.W1(this.b, u11Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ ua5(p4b p4bVar, boolean z, u11 u11Var, Runnable runnable, de deVar) {
        this.c = p4bVar;
        this.b = z;
        this.d = u11Var;
        this.e = runnable;
        this.f = deVar;
    }
}

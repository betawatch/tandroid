// default package

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s65 implements ngc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ s65(a75 a75Var, w65 w65Var, c55 c55Var, boolean z, u45 u45Var) {
        this.c = a75Var;
        this.d = w65Var;
        this.e = c55Var;
        this.b = z;
        this.f = u45Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                a75 a75Var = (a75) obj5;
                w65 w65Var = (w65) obj4;
                c55 c55Var = (c55) obj3;
                u45 u45Var = (u45) obj2;
                byte[] bArr = (byte[]) obj;
                if (!a75Var.i(w65Var) && a75Var.A(w65Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = w65Var.a.id;
                    tonconnectclaimrequest.msg_id = w65Var.b;
                    tonconnectclaimrequest.app_request_id = w65Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    a75Var.f.sendRequestTyped(tonconnectclaimrequest, new ic((byte) 0), new r65(a75Var, bArr, w65Var, c55Var, z, u45Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    c55Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                sya syaVar = (sya) obj5;
                m01 m01Var = (m01) obj4;
                Runnable runnable = (Runnable) obj3;
                id idVar = (id) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    m01Var.c(false);
                    idVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    wec h = wec.h(syaVar.a);
                    h.y = null;
                    h.u(false);
                    syaVar.a2(this.b, m01Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ s65(sya syaVar, boolean z, m01 m01Var, Runnable runnable, id idVar) {
        this.c = syaVar;
        this.b = z;
        this.d = m01Var;
        this.e = runnable;
        this.f = idVar;
    }
}

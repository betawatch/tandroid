// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jj8 implements rj8 {
    public final /* synthetic */ p a;

    public jj8(p pVar) {
        this.a = pVar;
    }

    @Override // rj8
    public final void a(TL_account.Password password) {
        this.a.e0 = password;
    }

    @Override // rj8
    public final void b() {
        this.a.j0 = null;
    }

    @Override // rj8
    public final boolean d(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, s6c s6cVar) {
        p pVar = this.a;
        rj8 rj8Var = pVar.X;
        if (rj8Var != null) {
            rj8Var.d(str, str2, z, tL_inputPaymentCredentialsGooglePay, s6cVar);
        }
        if (pVar.W0) {
            pVar.removeSelfFromStack();
        }
        return pVar.X != null;
    }

    @Override // rj8
    public final void c(jfd jfdVar) {
    }
}

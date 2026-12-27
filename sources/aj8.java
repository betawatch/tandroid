// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class aj8 implements rj8 {
    public final /* synthetic */ p a;

    public aj8(p pVar) {
        this.a = pVar;
    }

    @Override // rj8
    public final void c(jfd jfdVar) {
        p pVar = this.a;
        pVar.M0 = jfdVar;
        pVar.P0(jfdVar.info);
    }

    @Override // rj8
    public final boolean d(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, s6c s6cVar) {
        return false;
    }

    @Override // rj8
    public final void b() {
    }

    @Override // rj8
    public final void a(TL_account.Password password) {
    }
}

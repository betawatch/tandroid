// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bi8 implements pi8 {
    public final /* synthetic */ p a;

    public bi8(p pVar) {
        this.a = pVar;
    }

    @Override // pi8
    public final void c(zdd zddVar) {
        p pVar = this.a;
        pVar.M0 = zddVar;
        pVar.P0(zddVar.info);
    }

    @Override // pi8
    public final boolean d(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, k5c k5cVar) {
        return false;
    }

    @Override // pi8
    public final void b() {
    }

    @Override // pi8
    public final void a(TL_account.Password password) {
    }
}

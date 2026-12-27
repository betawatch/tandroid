// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gi8 implements pi8 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public gi8(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // pi8
    public final boolean d(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, k5c k5cVar) {
        String str3;
        p pVar = this.b;
        pVar.C0 = k5cVar;
        pVar.A0 = str;
        pVar.Y0 = z;
        pVar.B0 = str2;
        pVar.N0 = tL_inputPaymentCredentialsGooglePay;
        jnd[] jndVarArr = pVar.c0;
        jnd jndVar = jndVarArr[0];
        if (jndVar != null) {
            jndVar.setVisibility(0);
            jnd jndVar2 = jndVarArr[0];
            String str4 = pVar.B0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.B0;
            } else {
                str3 = pVar.B0.substring(0, 1).toUpperCase() + pVar.B0.substring(1);
            }
            jndVar2.b(R.drawable.msg_payment_card, str3, oo6.M0(2131746979, null), true);
            jnd jndVar3 = jndVarArr[1];
            if (jndVar3 != null) {
                jndVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // pi8
    public final void b() {
    }

    @Override // pi8
    public final void a(TL_account.Password password) {
    }

    @Override // pi8
    public final void c(zdd zddVar) {
    }
}

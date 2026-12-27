// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ij8 implements rj8 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ p b;

    public ij8(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override // rj8
    public final boolean d(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, s6c s6cVar) {
        String str3;
        p pVar = this.b;
        pVar.C0 = s6cVar;
        pVar.A0 = str;
        pVar.Y0 = z;
        pVar.B0 = str2;
        pVar.N0 = tL_inputPaymentCredentialsGooglePay;
        sod[] sodVarArr = pVar.c0;
        sod sodVar = sodVarArr[0];
        if (sodVar != null) {
            sodVar.setVisibility(0);
            sod sodVar2 = sodVarArr[0];
            String str4 = pVar.B0;
            if (str4 == null || str4.length() <= 1) {
                str3 = pVar.B0;
            } else {
                str3 = pVar.B0.substring(0, 1).toUpperCase() + pVar.B0.substring(1);
            }
            sodVar2.b(R.drawable.msg_payment_card, str3, qo6.M0(2131746979, null), true);
            sod sodVar3 = sodVarArr[1];
            if (sodVar3 != null) {
                sodVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // rj8
    public final void b() {
    }

    @Override // rj8
    public final void a(TL_account.Password password) {
    }

    @Override // rj8
    public final void c(jfd jfdVar) {
    }
}

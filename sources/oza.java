// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oza implements rfc {
    public final /* synthetic */ e0b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ rfc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ wqb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ s67 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ oza(e0b e0bVar, long j, boolean[] zArr, rfc rfcVar, Context context, wqb wqbVar, boolean z, String str, s67 s67Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = e0bVar;
        this.b = j;
        this.c = zArr;
        this.d = rfcVar;
        this.e = context;
        this.f = wqbVar;
        this.g = z;
        this.h = str;
        this.i = s67Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // rfc
    public final void a(Object obj) {
        rfc rfcVar = (rfc) obj;
        e0b e0bVar = this.a;
        long j = e0bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        rfc rfcVar2 = this.d;
        s67 s67Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            e0bVar.Y(s67Var, inputInvoice, tL_payments_paymentFormStars, new nya(e0bVar, i, rfcVar, zArr, rfcVar2));
            return;
        }
        boolean j5 = ye7.t1(e0bVar.a).j5();
        Context context = this.e;
        wqb wqbVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            x1b x1bVar = new x1b(context, wqbVar, j2, this.g ? 9 : 0, this.h, new az1(e0bVar, zArr2, s67Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, rfcVar2, rfcVar), this.m);
            x1bVar.setOnDismissListener(new mv0(e0bVar, rfcVar, zArr2, zArr, rfcVar2, (byte) 3));
            x1bVar.show();
            return;
        }
        if (rfcVar != null) {
            rfcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && rfcVar2 != null) {
            rfcVar2.a("cancelled");
            zArr[0] = true;
        }
        e0b.d0(context, wqbVar);
    }
}

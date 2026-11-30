// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0b implements ngc {
    public final /* synthetic */ e1b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ ngc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ trb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ a77 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ n0b(e1b e1bVar, long j, boolean[] zArr, ngc ngcVar, Context context, trb trbVar, boolean z, String str, a77 a77Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = e1bVar;
        this.b = j;
        this.c = zArr;
        this.d = ngcVar;
        this.e = context;
        this.f = trbVar;
        this.g = z;
        this.h = str;
        this.i = a77Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // ngc
    public final void a(Object obj) {
        ngc ngcVar = (ngc) obj;
        e1b e1bVar = this.a;
        long j = e1bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        ngc ngcVar2 = this.d;
        a77 a77Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            e1bVar.Y(a77Var, inputInvoice, tL_payments_paymentFormStars, new nza(e1bVar, i, ngcVar, zArr, ngcVar2));
            return;
        }
        boolean i5 = ef7.s1(e1bVar.a).i5();
        Context context = this.e;
        trb trbVar = this.f;
        if (i5) {
            boolean[] zArr2 = {false};
            x2b x2bVar = new x2b(context, trbVar, j2, this.g ? 9 : 0, this.h, new cy1(e1bVar, zArr2, a77Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, ngcVar2, ngcVar), this.m);
            x2bVar.setOnDismissListener(new mu0(e1bVar, ngcVar, zArr2, zArr, ngcVar2, (byte) 3));
            x2bVar.show();
            return;
        }
        if (ngcVar != null) {
            ngcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && ngcVar2 != null) {
            ngcVar2.a("cancelled");
            zArr[0] = true;
        }
        e1b.d0(context, trbVar);
    }
}

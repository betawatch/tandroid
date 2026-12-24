// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l8b implements cqc {
    public final /* synthetic */ a9b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ cqc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ k0c f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ fc7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ l8b(a9b a9bVar, long j, boolean[] zArr, cqc cqcVar, Context context, k0c k0cVar, boolean z, String str, fc7 fc7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = a9bVar;
        this.b = j;
        this.c = zArr;
        this.d = cqcVar;
        this.e = context;
        this.f = k0cVar;
        this.g = z;
        this.h = str;
        this.i = fc7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // cqc
    public final void a(Object obj) {
        cqc cqcVar = (cqc) obj;
        a9b a9bVar = this.a;
        long j = a9bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        cqc cqcVar2 = this.d;
        fc7 fc7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            a9bVar.Y(fc7Var, inputInvoice, tL_payments_paymentFormStars, new k7b(a9bVar, i, cqcVar, zArr, cqcVar2));
            return;
        }
        boolean l5 = pk7.u1(a9bVar.a).l5();
        Context context = this.e;
        k0c k0cVar = this.f;
        if (l5) {
            boolean[] zArr2 = {false};
            uab uabVar = new uab(context, k0cVar, j2, this.g ? 9 : 0, this.h, new zy1(a9bVar, zArr2, fc7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, cqcVar2, cqcVar), this.m);
            uabVar.setOnDismissListener(new rv0(a9bVar, cqcVar, zArr2, zArr, cqcVar2, (byte) 3));
            uabVar.show();
            return;
        }
        if (cqcVar != null) {
            cqcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && cqcVar2 != null) {
            cqcVar2.a("cancelled");
            zArr[0] = true;
        }
        a9b.d0(context, k0cVar);
    }
}

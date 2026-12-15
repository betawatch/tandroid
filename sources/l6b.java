// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l6b implements qmc {
    public final /* synthetic */ a7b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ qmc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ rxb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ xa7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ l6b(a7b a7bVar, long j, boolean[] zArr, qmc qmcVar, Context context, rxb rxbVar, boolean z, String str, xa7 xa7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = a7bVar;
        this.b = j;
        this.c = zArr;
        this.d = qmcVar;
        this.e = context;
        this.f = rxbVar;
        this.g = z;
        this.h = str;
        this.i = xa7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // qmc
    public final void a(Object obj) {
        qmc qmcVar = (qmc) obj;
        a7b a7bVar = this.a;
        long j = a7bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        qmc qmcVar2 = this.d;
        xa7 xa7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            a7bVar.Y(xa7Var, inputInvoice, tL_payments_paymentFormStars, new k5b(a7bVar, i, qmcVar, zArr, qmcVar2));
            return;
        }
        boolean j5 = ij7.s1(a7bVar.a).j5();
        Context context = this.e;
        rxb rxbVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            v8b v8bVar = new v8b(context, rxbVar, j2, this.g ? 9 : 0, this.h, new gz1(a7bVar, zArr2, xa7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, qmcVar2, qmcVar), this.m);
            v8bVar.setOnDismissListener(new vv0(a7bVar, qmcVar, zArr2, zArr, qmcVar2, (byte) 3));
            v8bVar.show();
            return;
        }
        if (qmcVar != null) {
            qmcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && qmcVar2 != null) {
            qmcVar2.a("cancelled");
            zArr[0] = true;
        }
        a7b.d0(context, rxbVar);
    }
}

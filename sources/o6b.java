// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o6b implements xmc {
    public final /* synthetic */ d7b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ xmc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ yxb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ ab7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ o6b(d7b d7bVar, long j, boolean[] zArr, xmc xmcVar, Context context, yxb yxbVar, boolean z, String str, ab7 ab7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = d7bVar;
        this.b = j;
        this.c = zArr;
        this.d = xmcVar;
        this.e = context;
        this.f = yxbVar;
        this.g = z;
        this.h = str;
        this.i = ab7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // xmc
    public final void a(Object obj) {
        xmc xmcVar = (xmc) obj;
        d7b d7bVar = this.a;
        long j = d7bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        xmc xmcVar2 = this.d;
        ab7 ab7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            d7bVar.Y(ab7Var, inputInvoice, tL_payments_paymentFormStars, new n5b(d7bVar, i, xmcVar, zArr, xmcVar2));
            return;
        }
        boolean j5 = lj7.s1(d7bVar.a).j5();
        Context context = this.e;
        yxb yxbVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            y8b y8bVar = new y8b(context, yxbVar, j2, this.g ? 9 : 0, this.h, new gz1(d7bVar, zArr2, ab7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, xmcVar2, xmcVar), this.m);
            y8bVar.setOnDismissListener(new vv0(d7bVar, xmcVar, zArr2, zArr, xmcVar2, (byte) 3));
            y8bVar.show();
            return;
        }
        if (xmcVar != null) {
            xmcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && xmcVar2 != null) {
            xmcVar2.a("cancelled");
            zArr[0] = true;
        }
        d7b.d0(context, yxbVar);
    }
}

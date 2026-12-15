// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p6b implements zmc {
    public final /* synthetic */ e7b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ zmc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ ayb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ bb7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ p6b(e7b e7bVar, long j, boolean[] zArr, zmc zmcVar, Context context, ayb aybVar, boolean z, String str, bb7 bb7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = e7bVar;
        this.b = j;
        this.c = zArr;
        this.d = zmcVar;
        this.e = context;
        this.f = aybVar;
        this.g = z;
        this.h = str;
        this.i = bb7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // zmc
    public final void a(Object obj) {
        zmc zmcVar = (zmc) obj;
        e7b e7bVar = this.a;
        long j = e7bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        zmc zmcVar2 = this.d;
        bb7 bb7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            e7bVar.Y(bb7Var, inputInvoice, tL_payments_paymentFormStars, new o5b(e7bVar, i, zmcVar, zArr, zmcVar2));
            return;
        }
        boolean j5 = mj7.s1(e7bVar.a).j5();
        Context context = this.e;
        ayb aybVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            z8b z8bVar = new z8b(context, aybVar, j2, this.g ? 9 : 0, this.h, new gz1(e7bVar, zArr2, bb7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, zmcVar2, zmcVar), this.m);
            z8bVar.setOnDismissListener(new vv0(e7bVar, zmcVar, zArr2, zArr, zmcVar2, (byte) 3));
            z8bVar.show();
            return;
        }
        if (zmcVar != null) {
            zmcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && zmcVar2 != null) {
            zmcVar2.a("cancelled");
            zArr[0] = true;
        }
        e7b.d0(context, aybVar);
    }
}

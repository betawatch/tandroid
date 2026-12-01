// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r1b implements shc {
    public final /* synthetic */ i2b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ shc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ ysb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ a87 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ r1b(i2b i2bVar, long j, boolean[] zArr, shc shcVar, Context context, ysb ysbVar, boolean z, String str, a87 a87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = i2bVar;
        this.b = j;
        this.c = zArr;
        this.d = shcVar;
        this.e = context;
        this.f = ysbVar;
        this.g = z;
        this.h = str;
        this.i = a87Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // shc
    public final void a(Object obj) {
        shc shcVar = (shc) obj;
        i2b i2bVar = this.a;
        long j = i2bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        shc shcVar2 = this.d;
        a87 a87Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            i2bVar.Y(a87Var, inputInvoice, tL_payments_paymentFormStars, new r0b(i2bVar, i, shcVar, zArr, shcVar2));
            return;
        }
        boolean i5 = fg7.s1(i2bVar.a).i5();
        Context context = this.e;
        ysb ysbVar = this.f;
        if (i5) {
            boolean[] zArr2 = {false};
            b4b b4bVar = new b4b(context, ysbVar, j2, this.g ? 9 : 0, this.h, new oy1(i2bVar, zArr2, a87Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, shcVar2, shcVar), this.m);
            b4bVar.setOnDismissListener(new yu0(i2bVar, shcVar, zArr2, zArr, shcVar2, (byte) 3));
            b4bVar.show();
            return;
        }
        if (shcVar != null) {
            shcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && shcVar2 != null) {
            shcVar2.a("cancelled");
            zArr[0] = true;
        }
        i2b.d0(context, ysbVar);
    }
}

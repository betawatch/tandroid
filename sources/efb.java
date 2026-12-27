// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class efb implements ege {
    public final /* synthetic */ tfb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ ege d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ bqd f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ hh7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ efb(tfb tfbVar, long j, boolean[] zArr, ege egeVar, Context context, bqd bqdVar, boolean z, String str, hh7 hh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = tfbVar;
        this.b = j;
        this.c = zArr;
        this.d = egeVar;
        this.e = context;
        this.f = bqdVar;
        this.g = z;
        this.h = str;
        this.i = hh7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // ege
    public final void a(Object obj) {
        ege egeVar = (ege) obj;
        tfb tfbVar = this.a;
        long j = tfbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        ege egeVar2 = this.d;
        hh7 hh7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            tfbVar.Y(hh7Var, inputInvoice, tL_payments_paymentFormStars, new ceb(tfbVar, i, egeVar, zArr, egeVar2));
            return;
        }
        boolean p5 = wp7.w1(tfbVar.a).p5();
        Context context = this.e;
        bqd bqdVar = this.f;
        if (p5) {
            boolean[] zArr2 = {false};
            mhb mhbVar = new mhb(context, bqdVar, j2, this.g ? 9 : 0, this.h, new y02(tfbVar, zArr2, hh7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, egeVar2, egeVar), this.m);
            mhbVar.setOnDismissListener(new dx0(tfbVar, egeVar, zArr2, zArr, egeVar2, (byte) 3));
            mhbVar.show();
            return;
        }
        if (egeVar != null) {
            egeVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && egeVar2 != null) {
            egeVar2.a("cancelled");
            zArr[0] = true;
        }
        tfb.d0(context, bqdVar);
    }
}

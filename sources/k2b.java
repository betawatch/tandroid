// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k2b implements pic {
    public final /* synthetic */ b3b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ pic d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ rtb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ s87 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ k2b(b3b b3bVar, long j, boolean[] zArr, pic picVar, Context context, rtb rtbVar, boolean z, String str, s87 s87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = b3bVar;
        this.b = j;
        this.c = zArr;
        this.d = picVar;
        this.e = context;
        this.f = rtbVar;
        this.g = z;
        this.h = str;
        this.i = s87Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // pic
    public final void a(Object obj) {
        pic picVar = (pic) obj;
        b3b b3bVar = this.a;
        long j = b3bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        pic picVar2 = this.d;
        s87 s87Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            b3bVar.Y(s87Var, inputInvoice, tL_payments_paymentFormStars, new k1b(b3bVar, i, picVar, zArr, picVar2));
            return;
        }
        boolean h5 = yg7.s1(b3bVar.a).h5();
        Context context = this.e;
        rtb rtbVar = this.f;
        if (h5) {
            boolean[] zArr2 = {false};
            u4b u4bVar = new u4b(context, rtbVar, j2, this.g ? 9 : 0, this.h, new bz1(b3bVar, zArr2, s87Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, picVar2, picVar), this.m);
            u4bVar.setOnDismissListener(new kv0(b3bVar, picVar, zArr2, zArr, picVar2, (byte) 3));
            u4bVar.show();
            return;
        }
        if (picVar != null) {
            picVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && picVar2 != null) {
            picVar2.a("cancelled");
            zArr[0] = true;
        }
        b3b.d0(context, rtbVar);
    }
}

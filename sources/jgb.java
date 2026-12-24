// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jgb implements kyc {
    public final /* synthetic */ ygb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ kyc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ h8c f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ fi7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ jgb(ygb ygbVar, long j, boolean[] zArr, kyc kycVar, Context context, h8c h8cVar, boolean z, String str, fi7 fi7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = ygbVar;
        this.b = j;
        this.c = zArr;
        this.d = kycVar;
        this.e = context;
        this.f = h8cVar;
        this.g = z;
        this.h = str;
        this.i = fi7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // kyc
    public final void a(Object obj) {
        kyc kycVar = (kyc) obj;
        ygb ygbVar = this.a;
        long j = ygbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        kyc kycVar2 = this.d;
        fi7 fi7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            ygbVar.Y(fi7Var, inputInvoice, tL_payments_paymentFormStars, new hfb(ygbVar, i, kycVar, zArr, kycVar2));
            return;
        }
        boolean n5 = pq7.v1(ygbVar.a).n5();
        Context context = this.e;
        h8c h8cVar = this.f;
        if (n5) {
            boolean[] zArr2 = {false};
            sib sibVar = new sib(context, h8cVar, j2, this.g ? 9 : 0, this.h, new g12(ygbVar, zArr2, fi7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, kycVar2, kycVar), this.m);
            sibVar.setOnDismissListener(new ix0(ygbVar, kycVar, zArr2, zArr, kycVar2, (byte) 3));
            sibVar.show();
            return;
        }
        if (kycVar != null) {
            kycVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && kycVar2 != null) {
            kycVar2.a("cancelled");
            zArr[0] = true;
        }
        ygb.d0(context, h8cVar);
    }
}

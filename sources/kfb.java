// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class kfb implements cxc {
    public final /* synthetic */ zfb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ cxc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ z6c f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ qh7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ kfb(zfb zfbVar, long j, boolean[] zArr, cxc cxcVar, Context context, z6c z6cVar, boolean z, String str, qh7 qh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = zfbVar;
        this.b = j;
        this.c = zArr;
        this.d = cxcVar;
        this.e = context;
        this.f = z6cVar;
        this.g = z;
        this.h = str;
        this.i = qh7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // cxc
    public final void a(Object obj) {
        cxc cxcVar = (cxc) obj;
        zfb zfbVar = this.a;
        long j = zfbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        cxc cxcVar2 = this.d;
        qh7 qh7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            zfbVar.Y(qh7Var, inputInvoice, tL_payments_paymentFormStars, new ieb(zfbVar, i, cxcVar, zArr, cxcVar2));
            return;
        }
        boolean o5 = cq7.w1(zfbVar.a).o5();
        Context context = this.e;
        z6c z6cVar = this.f;
        if (o5) {
            boolean[] zArr2 = {false};
            thb thbVar = new thb(context, z6cVar, j2, this.g ? 9 : 0, this.h, new e12(zfbVar, zArr2, qh7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, cxcVar2, cxcVar), this.m);
            thbVar.setOnDismissListener(new hx0(zfbVar, cxcVar, zArr2, zArr, cxcVar2, (byte) 3));
            thbVar.show();
            return;
        }
        if (cxcVar != null) {
            cxcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && cxcVar2 != null) {
            cxcVar2.a("cancelled");
            zArr[0] = true;
        }
        zfb.d0(context, z6cVar);
    }
}

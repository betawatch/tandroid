// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dgb implements qhe {
    public final /* synthetic */ sgb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ qhe d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ krd f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ vh7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ dgb(sgb sgbVar, long j, boolean[] zArr, qhe qheVar, Context context, krd krdVar, boolean z, String str, vh7 vh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = sgbVar;
        this.b = j;
        this.c = zArr;
        this.d = qheVar;
        this.e = context;
        this.f = krdVar;
        this.g = z;
        this.h = str;
        this.i = vh7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // qhe
    public final void a(Object obj) {
        qhe qheVar = (qhe) obj;
        sgb sgbVar = this.a;
        long j = sgbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        qhe qheVar2 = this.d;
        vh7 vh7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            sgbVar.Y(vh7Var, inputInvoice, tL_payments_paymentFormStars, new bfb(sgbVar, i, qheVar, zArr, qheVar2));
            return;
        }
        boolean p5 = kq7.w1(sgbVar.a).p5();
        Context context = this.e;
        krd krdVar = this.f;
        if (p5) {
            boolean[] zArr2 = {false};
            lib libVar = new lib(context, krdVar, j2, this.g ? 9 : 0, this.h, new z02(sgbVar, zArr2, vh7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, qheVar2, qheVar), this.m);
            libVar.setOnDismissListener(new dx0(sgbVar, qheVar, zArr2, zArr, qheVar2, (byte) 3));
            libVar.show();
            return;
        }
        if (qheVar != null) {
            qheVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && qheVar2 != null) {
            qheVar2.a("cancelled");
            zArr[0] = true;
        }
        sgb.d0(context, krdVar);
    }
}

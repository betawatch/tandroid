// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l2b implements qic {
    public final /* synthetic */ c3b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ qic d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ stb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ t87 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ l2b(c3b c3bVar, long j, boolean[] zArr, qic qicVar, Context context, stb stbVar, boolean z, String str, t87 t87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = c3bVar;
        this.b = j;
        this.c = zArr;
        this.d = qicVar;
        this.e = context;
        this.f = stbVar;
        this.g = z;
        this.h = str;
        this.i = t87Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // qic
    public final void a(Object obj) {
        qic qicVar = (qic) obj;
        c3b c3bVar = this.a;
        long j = c3bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        qic qicVar2 = this.d;
        t87 t87Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            c3bVar.Y(t87Var, inputInvoice, tL_payments_paymentFormStars, new l1b(c3bVar, i, qicVar, zArr, qicVar2));
            return;
        }
        boolean h5 = zg7.s1(c3bVar.a).h5();
        Context context = this.e;
        stb stbVar = this.f;
        if (h5) {
            boolean[] zArr2 = {false};
            v4b v4bVar = new v4b(context, stbVar, j2, this.g ? 9 : 0, this.h, new bz1(c3bVar, zArr2, t87Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, qicVar2, qicVar), this.m);
            v4bVar.setOnDismissListener(new kv0(c3bVar, qicVar, zArr2, zArr, qicVar2, (byte) 3));
            v4bVar.show();
            return;
        }
        if (qicVar != null) {
            qicVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && qicVar2 != null) {
            qicVar2.a("cancelled");
            zArr[0] = true;
        }
        c3b.d0(context, stbVar);
    }
}

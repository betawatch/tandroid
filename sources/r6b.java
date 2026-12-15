// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r6b implements cnc {
    public final /* synthetic */ g7b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ cnc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ cyb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ db7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ r6b(g7b g7bVar, long j, boolean[] zArr, cnc cncVar, Context context, cyb cybVar, boolean z, String str, db7 db7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = g7bVar;
        this.b = j;
        this.c = zArr;
        this.d = cncVar;
        this.e = context;
        this.f = cybVar;
        this.g = z;
        this.h = str;
        this.i = db7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // cnc
    public final void a(Object obj) {
        cnc cncVar = (cnc) obj;
        g7b g7bVar = this.a;
        long j = g7bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        cnc cncVar2 = this.d;
        db7 db7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            g7bVar.Y(db7Var, inputInvoice, tL_payments_paymentFormStars, new q5b(g7bVar, i, cncVar, zArr, cncVar2));
            return;
        }
        boolean j5 = oj7.s1(g7bVar.a).j5();
        Context context = this.e;
        cyb cybVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            b9b b9bVar = new b9b(context, cybVar, j2, this.g ? 9 : 0, this.h, new gz1(g7bVar, zArr2, db7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, cncVar2, cncVar), this.m);
            b9bVar.setOnDismissListener(new vv0(g7bVar, cncVar, zArr2, zArr, cncVar2, (byte) 3));
            b9bVar.show();
            return;
        }
        if (cncVar != null) {
            cncVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && cncVar2 != null) {
            cncVar2.a("cancelled");
            zArr[0] = true;
        }
        g7b.d0(context, cybVar);
    }
}

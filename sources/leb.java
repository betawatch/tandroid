// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class leb implements yvc {
    public final /* synthetic */ afb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ yvc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ f6c f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ ug7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ leb(afb afbVar, long j, boolean[] zArr, yvc yvcVar, Context context, f6c f6cVar, boolean z, String str, ug7 ug7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = afbVar;
        this.b = j;
        this.c = zArr;
        this.d = yvcVar;
        this.e = context;
        this.f = f6cVar;
        this.g = z;
        this.h = str;
        this.i = ug7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // yvc
    public final void a(Object obj) {
        yvc yvcVar = (yvc) obj;
        afb afbVar = this.a;
        long j = afbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        yvc yvcVar2 = this.d;
        ug7 ug7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            afbVar.Y(ug7Var, inputInvoice, tL_payments_paymentFormStars, new kdb(afbVar, i, yvcVar, zArr, yvcVar2));
            return;
        }
        boolean j5 = ep7.s1(afbVar.a).j5();
        Context context = this.e;
        f6c f6cVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            ugb ugbVar = new ugb(context, f6cVar, j2, this.g ? 9 : 0, this.h, new i02(afbVar, zArr2, ug7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, yvcVar2, yvcVar), this.m);
            ugbVar.setOnDismissListener(new jw0(afbVar, yvcVar, zArr2, zArr, yvcVar2, (byte) 3));
            ugbVar.show();
            return;
        }
        if (yvcVar != null) {
            yvcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && yvcVar2 != null) {
            yvcVar2.a("cancelled");
            zArr[0] = true;
        }
        afb.d0(context, f6cVar);
    }
}

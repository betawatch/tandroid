// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gza implements gfc {
    public final /* synthetic */ wza a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ gfc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ kqb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ y57 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ gza(wza wzaVar, long j, boolean[] zArr, gfc gfcVar, Context context, kqb kqbVar, boolean z, String str, y57 y57Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = wzaVar;
        this.b = j;
        this.c = zArr;
        this.d = gfcVar;
        this.e = context;
        this.f = kqbVar;
        this.g = z;
        this.h = str;
        this.i = y57Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // gfc
    public final void a(Object obj) {
        gfc gfcVar = (gfc) obj;
        wza wzaVar = this.a;
        long j = wzaVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        gfc gfcVar2 = this.d;
        y57 y57Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            wzaVar.Y(y57Var, inputInvoice, tL_payments_paymentFormStars, new gya(wzaVar, i, gfcVar, zArr, gfcVar2));
            return;
        }
        boolean i5 = ce7.s1(wzaVar.a).i5();
        Context context = this.e;
        kqb kqbVar = this.f;
        if (i5) {
            boolean[] zArr2 = {false};
            r1b r1bVar = new r1b(context, kqbVar, j2, this.g ? 9 : 0, this.h, new cy1(wzaVar, zArr2, y57Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, gfcVar2, gfcVar), this.m);
            r1bVar.setOnDismissListener(new mu0(wzaVar, gfcVar, zArr2, zArr, gfcVar2, (byte) 3));
            r1bVar.show();
            return;
        }
        if (gfcVar != null) {
            gfcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && gfcVar2 != null) {
            gfcVar2.a("cancelled");
            zArr[0] = true;
        }
        wza.d0(context, kqbVar);
    }
}

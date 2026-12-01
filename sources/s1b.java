// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s1b implements vhc {
    public final /* synthetic */ j2b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ vhc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ atb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ z77 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ s1b(j2b j2bVar, long j, boolean[] zArr, vhc vhcVar, Context context, atb atbVar, boolean z, String str, z77 z77Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = j2bVar;
        this.b = j;
        this.c = zArr;
        this.d = vhcVar;
        this.e = context;
        this.f = atbVar;
        this.g = z;
        this.h = str;
        this.i = z77Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // vhc
    public final void a(Object obj) {
        vhc vhcVar = (vhc) obj;
        j2b j2bVar = this.a;
        long j = j2bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        vhc vhcVar2 = this.d;
        z77 z77Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            j2bVar.Y(z77Var, inputInvoice, tL_payments_paymentFormStars, new s0b(j2bVar, i, vhcVar, zArr, vhcVar2));
            return;
        }
        boolean i5 = fg7.s1(j2bVar.a).i5();
        Context context = this.e;
        atb atbVar = this.f;
        if (i5) {
            boolean[] zArr2 = {false};
            c4b c4bVar = new c4b(context, atbVar, j2, this.g ? 9 : 0, this.h, new oy1(j2bVar, zArr2, z77Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, vhcVar2, vhcVar), this.m);
            c4bVar.setOnDismissListener(new yu0(j2bVar, vhcVar, zArr2, zArr, vhcVar2, (byte) 3));
            c4bVar.show();
            return;
        }
        if (vhcVar != null) {
            vhcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && vhcVar2 != null) {
            vhcVar2.a("cancelled");
            zArr[0] = true;
        }
        j2b.d0(context, atbVar);
    }
}

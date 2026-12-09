// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d5b implements glc {
    public final /* synthetic */ s5b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ glc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ iwb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ pa7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ d5b(s5b s5bVar, long j, boolean[] zArr, glc glcVar, Context context, iwb iwbVar, boolean z, String str, pa7 pa7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = s5bVar;
        this.b = j;
        this.c = zArr;
        this.d = glcVar;
        this.e = context;
        this.f = iwbVar;
        this.g = z;
        this.h = str;
        this.i = pa7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // glc
    public final void a(Object obj) {
        glc glcVar = (glc) obj;
        s5b s5bVar = this.a;
        long j = s5bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        glc glcVar2 = this.d;
        pa7 pa7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            s5bVar.Y(pa7Var, inputInvoice, tL_payments_paymentFormStars, new c4b(s5bVar, i, glcVar, zArr, glcVar2));
            return;
        }
        boolean j5 = xi7.s1(s5bVar.a).j5();
        Context context = this.e;
        iwb iwbVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            m7b m7bVar = new m7b(context, iwbVar, j2, this.g ? 9 : 0, this.h, new lz1(s5bVar, zArr2, pa7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, glcVar2, glcVar), this.m);
            m7bVar.setOnDismissListener(new vv0(s5bVar, glcVar, zArr2, zArr, glcVar2, (byte) 3));
            m7bVar.show();
            return;
        }
        if (glcVar != null) {
            glcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && glcVar2 != null) {
            glcVar2.a("cancelled");
            zArr[0] = true;
        }
        s5b.d0(context, iwbVar);
    }
}

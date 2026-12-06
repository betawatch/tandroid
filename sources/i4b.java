// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i4b implements mkc {
    public final /* synthetic */ x4b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ mkc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ nvb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ k97 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ i4b(x4b x4bVar, long j, boolean[] zArr, mkc mkcVar, Context context, nvb nvbVar, boolean z, String str, k97 k97Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = x4bVar;
        this.b = j;
        this.c = zArr;
        this.d = mkcVar;
        this.e = context;
        this.f = nvbVar;
        this.g = z;
        this.h = str;
        this.i = k97Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // mkc
    public final void a(Object obj) {
        mkc mkcVar = (mkc) obj;
        x4b x4bVar = this.a;
        long j = x4bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        mkc mkcVar2 = this.d;
        k97 k97Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            x4bVar.Y(k97Var, inputInvoice, tL_payments_paymentFormStars, new h3b(x4bVar, i, mkcVar, zArr, mkcVar2));
            return;
        }
        boolean j5 = qh7.s1(x4bVar.a).j5();
        Context context = this.e;
        nvb nvbVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            q6b q6bVar = new q6b(context, nvbVar, j2, this.g ? 9 : 0, this.h, new gz1(x4bVar, zArr2, k97Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, mkcVar2, mkcVar), this.m);
            q6bVar.setOnDismissListener(new qv0(x4bVar, mkcVar, zArr2, zArr, mkcVar2, (byte) 3));
            q6bVar.show();
            return;
        }
        if (mkcVar != null) {
            mkcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && mkcVar2 != null) {
            mkcVar2.a("cancelled");
            zArr[0] = true;
        }
        x4b.d0(context, nvbVar);
    }
}

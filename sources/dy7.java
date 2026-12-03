// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy7 implements iic {
    public final /* synthetic */ mxa a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ rtb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ b41 k;
    public final /* synthetic */ nxa l;
    public final /* synthetic */ oxa m;

    public /* synthetic */ dy7(mxa mxaVar, long j, long j2, Context context, int i, rtb rtbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, b41 b41Var, nxa nxaVar, oxa oxaVar) {
        this.a = mxaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = rtbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = b41Var;
        this.l = nxaVar;
        this.m = oxaVar;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        mxa mxaVar = this.a;
        mxaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        rtb rtbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            jx7.T0(context, i, rtbVar, j, 2131749567);
            return;
        }
        long longValue2 = l.longValue();
        r46 r46Var = new r46(context, i, this.g, this.h, this.i, this.j, rtbVar, mxaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        String M0 = of6.M0(2131749269, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(of6.a0(null, null, 2131749270, of6.a0(null, null, 2131749572, c.s(longValue2, false))));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(of6.M0(2131746459, null), new ru0(longValue2, mxaVar, i, j, r46Var));
        alertDialog$Builder.o();
    }
}

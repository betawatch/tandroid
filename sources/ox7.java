// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox7 implements ohc {
    public final /* synthetic */ uwa a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ atb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ p31 k;
    public final /* synthetic */ vwa l;
    public final /* synthetic */ wwa m;

    public /* synthetic */ ox7(uwa uwaVar, long j, long j2, Context context, int i, atb atbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, p31 p31Var, vwa vwaVar, wwa wwaVar) {
        this.a = uwaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = atbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = p31Var;
        this.l = vwaVar;
        this.m = wwaVar;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        uwa uwaVar = this.a;
        uwaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        atb atbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            uw7.T0(context, i, atbVar, j, 2131749567);
            return;
        }
        long longValue2 = l.longValue();
        x36 x36Var = new x36(context, i, this.g, this.h, this.i, this.j, atbVar, uwaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        String M0 = ue6.M0(2131749269, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ue6.a0(null, null, 2131749270, ue6.a0(null, null, 2131749572, c.s(longValue2, false))));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131746462, null), new fu0(longValue2, uwaVar, i, j, x36Var));
        alertDialog$Builder.o();
    }
}

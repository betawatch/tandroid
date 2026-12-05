// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz7 implements yjc {
    public final /* synthetic */ bza a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ hvb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ c41 k;
    public final /* synthetic */ cza l;
    public final /* synthetic */ dza m;

    public /* synthetic */ nz7(bza bzaVar, long j, long j2, Context context, int i, hvb hvbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, c41 c41Var, cza czaVar, dza dzaVar) {
        this.a = bzaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = hvbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = c41Var;
        this.l = czaVar;
        this.m = dzaVar;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        bza bzaVar = this.a;
        bzaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        hvb hvbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            ty7.T0(context, i, hvbVar, j, 2131749567);
            return;
        }
        long longValue2 = l.longValue();
        c56 c56Var = new c56(context, i, this.g, this.h, this.i, this.j, hvbVar, bzaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        String M0 = ag6.M0(2131749269, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(ag6.a0(null, null, 2131749270, ag6.a0(null, null, 2131749572, c.s(longValue2, false))));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        alertDialog$Builder.j(ag6.M0(2131746419, null), new su0(longValue2, bzaVar, i, j, c56Var));
        alertDialog$Builder.o();
    }
}

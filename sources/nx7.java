// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx7 implements lhc {
    public final /* synthetic */ twa a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ysb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ p31 k;
    public final /* synthetic */ uwa l;
    public final /* synthetic */ vwa m;

    public /* synthetic */ nx7(twa twaVar, long j, long j2, Context context, int i, ysb ysbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, p31 p31Var, uwa uwaVar, vwa vwaVar) {
        this.a = twaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = ysbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = p31Var;
        this.l = uwaVar;
        this.m = vwaVar;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        twa twaVar = this.a;
        twaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        ysb ysbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            tw7.T0(context, i, ysbVar, j, 2131749567);
            return;
        }
        long longValue2 = l.longValue();
        y36 y36Var = new y36(context, i, this.g, this.h, this.i, this.j, ysbVar, twaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
        String M0 = ve6.M0(2131749269, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ve6.a0(null, null, 2131749270, ve6.a0(null, null, 2131749572, c.s(longValue2, false))));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.j(ve6.M0(2131746464, null), new fu0(longValue2, twaVar, i, j, y36Var));
        alertDialog$Builder.o();
    }
}

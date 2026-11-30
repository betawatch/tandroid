// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw7 implements ggc {
    public final /* synthetic */ pva a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ trb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ e31 k;
    public final /* synthetic */ qva l;
    public final /* synthetic */ rva m;

    public /* synthetic */ jw7(pva pvaVar, long j, long j2, Context context, int i, trb trbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, e31 e31Var, qva qvaVar, rva rvaVar) {
        this.a = pvaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = trbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = e31Var;
        this.l = qvaVar;
        this.m = rvaVar;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        pva pvaVar = this.a;
        pvaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        trb trbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            pv7.Z0(context, i, trbVar, j, 2131749567);
            return;
        }
        long longValue2 = l.longValue();
        a36 a36Var = new a36(context, i, this.g, this.h, this.i, this.j, trbVar, pvaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131749269, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = hl.T2(xd6.a0(null, null, 2131749270, xd6.a0(null, null, 2131749572, c.s(longValue2, false))));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131746464, null), new tt0(longValue2, pvaVar, i, j, a36Var));
        alertDialog$Builder.o();
    }
}

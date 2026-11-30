// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv7 implements zec {
    public final /* synthetic */ hua a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ kqb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ e31 k;
    public final /* synthetic */ iua l;
    public final /* synthetic */ jua m;

    public /* synthetic */ cv7(hua huaVar, long j, long j2, Context context, int i, kqb kqbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, e31 e31Var, iua iuaVar, jua juaVar) {
        this.a = huaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = kqbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = e31Var;
        this.l = iuaVar;
        this.m = juaVar;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        hua huaVar = this.a;
        huaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        kqb kqbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            hu7.Z0(context, i, kqbVar, j, 2131749567);
            return;
        }
        long longValue2 = l.longValue();
        x16 x16Var = new x16(context, i, this.g, this.h, this.i, this.j, kqbVar, huaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String M0 = sc6.M0(2131749269, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(sc6.a0(null, null, 2131749270, sc6.a0(null, null, 2131749572, c.s(longValue2, false))));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131746464, null), new tt0(longValue2, huaVar, i, j, x16Var));
        alertDialog$Builder.o();
    }
}

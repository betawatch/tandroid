// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv7 implements kfc {
    public final /* synthetic */ qua a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ wqb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ d41 k;
    public final /* synthetic */ rua l;
    public final /* synthetic */ sua m;

    public /* synthetic */ lv7(qua quaVar, long j, long j2, Context context, int i, wqb wqbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, d41 d41Var, rua ruaVar, sua suaVar) {
        this.a = quaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = wqbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = d41Var;
        this.l = ruaVar;
        this.m = suaVar;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        qua quaVar = this.a;
        quaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        wqb wqbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            ru7.Z0(context, i, wqbVar, j, 2131749543);
            return;
        }
        long longValue2 = l.longValue();
        s26 s26Var = new s26(context, i, this.g, this.h, this.i, this.j, wqbVar, quaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131749245, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.a0(null, null, 2131749246, nd6.a0(null, null, 2131749548, c.s(longValue2, false))));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131746440, null), new tu0(longValue2, quaVar, i, j, s26Var));
        alertDialog$Builder.o();
    }
}

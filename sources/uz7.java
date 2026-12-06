// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz7 implements fkc {
    public final /* synthetic */ kza a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ nvb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ h41 k;
    public final /* synthetic */ lza l;
    public final /* synthetic */ mza m;

    public /* synthetic */ uz7(kza kzaVar, long j, long j2, Context context, int i, nvb nvbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, h41 h41Var, lza lzaVar, mza mzaVar) {
        this.a = kzaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = nvbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = h41Var;
        this.l = lzaVar;
        this.m = mzaVar;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        kza kzaVar = this.a;
        kzaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        nvb nvbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            az7.T0(context, i, nvbVar, j, 2131749568);
            return;
        }
        long longValue2 = l.longValue();
        h56 h56Var = new h56(context, i, this.g, this.h, this.i, this.j, nvbVar, kzaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        String M0 = fg6.M0(2131749270, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(fg6.a0(null, null, 2131749271, fg6.a0(null, null, 2131749573, c.s(longValue2, false))));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131746420, null), new xu0(longValue2, kzaVar, i, j, h56Var));
        alertDialog$Builder.o();
    }
}

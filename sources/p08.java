// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p08 implements qkc {
    public final /* synthetic */ zza a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ewb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ m41 k;
    public final /* synthetic */ a0b l;
    public final /* synthetic */ b0b m;

    public /* synthetic */ p08(zza zzaVar, long j, long j2, Context context, int i, ewb ewbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m41 m41Var, a0b a0bVar, b0b b0bVar) {
        this.a = zzaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = ewbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = m41Var;
        this.l = a0bVar;
        this.m = b0bVar;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        zza zzaVar = this.a;
        zzaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        ewb ewbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            sz7.T0(context, i, ewbVar, j, 2131749551);
            return;
        }
        long longValue2 = l.longValue();
        c66 c66Var = new c66(context, i, this.g, this.h, this.i, this.j, ewbVar, zzaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131749253, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = am.V2(jh6.a0(null, null, 2131749254, jh6.a0(null, null, 2131749559, c.s(longValue2, false))));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131746403, null), new cv0(longValue2, zzaVar, i, j, c66Var));
        alertDialog$Builder.o();
    }
}

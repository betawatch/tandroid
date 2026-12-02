// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey7 implements jic {
    public final /* synthetic */ nxa a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ stb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ b41 k;
    public final /* synthetic */ oxa l;
    public final /* synthetic */ pxa m;

    public /* synthetic */ ey7(nxa nxaVar, long j, long j2, Context context, int i, stb stbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, b41 b41Var, oxa oxaVar, pxa pxaVar) {
        this.a = nxaVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = stbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = b41Var;
        this.l = oxaVar;
        this.m = pxaVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        nxa nxaVar = this.a;
        nxaVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        stb stbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            kx7.T0(context, i, stbVar, j, 2131749567);
            return;
        }
        long longValue2 = l.longValue();
        s46 s46Var = new s46(context, i, this.g, this.h, this.i, this.j, stbVar, nxaVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = pf6.M0(2131749269, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(pf6.a0(null, null, 2131749270, pf6.a0(null, null, 2131749572, c.s(longValue2, false))));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.j(pf6.M0(2131746459, null), new ru0(longValue2, nxaVar, i, j, s46Var));
        alertDialog$Builder.o();
    }
}

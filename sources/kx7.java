// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx7 implements vhc {
    public final /* synthetic */ int a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ TLRPC.InputPeer c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;
    public final /* synthetic */ uw7 g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ long i;
    public final /* synthetic */ atb j;
    public final /* synthetic */ uwa k;
    public final /* synthetic */ p31 l;
    public final /* synthetic */ vwa m;
    public final /* synthetic */ wwa n;
    public final /* synthetic */ long o;

    public /* synthetic */ kx7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, uw7 uw7Var, Context context, long j2, atb atbVar, uwa uwaVar, p31 p31Var, vwa vwaVar, wwa wwaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = uw7Var;
        this.h = context;
        this.i = j2;
        this.j = atbVar;
        this.k = uwaVar;
        this.l = p31Var;
        this.m = vwaVar;
        this.n = wwaVar;
        this.o = j3;
    }

    @Override // vhc
    public final void a(Object obj) {
        final vhc vhcVar = (vhc) obj;
        final long j = this.f;
        final uw7 uw7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final atb atbVar = this.j;
        final uwa uwaVar = this.k;
        final p31 p31Var = this.l;
        final vwa vwaVar = this.m;
        final wwa wwaVar = this.n;
        final long j3 = this.o;
        qx7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new ohc() { // from class: nx7
            @Override // ohc
            public final void a(Object obj2, Object obj3) {
                p55 p55Var = (p55) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                vhc vhcVar2 = vhcVar;
                if (p55Var != null && p55Var.b == j) {
                    vhcVar2.a(p55Var);
                    return;
                }
                vhcVar2.a(null);
                uw7 uw7Var2 = uw7Var;
                Context context2 = context;
                int i2 = i;
                atb atbVar2 = atbVar;
                if (p55Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    qx7.w(context2, i2, atbVar2, uw7Var2.j(), tL_error, j3);
                    return;
                }
                uw7Var2.dismiss();
                String M0 = ue6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                qx7.v(tL_starGiftUnique2, M0);
                qx7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, atbVar2, uwaVar, p31Var, vwaVar, wwaVar);
            }
        });
    }
}

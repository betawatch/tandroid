// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz7 implements fkc {
    public final /* synthetic */ int a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ TLRPC.InputPeer c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;
    public final /* synthetic */ ty7 g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ long i;
    public final /* synthetic */ hvb j;
    public final /* synthetic */ bza k;
    public final /* synthetic */ c41 l;
    public final /* synthetic */ cza m;
    public final /* synthetic */ dza n;
    public final /* synthetic */ long o;

    public /* synthetic */ jz7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, ty7 ty7Var, Context context, long j2, hvb hvbVar, bza bzaVar, c41 c41Var, cza czaVar, dza dzaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = ty7Var;
        this.h = context;
        this.i = j2;
        this.j = hvbVar;
        this.k = bzaVar;
        this.l = c41Var;
        this.m = czaVar;
        this.n = dzaVar;
        this.o = j3;
    }

    @Override // fkc
    public final void a(Object obj) {
        final fkc fkcVar = (fkc) obj;
        final long j = this.f;
        final ty7 ty7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final hvb hvbVar = this.j;
        final bza bzaVar = this.k;
        final c41 c41Var = this.l;
        final cza czaVar = this.m;
        final dza dzaVar = this.n;
        final long j3 = this.o;
        pz7.s(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new yjc() { // from class: mz7
            @Override // yjc
            public final void a(Object obj2, Object obj3) {
                t65 t65Var = (t65) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                fkc fkcVar2 = fkcVar;
                if (t65Var != null && t65Var.b == j) {
                    fkcVar2.a(t65Var);
                    return;
                }
                fkcVar2.a(null);
                ty7 ty7Var2 = ty7Var;
                Context context2 = context;
                int i2 = i;
                hvb hvbVar2 = hvbVar;
                if (t65Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    pz7.x(context2, i2, hvbVar2, ty7Var2.j(), tL_error, j3);
                    return;
                }
                ty7Var2.dismiss();
                String M0 = ag6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                pz7.w(tL_starGiftUnique2, M0);
                pz7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, hvbVar2, bzaVar, c41Var, czaVar, dzaVar);
            }
        });
    }
}

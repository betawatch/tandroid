// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay7 implements qic {
    public final /* synthetic */ int a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ TLRPC.InputPeer c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;
    public final /* synthetic */ kx7 g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ long i;
    public final /* synthetic */ stb j;
    public final /* synthetic */ nxa k;
    public final /* synthetic */ c41 l;
    public final /* synthetic */ oxa m;
    public final /* synthetic */ pxa n;
    public final /* synthetic */ long o;

    public /* synthetic */ ay7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, kx7 kx7Var, Context context, long j2, stb stbVar, nxa nxaVar, c41 c41Var, oxa oxaVar, pxa pxaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = kx7Var;
        this.h = context;
        this.i = j2;
        this.j = stbVar;
        this.k = nxaVar;
        this.l = c41Var;
        this.m = oxaVar;
        this.n = pxaVar;
        this.o = j3;
    }

    @Override // qic
    public final void a(Object obj) {
        final qic qicVar = (qic) obj;
        final long j = this.f;
        final kx7 kx7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final stb stbVar = this.j;
        final nxa nxaVar = this.k;
        final c41 c41Var = this.l;
        final oxa oxaVar = this.m;
        final pxa pxaVar = this.n;
        final long j3 = this.o;
        gy7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new jic() { // from class: dy7
            @Override // jic
            public final void a(Object obj2, Object obj3) {
                l65 l65Var = (l65) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                qic qicVar2 = qicVar;
                if (l65Var != null && l65Var.b == j) {
                    qicVar2.a(l65Var);
                    return;
                }
                qicVar2.a(null);
                kx7 kx7Var2 = kx7Var;
                Context context2 = context;
                int i2 = i;
                stb stbVar2 = stbVar;
                if (l65Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    gy7.w(context2, i2, stbVar2, kx7Var2.j(), tL_error, j3);
                    return;
                }
                kx7Var2.dismiss();
                String M0 = qf6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                gy7.v(tL_starGiftUnique2, M0);
                gy7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, stbVar2, nxaVar, c41Var, oxaVar, pxaVar);
            }
        });
    }
}

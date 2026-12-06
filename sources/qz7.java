// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz7 implements mkc {
    public final /* synthetic */ int a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ TLRPC.InputPeer c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;
    public final /* synthetic */ az7 g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ long i;
    public final /* synthetic */ nvb j;
    public final /* synthetic */ kza k;
    public final /* synthetic */ h41 l;
    public final /* synthetic */ lza m;
    public final /* synthetic */ mza n;
    public final /* synthetic */ long o;

    public /* synthetic */ qz7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, az7 az7Var, Context context, long j2, nvb nvbVar, kza kzaVar, h41 h41Var, lza lzaVar, mza mzaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = az7Var;
        this.h = context;
        this.i = j2;
        this.j = nvbVar;
        this.k = kzaVar;
        this.l = h41Var;
        this.m = lzaVar;
        this.n = mzaVar;
        this.o = j3;
    }

    @Override // mkc
    public final void a(Object obj) {
        final mkc mkcVar = (mkc) obj;
        final long j = this.f;
        final az7 az7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final nvb nvbVar = this.j;
        final kza kzaVar = this.k;
        final h41 h41Var = this.l;
        final lza lzaVar = this.m;
        final mza mzaVar = this.n;
        final long j3 = this.o;
        wz7.s(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new fkc() { // from class: tz7
            @Override // fkc
            public final void a(Object obj2, Object obj3) {
                z65 z65Var = (z65) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                mkc mkcVar2 = mkcVar;
                if (z65Var != null && z65Var.b == j) {
                    mkcVar2.a(z65Var);
                    return;
                }
                mkcVar2.a(null);
                az7 az7Var2 = az7Var;
                Context context2 = context;
                int i2 = i;
                nvb nvbVar2 = nvbVar;
                if (z65Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    wz7.x(context2, i2, nvbVar2, az7Var2.j(), tL_error, j3);
                    return;
                }
                az7Var2.dismiss();
                String M0 = fg6.M0(2131749380, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                wz7.w(tL_starGiftUnique2, M0);
                wz7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, nvbVar2, kzaVar, h41Var, lzaVar, mzaVar);
            }
        });
    }
}

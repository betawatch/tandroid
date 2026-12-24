// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ubb implements kyc {
    public final /* synthetic */ meb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ l31 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ g85 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ ubb(meb mebVar, long j, l31 l31Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, g85 g85Var, boolean z, String str) {
        this.a = mebVar;
        this.b = j;
        this.c = l31Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = g85Var;
        this.h = z;
        this.i = str;
    }

    @Override // kyc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        meb mebVar = this.a;
        long C = c.F(mebVar.a).C();
        l31 l31Var = this.c;
        kyc kycVar = null;
        if (C < max) {
            l31Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
            String M0 = xo6.M0(2131742505, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.V(null, null, 2131742504, c.t(max, false));
            alertDialog$Builder.g(xo6.M0(2131742503, null), null);
            alertDialog$Builder.j(xo6.M0(2131742347, null), new lbb(mebVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User a2 = j > 0 ? pq7.v1(mebVar.a).a2(Long.valueOf(j)) : null;
        final long e = hwc.h(mebVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = mebVar.a;
        c F = c.F(i);
        n18 n18Var = new n18((Object) mebVar, (Object) l31Var, (Object) this.g, (byte) 12);
        final boolean z = this.h;
        final String str = this.i;
        if (j == e) {
            kycVar = new kyc() { // from class: xbb
                @Override // kyc
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (z) {
                            return;
                        }
                        cn.g3(new sta((Object) null, document2, xo6.a0(null, null, 2131749481, str), (byte) 17));
                    } else {
                        int i2 = i;
                        ygb v = ygb.v(i2, false);
                        long j2 = e;
                        v.M(j2);
                        z98.z(i2, tL_starGiftUnique.slug, false, null);
                        cn.g3(new sta(new dd7((byte) 3, j2), document2, xo6.M0(2131749981, null), (byte) 17));
                    }
                }
            };
        } else if (!z) {
            kycVar = new kyc() { // from class: wbb
                @Override // kyc
                public final void a(Object obj2) {
                    Boolean bool = (Boolean) obj2;
                    if (bool.booleanValue()) {
                        ygb.v(i, false).M(e);
                    }
                    boolean booleanValue = bool.booleanValue();
                    String str2 = str;
                    cn.g3(new sta((Object) null, document, booleanValue ? cn.W2(xo6.a0(null, null, 2131749765, str2, km3.s(j))) : xo6.a0(null, null, 2131749481, str2), (byte) 17));
                }
            };
        }
        F.j(a2, this.f, stargiftdepositpayload, n18Var, kycVar);
    }
}

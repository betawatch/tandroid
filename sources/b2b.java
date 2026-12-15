// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b2b implements cnc {
    public final /* synthetic */ v4b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ w25 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ b2b(v4b v4bVar, long j, u11 u11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, w25 w25Var, boolean z, String str) {
        this.a = v4bVar;
        this.b = j;
        this.c = u11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = w25Var;
        this.h = z;
        this.i = str;
    }

    @Override // cnc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        v4b v4bVar = this.a;
        long A = c.D(v4bVar.a).A();
        byte b = 1;
        u11 u11Var = this.c;
        if (A < max) {
            u11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
            String M0 = ki6.M0(2131742618, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.V(null, null, 2131742617, c.r(max, false));
            alertDialog$Builder.g(ki6.M0(2131742616, null), null);
            alertDialog$Builder.j(ki6.M0(2131742461, null), new t1b(v4bVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? oj7.s1(v4bVar.a).X1(Long.valueOf(j)) : null;
        final long e = ilc.h(v4bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = v4bVar.a;
        c D = c.D(i);
        au7 au7Var = new au7((Object) v4bVar, (Object) u11Var, (Object) this.g, (byte) 11);
        final boolean z = this.h;
        final String str = this.i;
        cnc cncVar = j != e ? z ? null : new cnc() { // from class: h2b
            @Override // cnc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    g7b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                bm.f3(new mza((Object) null, document, booleanValue ? bm.V2(ki6.a0(null, null, 2131749835, str2, si3.s(j))) : ki6.a0(null, null, 2131749551, str2), (byte) 6));
            }
        } : new cnc() { // from class: i2b
            @Override // cnc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    bm.f3(new mza((Object) null, document2, ki6.a0(null, null, 2131749551, str), (byte) 6));
                    return;
                }
                int i2 = i;
                g7b v = g7b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = y18.a;
                if (!TextUtils.isEmpty(str2)) {
                    bm.g3(new up1(i2, 0, str2, false), y18.c[0]);
                }
                bm.f3(new mza(new a67((byte) 3, j2), document2, ki6.M0(2131750051, null), (byte) 6));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.s0(X1, str2, 0L, null, null, this.f, null, au7Var, cncVar != null ? new ux1(D, cncVar, (byte) 28) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            au7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

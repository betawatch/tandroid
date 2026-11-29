// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cva implements rfc {
    public final /* synthetic */ sxa a;
    public final /* synthetic */ long b;
    public final /* synthetic */ l11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ uy4 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ cva(sxa sxaVar, long j, l11 l11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, uy4 uy4Var, boolean z, String str) {
        this.a = sxaVar;
        this.b = j;
        this.c = l11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = uy4Var;
        this.h = z;
        this.i = str;
    }

    @Override // rfc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        sxa sxaVar = this.a;
        long z = c.C(sxaVar.a).z();
        byte b = 1;
        l11 l11Var = this.c;
        if (z < max) {
            l11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
            String M0 = nd6.M0(2131742684, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.V(null, null, 2131742683, c.r(max, false));
            alertDialog$Builder.g(nd6.M0(2131742682, null), null);
            alertDialog$Builder.j(nd6.M0(2131742589, null), new tua(sxaVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User Y1 = j > 0 ? ye7.t1(sxaVar.a).Y1(Long.valueOf(j)) : null;
        final long e = aec.h(sxaVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = sxaVar.a;
        c C = c.C(i);
        e88 e88Var = new e88((Object) sxaVar, (Object) l11Var, (Object) this.g, (byte) 8);
        final boolean z2 = this.h;
        final String str = this.i;
        rfc rfcVar = j != e ? z2 ? null : new rfc() { // from class: eva
            @Override // rfc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    e0b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                hm.c3(new cu9(null, document, booleanValue ? hm.S2(nd6.a0(null, null, 2131749812, str2, fh3.s(j))) : nd6.a0(null, null, 2131749549, str2)));
            }
        } : new rfc() { // from class: fva
            @Override // rfc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z2) {
                        return;
                    }
                    hm.c3(new cu9(null, document2, nd6.a0(null, null, 2131749549, str)));
                    return;
                }
                int i2 = i;
                e0b v = e0b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = nv7.a;
                if (!TextUtils.isEmpty(str2)) {
                    hm.d3(new np1(i2, 0, str2, false), nv7.c[0]);
                }
                hm.c3(new cu9(new q17((byte) 4, j2), document2, nd6.M0(2131750029, null)));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.f0(str2, true);
            }
            C.o0(Y1, str2, 0L, null, null, this.f, null, e88Var, rfcVar != null ? new ox1(C, rfcVar, (byte) 28) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            e88Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

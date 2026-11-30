// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sua implements gfc {
    public final /* synthetic */ kxa a;
    public final /* synthetic */ long b;
    public final /* synthetic */ m01 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ yx4 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ sua(kxa kxaVar, long j, m01 m01Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, yx4 yx4Var, boolean z, String str) {
        this.a = kxaVar;
        this.b = j;
        this.c = m01Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = yx4Var;
        this.h = z;
        this.i = str;
    }

    @Override // gfc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        kxa kxaVar = this.a;
        long z = c.C(kxaVar.a).z();
        byte b = 1;
        m01 m01Var = this.c;
        if (z < max) {
            m01Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
            String M0 = sc6.M0(2131742708, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.V(null, null, 2131742707, c.r(max, false));
            alertDialog$Builder.g(sc6.M0(2131742706, null), null);
            alertDialog$Builder.j(sc6.M0(2131742613, null), new kua(kxaVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? ce7.s1(kxaVar.a).X1(Long.valueOf(j)) : null;
        final long e = pdc.h(kxaVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = kxaVar.a;
        c C = c.C(i);
        uu7 uu7Var = new uu7((Object) kxaVar, (Object) m01Var, (Object) this.g, (byte) 9);
        final boolean z2 = this.h;
        final String str = this.i;
        gfc gfcVar = j != e ? z2 ? null : new gfc() { // from class: vua
            @Override // gfc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    wza.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                gl.d3(new dva((Object) null, document, booleanValue ? gl.T2(sc6.a0(null, null, 2131749836, str2, fg3.s(j))) : sc6.a0(null, null, 2131749573, str2), (byte) 1));
            }
        } : new gfc() { // from class: wua
            @Override // gfc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z2) {
                        return;
                    }
                    gl.d3(new dva((Object) null, document2, sc6.a0(null, null, 2131749573, str), (byte) 1));
                    return;
                }
                int i2 = i;
                wza v = wza.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = ev7.a;
                if (!TextUtils.isEmpty(str2)) {
                    gl.e3(new po1(i2, 0, str2, false), ev7.c[0]);
                }
                gl.d3(new dva(new x07((byte) 4, j2), document2, sc6.M0(2131750053, null), (byte) 1));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.f0(str2, true);
            }
            C.o0(X1, str2, 0L, null, null, this.f, null, uu7Var, gfcVar != null ? new ux1(C, gfcVar, (byte) 27) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            uu7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

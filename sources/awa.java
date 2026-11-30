// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class awa implements ngc {
    public final /* synthetic */ sya a;
    public final /* synthetic */ long b;
    public final /* synthetic */ m01 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ ty4 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ awa(sya syaVar, long j, m01 m01Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, ty4 ty4Var, boolean z, String str) {
        this.a = syaVar;
        this.b = j;
        this.c = m01Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = ty4Var;
        this.h = z;
        this.i = str;
    }

    @Override // ngc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        sya syaVar = this.a;
        long A = c.D(syaVar.a).A();
        byte b = 1;
        m01 m01Var = this.c;
        if (A < max) {
            m01Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
            String M0 = xd6.M0(2131742708, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.V(null, null, 2131742707, c.r(max, false));
            alertDialog$Builder.g(xd6.M0(2131742706, null), null);
            alertDialog$Builder.j(xd6.M0(2131742554, null), new sva(syaVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? ef7.s1(syaVar.a).X1(Long.valueOf(j)) : null;
        final long e = wec.h(syaVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = syaVar.a;
        c D = c.D(i);
        jp7 jp7Var = new jp7((Object) syaVar, (Object) m01Var, (Object) this.g, (byte) 10);
        final boolean z = this.h;
        final String str = this.i;
        ngc ngcVar = j != e ? z ? null : new ngc() { // from class: dwa
            @Override // ngc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    e1b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                hl.d3(new lwa((Object) null, document, booleanValue ? hl.T2(xd6.a0(null, null, 2131749836, str2, ig3.s(j))) : xd6.a0(null, null, 2131749573, str2), (byte) 1));
            }
        } : new ngc() { // from class: ewa
            @Override // ngc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    hl.d3(new lwa((Object) null, document2, xd6.a0(null, null, 2131749573, str), (byte) 1));
                    return;
                }
                int i2 = i;
                e1b v = e1b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = lw7.a;
                if (!TextUtils.isEmpty(str2)) {
                    hl.e3(new po1(i2, 0, str2, false), lw7.c[0]);
                }
                hl.d3(new lwa(new y17((byte) 4, j2), document2, xd6.M0(2131750053, null), (byte) 1));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.r0(X1, str2, 0L, null, null, this.f, null, jp7Var, ngcVar != null ? new ux1(D, ngcVar, (byte) 27) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            jp7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

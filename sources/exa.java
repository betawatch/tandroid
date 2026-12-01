// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class exa implements shc {
    public final /* synthetic */ wza a;
    public final /* synthetic */ long b;
    public final /* synthetic */ x01 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ qz4 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ exa(wza wzaVar, long j, x01 x01Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, qz4 qz4Var, boolean z, String str) {
        this.a = wzaVar;
        this.b = j;
        this.c = x01Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = qz4Var;
        this.h = z;
        this.i = str;
    }

    @Override // shc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        wza wzaVar = this.a;
        long A = c.D(wzaVar.a).A();
        byte b = 1;
        x01 x01Var = this.c;
        if (A < max) {
            x01Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
            String M0 = ve6.M0(2131742708, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.V(null, null, 2131742707, c.r(max, false));
            alertDialog$Builder.g(ve6.M0(2131742706, null), null);
            alertDialog$Builder.j(ve6.M0(2131742554, null), new wwa(wzaVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? fg7.s1(wzaVar.a).X1(Long.valueOf(j)) : null;
        final long e = bgc.h(wzaVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = wzaVar.a;
        c D = c.D(i);
        lq7 lq7Var = new lq7((Object) wzaVar, (Object) x01Var, (Object) this.g, (byte) 10);
        final boolean z = this.h;
        final String str = this.i;
        shc shcVar = j != e ? z ? null : new shc() { // from class: hxa
            @Override // shc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    i2b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                gl.d3(new pxa((Object) null, document, booleanValue ? gl.T2(ve6.a0(null, null, 2131749836, str2, bh3.s(j))) : ve6.a0(null, null, 2131749573, str2), (byte) 0));
            }
        } : new shc() { // from class: ixa
            @Override // shc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    gl.d3(new pxa((Object) null, document2, ve6.a0(null, null, 2131749573, str), (byte) 0));
                    return;
                }
                int i2 = i;
                i2b v = i2b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = px7.a;
                if (!TextUtils.isEmpty(str2)) {
                    gl.e3(new bp1(i2, 0, str2, false), px7.c[0]);
                }
                gl.d3(new pxa(new x27((byte) 4, j2), document2, ve6.M0(2131750053, null), (byte) 0));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.r0(X1, str2, 0L, null, null, this.f, null, lq7Var, shcVar != null ? new gy1(D, shcVar, (byte) 27) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            lq7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

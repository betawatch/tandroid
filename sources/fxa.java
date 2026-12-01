// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fxa implements vhc {
    public final /* synthetic */ xza a;
    public final /* synthetic */ long b;
    public final /* synthetic */ x01 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ pz4 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ fxa(xza xzaVar, long j, x01 x01Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, pz4 pz4Var, boolean z, String str) {
        this.a = xzaVar;
        this.b = j;
        this.c = x01Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = pz4Var;
        this.h = z;
        this.i = str;
    }

    @Override // vhc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        xza xzaVar = this.a;
        long A = c.D(xzaVar.a).A();
        byte b = 1;
        x01 x01Var = this.c;
        if (A < max) {
            x01Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xzaVar.H0, xzaVar.getContext());
            String M0 = ue6.M0(2131742706, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.V(null, null, 2131742705, c.r(max, false));
            alertDialog$Builder.g(ue6.M0(2131742704, null), null);
            alertDialog$Builder.j(ue6.M0(2131742552, null), new xwa(xzaVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? fg7.s1(xzaVar.a).X1(Long.valueOf(j)) : null;
        final long e = dgc.h(xzaVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = xzaVar.a;
        c D = c.D(i);
        mq7 mq7Var = new mq7((Object) xzaVar, (Object) x01Var, (Object) this.g, (byte) 10);
        final boolean z = this.h;
        final String str = this.i;
        vhc vhcVar = j != e ? z ? null : new vhc() { // from class: ixa
            @Override // vhc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    j2b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                gl.d3(new qxa((Object) null, document, booleanValue ? gl.T2(ue6.a0(null, null, 2131749836, str2, bh3.s(j))) : ue6.a0(null, null, 2131749573, str2), (byte) 1));
            }
        } : new vhc() { // from class: jxa
            @Override // vhc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    gl.d3(new qxa((Object) null, document2, ue6.a0(null, null, 2131749573, str), (byte) 1));
                    return;
                }
                int i2 = i;
                j2b v = j2b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = qx7.a;
                if (!TextUtils.isEmpty(str2)) {
                    gl.e3(new bp1(i2, 0, str2, false), qx7.c[0]);
                }
                gl.d3(new qxa(new w27((byte) 4, j2), document2, ue6.M0(2131750053, null), (byte) 1));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.r0(X1, str2, 0L, null, null, this.f, null, mq7Var, vhcVar != null ? new gy1(D, vhcVar, (byte) 27) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            mq7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

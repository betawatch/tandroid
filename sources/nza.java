// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nza implements fkc {
    public final /* synthetic */ d2b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ k11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ t05 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ nza(d2b d2bVar, long j, k11 k11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, t05 t05Var, boolean z, String str) {
        this.a = d2bVar;
        this.b = j;
        this.c = k11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = t05Var;
        this.h = z;
        this.i = str;
    }

    @Override // fkc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        d2b d2bVar = this.a;
        long A = c.D(d2bVar.a).A();
        byte b = 1;
        k11 k11Var = this.c;
        if (A < max) {
            k11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
            String M0 = ag6.M0(2131742657, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.V(null, null, 2131742656, c.r(max, false));
            alertDialog$Builder.g(ag6.M0(2131742655, null), null);
            alertDialog$Builder.j(ag6.M0(2131742503, null), new eza(d2bVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? kh7.s1(d2bVar.a).X1(Long.valueOf(j)) : null;
        final long e = nic.h(d2bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = d2bVar.a;
        c D = c.D(i);
        xr7 xr7Var = new xr7((Object) d2bVar, (Object) k11Var, (Object) this.g, (byte) 10);
        final boolean z = this.h;
        final String str = this.i;
        fkc fkcVar = j != e ? z ? null : new fkc() { // from class: rza
            @Override // fkc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    o4b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                pl.e3(new mza((Object) null, document, booleanValue ? pl.U2(ag6.a0(null, null, 2131749836, str2, uh3.s(j))) : ag6.a0(null, null, 2131749573, str2), (byte) 3));
            }
        } : new fkc() { // from class: sza
            @Override // fkc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    pl.e3(new mza((Object) null, document2, ag6.a0(null, null, 2131749573, str), (byte) 3));
                    return;
                }
                int i2 = i;
                o4b v = o4b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = pz7.a;
                if (!TextUtils.isEmpty(str2)) {
                    pl.f3(new np1(i2, 0, str2, false), pz7.c[0]);
                }
                pl.e3(new mza(new b47((byte) 4, j2), document2, ag6.M0(2131750053, null), (byte) 3));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.r0(X1, str2, 0L, null, null, this.f, null, xr7Var, fkcVar != null ? new ty1(D, fkcVar, (byte) 27) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            xr7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

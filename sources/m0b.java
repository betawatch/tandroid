// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0b implements xkc {
    public final /* synthetic */ d3b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ d25 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ m0b(d3b d3bVar, long j, u11 u11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, d25 d25Var, boolean z, String str) {
        this.a = d3bVar;
        this.b = j;
        this.c = u11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = d25Var;
        this.h = z;
        this.i = str;
    }

    @Override // xkc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        d3b d3bVar = this.a;
        long A = c.D(d3bVar.a).A();
        byte b = 1;
        u11 u11Var = this.c;
        if (A < max) {
            u11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
            String M0 = jh6.M0(2131742635, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.V(null, null, 2131742634, c.r(max, false));
            alertDialog$Builder.g(jh6.M0(2131742633, null), null);
            alertDialog$Builder.j(jh6.M0(2131742481, null), new c0b(d3bVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? li7.s1(d3bVar.a).X1(Long.valueOf(j)) : null;
        final long e = djc.h(d3bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = d3bVar.a;
        c D = c.D(i);
        xs7 xs7Var = new xs7((Object) d3bVar, (Object) u11Var, (Object) this.g, (byte) 11);
        final boolean z = this.h;
        final String str = this.i;
        xkc xkcVar = j != e ? z ? null : new xkc() { // from class: r0b
            @Override // xkc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    o5b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                am.f3(new j0b((Object) null, document, booleanValue ? am.V2(jh6.a0(null, null, 2131749839, str2, fi3.s(j))) : jh6.a0(null, null, 2131749560, str2), (byte) 4));
            }
        } : new xkc() { // from class: s0b
            @Override // xkc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    am.f3(new j0b((Object) null, document2, jh6.a0(null, null, 2131749560, str), (byte) 4));
                    return;
                }
                int i2 = i;
                o5b v = o5b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = q08.a;
                if (!TextUtils.isEmpty(str2)) {
                    am.g3(new vp1(i2, 0, str2, false), q08.c[0]);
                }
                am.f3(new j0b(new z47((byte) 3, j2), document2, jh6.M0(2131750055, null), (byte) 4));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.r0(X1, str2, 0L, null, null, this.f, null, xs7Var, xkcVar != null ? new tx1(D, xkcVar, (byte) 28) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            xs7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

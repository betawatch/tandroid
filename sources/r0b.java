// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r0b implements glc {
    public final /* synthetic */ h3b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ d25 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ r0b(h3b h3bVar, long j, u11 u11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, d25 d25Var, boolean z, String str) {
        this.a = h3bVar;
        this.b = j;
        this.c = u11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = d25Var;
        this.h = z;
        this.i = str;
    }

    @Override // glc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        h3b h3bVar = this.a;
        long A = c.D(h3bVar.a).A();
        byte b = 1;
        u11 u11Var = this.c;
        if (A < max) {
            u11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
            String M0 = kh6.M0(2131742649, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.V(null, null, 2131742648, c.r(max, false));
            alertDialog$Builder.g(kh6.M0(2131742647, null), null);
            alertDialog$Builder.j(kh6.M0(2131742495, null), new j0b(h3bVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? xi7.s1(h3bVar.a).X1(Long.valueOf(j)) : null;
        final long e = njc.h(h3bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = h3bVar.a;
        c D = c.D(i);
        cg7 cg7Var = new cg7((Object) h3bVar, (Object) u11Var, (Object) this.g, (byte) 12);
        final boolean z = this.h;
        final String str = this.i;
        glc glcVar = j != e ? z ? null : new glc() { // from class: y0b
            @Override // glc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    s5b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                bm.f3(new n0b((Object) null, document, booleanValue ? bm.V2(kh6.a0(null, null, 2131749838, str2, gi3.s(j))) : kh6.a0(null, null, 2131749565, str2), (byte) 3));
            }
        } : new glc() { // from class: z0b
            @Override // glc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                byte b2 = 3;
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    bm.f3(new n0b((Object) null, document2, kh6.a0(null, null, 2131749565, str), (byte) 3));
                    return;
                }
                int i2 = i;
                s5b v = s5b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = b18.a;
                if (!TextUtils.isEmpty(str2)) {
                    bm.g3(new xp1(i2, 0, str2, false), b18.c[0]);
                }
                bm.f3(new n0b(new l57(b2, j2), document2, kh6.M0(2131750054, null), (byte) 3));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.r0(X1, str2, 0L, null, null, this.f, null, cg7Var, glcVar != null ? new xx1(D, glcVar, (byte) 28) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            cg7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

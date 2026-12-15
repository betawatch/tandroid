// default package

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v1b implements qmc {
    public final /* synthetic */ p4b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ r25 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ v1b(p4b p4bVar, long j, u11 u11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, r25 r25Var, boolean z, String str) {
        this.a = p4bVar;
        this.b = j;
        this.c = u11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = r25Var;
        this.h = z;
        this.i = str;
    }

    @Override // qmc
    public final void a(Object obj) {
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        p4b p4bVar = this.a;
        long A = c.D(p4bVar.a).A();
        byte b = 1;
        u11 u11Var = this.c;
        if (A < max) {
            u11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p4bVar.H0, p4bVar.getContext());
            String M0 = fi6.M0(2131742618, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.V(null, null, 2131742617, c.r(max, false));
            alertDialog$Builder.g(fi6.M0(2131742616, null), null);
            alertDialog$Builder.j(fi6.M0(2131742461, null), new n1b(p4bVar, b));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User X1 = j > 0 ? ij7.s1(p4bVar.a).X1(Long.valueOf(j)) : null;
        final long e = wkc.h(p4bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = p4bVar.a;
        c D = c.D(i);
        ut7 ut7Var = new ut7((Object) p4bVar, (Object) u11Var, (Object) this.g, (byte) 11);
        final boolean z = this.h;
        final String str = this.i;
        qmc qmcVar = j != e ? z ? null : new qmc() { // from class: b2b
            @Override // qmc
            public final void a(Object obj2) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    a7b.v(i, false).M(e);
                }
                boolean booleanValue = bool.booleanValue();
                String str2 = str;
                bm.f3(new gza((Object) null, document, booleanValue ? bm.V2(fi6.a0(null, null, 2131749835, str2, ri3.s(j))) : fi6.a0(null, null, 2131749551, str2), (byte) 6));
            }
        } : new qmc() { // from class: c2b
            @Override // qmc
            public final void a(Object obj2) {
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                TLRPC.Document document2 = document;
                if (!booleanValue) {
                    if (z) {
                        return;
                    }
                    bm.f3(new gza((Object) null, document2, fi6.a0(null, null, 2131749551, str), (byte) 6));
                    return;
                }
                int i2 = i;
                a7b v = a7b.v(i2, false);
                long j2 = e;
                v.M(j2);
                String str2 = tL_starGiftUnique.slug;
                HashMap hashMap = s18.a;
                if (!TextUtils.isEmpty(str2)) {
                    bm.g3(new up1(i2, 0, str2, false), s18.c[0]);
                }
                bm.f3(new gza(new u57((byte) 3, j2), document2, fi6.M0(2131750051, null), (byte) 6));
            }
        };
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            D.s0(X1, str2, 0L, null, null, this.f, null, ut7Var, qmcVar != null ? new tx1(D, qmcVar, (byte) 28) : null, c.i(stargiftdepositpayload), null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            ut7Var.a(e2.getMessage() == null ? "NULL_ERROR" : e2.getMessage());
        }
    }
}

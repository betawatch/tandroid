// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ebb implements qhe {
    public final /* synthetic */ geb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ f31 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ b85 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ ebb(geb gebVar, long j, f31 f31Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, b85 b85Var, boolean z, String str) {
        this.a = gebVar;
        this.b = j;
        this.c = f31Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = b85Var;
        this.h = z;
        this.i = str;
    }

    @Override // qhe
    public final void a(Object obj) {
        qoc qocVar = (qoc) obj;
        long max = Math.max(0L, this.b) + qocVar.amount;
        geb gebVar = this.a;
        long C = c.F(gebVar.a).C();
        f31 f31Var = this.c;
        qhe qheVar = null;
        if (C < max) {
            f31Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
            String M0 = qo6.M0(2131742508, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.V(null, null, 2131742507, c.t(max, false));
            alertDialog$Builder.g(qo6.M0(2131742506, null), null);
            alertDialog$Builder.j(qo6.M0(2131742350, null), new cbb(gebVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User b2 = j > 0 ? kq7.w1(gebVar.a).b2(Long.valueOf(j)) : null;
        final long e = mfe.h(gebVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = gebVar.a;
        c F = c.F(i);
        mn7 mn7Var = new mn7((Object) gebVar, (Object) f31Var, (Object) this.g, (byte) 13);
        final boolean z = this.h;
        final String str = this.i;
        if (j == e) {
            qheVar = new qhe() { // from class: qbb
                @Override // qhe
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (z) {
                            return;
                        }
                        an.h3(new kta((Object) null, document2, qo6.a0(null, null, 2131749484, str), (byte) 17));
                    } else {
                        int i2 = i;
                        sgb v = sgb.v(i2, false);
                        long j2 = e;
                        v.M(j2);
                        u98.z(i2, tL_starGiftUnique.slug, false, null);
                        an.h3(new kta(new vc7((byte) 3, j2), document2, qo6.M0(2131749980, null), (byte) 17));
                    }
                }
            };
        } else if (!z) {
            qheVar = new qhe() { // from class: pbb
                @Override // qhe
                public final void a(Object obj2) {
                    Boolean bool = (Boolean) obj2;
                    if (bool.booleanValue()) {
                        sgb.v(i, false).M(e);
                    }
                    boolean booleanValue = bool.booleanValue();
                    String str2 = str;
                    an.h3(new kta((Object) null, document, booleanValue ? an.X2(qo6.a0(null, null, 2131749764, str2, dm3.s(j))) : qo6.a0(null, null, 2131749484, str2), (byte) 17));
                }
            };
        }
        F.j(b2, this.f, qocVar, mn7Var, qheVar);
    }
}

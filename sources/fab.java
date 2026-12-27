// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fab implements ege {
    public final /* synthetic */ hdb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ e31 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ a85 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ fab(hdb hdbVar, long j, e31 e31Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, a85 a85Var, boolean z, String str) {
        this.a = hdbVar;
        this.b = j;
        this.c = e31Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = a85Var;
        this.h = z;
        this.i = str;
    }

    @Override // ege
    public final void a(Object obj) {
        inc incVar = (inc) obj;
        long max = Math.max(0L, this.b) + incVar.amount;
        hdb hdbVar = this.a;
        long C = c.F(hdbVar.a).C();
        e31 e31Var = this.c;
        ege egeVar = null;
        if (C < max) {
            e31Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
            String M0 = oo6.M0(2131742508, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.V(null, null, 2131742507, c.t(max, false));
            alertDialog$Builder.g(oo6.M0(2131742506, null), null);
            alertDialog$Builder.j(oo6.M0(2131742350, null), new dab(hdbVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        TLRPC.User b2 = j > 0 ? wp7.w1(hdbVar.a).b2(Long.valueOf(j)) : null;
        final long e = aee.h(hdbVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = hdbVar.a;
        c F = c.F(i);
        xm7 xm7Var = new xm7((Object) hdbVar, (Object) e31Var, (Object) this.g, (byte) 13);
        final boolean z = this.h;
        final String str = this.i;
        if (j == e) {
            egeVar = new ege() { // from class: qab
                @Override // ege
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (z) {
                            return;
                        }
                        an.h3(new hxa((Object) null, (Object) document2, (Object) oo6.a0(null, null, 2131749484, str), (byte) 16));
                    } else {
                        int i2 = i;
                        tfb v = tfb.v(i2, false);
                        long j2 = e;
                        v.M(j2);
                        w88.z(i2, tL_starGiftUnique.slug, false, null);
                        an.h3(new hxa((Object) new hc7((byte) 3, j2), (Object) document2, (Object) oo6.M0(2131749980, null), (byte) 16));
                    }
                }
            };
        } else if (!z) {
            egeVar = new ege() { // from class: pab
                @Override // ege
                public final void a(Object obj2) {
                    Boolean bool = (Boolean) obj2;
                    if (bool.booleanValue()) {
                        tfb.v(i, false).M(e);
                    }
                    boolean booleanValue = bool.booleanValue();
                    String str2 = str;
                    an.h3(new hxa((Object) null, document, booleanValue ? an.X2(oo6.a0(null, null, 2131749764, str2, cm3.s(j))) : oo6.a0(null, null, 2131749484, str2), (byte) 16));
                }
            };
        }
        F.j(b2, this.f, incVar, xm7Var, egeVar);
    }
}

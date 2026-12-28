// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class d0b implements d8f {
    public final /* synthetic */ c3b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ d21 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stars.TL_starGiftUnique e;
    public final /* synthetic */ TL_wallet.nftItem f;
    public final /* synthetic */ z35 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;

    public /* synthetic */ d0b(c3b c3bVar, long j, d21 d21Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, z35 z35Var, boolean z, String str) {
        this.a = c3bVar;
        this.b = j;
        this.c = d21Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = z35Var;
        this.h = z;
        this.i = str;
    }

    @Override // d8f
    public final void a(Object obj) {
        rfd rfdVar = (rfd) obj;
        long max = Math.max(0L, this.b) + rfdVar.amount;
        c3b c3bVar = this.a;
        long C = c.F(c3bVar.a).C();
        d21 d21Var = this.c;
        d8f d8fVar = null;
        if (C < max) {
            d21Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
            String M0 = ki6.M0(2131742508, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.V(null, null, 2131742507, c.t(max, false));
            alertDialog$Builder.g(ki6.M0(2131742506, null), null);
            alertDialog$Builder.j(ki6.M0(2131742350, null), new b0b(c3bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        qzc b2 = j > 0 ? gj7.w1(c3bVar.a).b2(Long.valueOf(j)) : null;
        final long e = b6f.h(c3bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i = c3bVar.a;
        c F = c.F(i);
        bg7 bg7Var = new bg7((Object) c3bVar, (Object) d21Var, (Object) this.g, (byte) 13);
        final boolean z = this.h;
        final String str = this.i;
        if (j == e) {
            d8fVar = new d8f() { // from class: n0b
                @Override // d8f
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (z) {
                            return;
                        }
                        nm.h3(new xna((Object) null, document2, ki6.a0(null, null, 2131749484, str), (byte) 16));
                    } else {
                        int i2 = i;
                        o5b v = o5b.v(i2, false);
                        long j2 = e;
                        v.M(j2);
                        d28.z(i2, tL_starGiftUnique.slug, false, null);
                        nm.h3(new xna(new y57((byte) 3, j2), document2, ki6.M0(2131749980, null), (byte) 16));
                    }
                }
            };
        } else if (!z) {
            d8fVar = new d8f() { // from class: m0b
                @Override // d8f
                public final void a(Object obj2) {
                    Boolean bool = (Boolean) obj2;
                    if (bool.booleanValue()) {
                        o5b.v(i, false).M(e);
                    }
                    boolean booleanValue = bool.booleanValue();
                    String str2 = str;
                    nm.h3(new xna((Object) null, document, booleanValue ? nm.X2(ki6.a0(null, null, 2131749764, str2, fj3.s(j))) : ki6.a0(null, null, 2131749484, str2), (byte) 16));
                }
            };
        }
        F.j(b2, this.f, rfdVar, bg7Var, d8fVar);
    }
}

// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0b implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ j0b(m2b m2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                p11 j = wdVar.j(-1, true, true);
                j.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = m2bVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(m2bVar.a).sendRequest(updatestargiftprice, new ju8(m2bVar, j, tL_starGiftUnique, (byte) 17));
                break;
            default:
                q11.w(m2bVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

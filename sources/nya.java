// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nya implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ nya(q0b q0bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                k11 g = qdVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = q0bVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(q0bVar.a).sendRequest(updatestargiftprice, new ts8(q0bVar, g, tL_starGiftUnique, (byte) 16));
                break;
            default:
                l11.w(q0bVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

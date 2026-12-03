// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mya implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ mya(p0b p0bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                j11 g = pdVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = p0bVar.p1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(p0bVar.a).sendRequest(updatestargiftprice, new ss8(p0bVar, g, tL_starGiftUnique, (byte) 16));
                break;
            default:
                k11.w(p0bVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ova implements fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ ova(sxa sxaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = tL_starGiftUnique;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                l11 g = ieVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = sxaVar.v1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(sxaVar.a).sendRequest(updatestargiftprice, new dq8((Object) sxaVar, (Object) g, (Object) tL_starGiftUnique, (byte) 15));
                break;
            default:
                m11.w(sxaVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

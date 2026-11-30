// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pwa implements fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ pwa(sya syaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = tL_starGiftUnique;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                m01 g = idVar.g(-1, true, true);
                g.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = syaVar.v1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(syaVar.a).sendRequest(updatestargiftprice, new yq8(syaVar, g, tL_starGiftUnique, (byte) 16));
                break;
            default:
                n01.w(syaVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

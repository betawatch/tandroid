// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bbb implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ bbb(hdb hdbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = tL_starGiftUnique;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                e31 h = dfVar.h(-1, true, true);
                h.d();
                xdd xddVar = new xdd();
                xddVar.stargift = hdbVar.t1();
                xddVar.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(hdbVar.a).sendRequest(xddVar, new l39(hdbVar, h, tL_starGiftUnique, (byte) 16));
                break;
            default:
                f31.w(hdbVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

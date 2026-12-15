// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j2b implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ j2b(p4b p4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = p4bVar.q1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(p4bVar.a).sendRequest(updatestargiftprice, new ew8(p4bVar, h, tL_starGiftUnique, (byte) 18));
                break;
            default:
                v11.w(p4bVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

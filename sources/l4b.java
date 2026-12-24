// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftPrice;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l4b implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ l4b(o6b o6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                r11 h = deVar.h(-1, true, true);
                h.d();
                TLMethod_payments_updateStarGiftPrice tLMethod_payments_updateStarGiftPrice = new TLMethod_payments_updateStarGiftPrice();
                tLMethod_payments_updateStarGiftPrice.stargift = o6bVar.t1();
                tLMethod_payments_updateStarGiftPrice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_payments_updateStarGiftPrice, new lc8((Object) o6bVar, (Object) h, (Object) tL_starGiftUnique, (byte) 20));
                break;
            default:
                s11.w(o6bVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

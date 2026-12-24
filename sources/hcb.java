// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftPrice;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hcb implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ hcb(meb mebVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = tL_starGiftUnique;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                l31 h = efVar.h(-1, true, true);
                h.d();
                TLMethod_payments_updateStarGiftPrice tLMethod_payments_updateStarGiftPrice = new TLMethod_payments_updateStarGiftPrice();
                tLMethod_payments_updateStarGiftPrice.stargift = mebVar.t1();
                tLMethod_payments_updateStarGiftPrice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_payments_updateStarGiftPrice, new zi8((Object) mebVar, (Object) h, (Object) tL_starGiftUnique, (byte) 20));
                break;
            default:
                m31.w(mebVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

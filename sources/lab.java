// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lab implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ lab(pcb pcbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = tL_starGiftUnique;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                k21 h = eeVar.h(-1, true, true);
                h.d();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                updatestargiftprice.stargift = pcbVar.r1();
                updatestargiftprice.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(pcbVar.a).sendRequest(updatestargiftprice, new nh8((Object) pcbVar, (Object) h, (Object) tL_starGiftUnique, (byte) 21));
                break;
            default:
                l21.w(pcbVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

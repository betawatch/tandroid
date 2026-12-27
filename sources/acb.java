// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class acb implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ acb(geb gebVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = tL_starGiftUnique;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                f31 h = dfVar.h(-1, true, true);
                h.d();
                hfd hfdVar = new hfd();
                hfdVar.stargift = gebVar.t1();
                hfdVar.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(gebVar.a).sendRequest(hfdVar, new ui8((Object) gebVar, (Object) h, (Object) tL_starGiftUnique, (byte) 19));
                break;
            default:
                g31.w(gebVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

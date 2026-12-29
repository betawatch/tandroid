// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class r2b implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ r2b(v4b v4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                e21 h = zeVar.h(-1, true, true);
                h.d();
                cae caeVar = new cae();
                caeVar.stargift = v4bVar.t1();
                caeVar.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(v4bVar.a).sendRequest(caeVar, new pc8((Object) v4bVar, (Object) h, (Object) tL_starGiftUnique, (byte) 19));
                break;
            default:
                f21.w(v4bVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}

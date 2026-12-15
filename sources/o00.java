// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o00 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cyb c;

    public o00(cyb cybVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = cybVar;
    }

    @Override // d6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                p00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = oj7.s1(ilc.t0).P2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            bm.g(str);
        } else {
            wna.B0(context, null, str, false, str).show();
        }
    }
}

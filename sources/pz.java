// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pz extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ atb c;

    public pz(atb atbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = atbVar;
    }

    @Override // d6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                qz.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = fg7.s1(dgc.t0).N2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            gl.g(str);
        } else {
            jja.B0(context, null, str, false, str).show();
        }
    }
}

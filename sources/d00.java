// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d00 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wqb c;

    public d00(wqb wqbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = wqbVar;
    }

    @Override // d6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                e00.c1(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = ye7.t1(aec.t0).N2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            hm.g(str);
        } else {
            dha.H0(context, null, str, false, str).show();
        }
    }
}

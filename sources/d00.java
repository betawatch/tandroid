// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d00 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ hvb c;

    public d00(hvb hvbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = hvbVar;
    }

    @Override // d6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                e00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = kh7.s1(nic.t0).P2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            pl.g(str);
        } else {
            fla.B0(context, null, str, false, str).show();
        }
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n00 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ewb c;

    public n00(ewb ewbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = ewbVar;
    }

    @Override // d6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                o00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = li7.s1(djc.t0).P2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            am.g(str);
        } else {
            gma.B0(context, null, str, false, str).show();
        }
    }
}

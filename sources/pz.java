// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pz extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ysb c;

    public pz(ysb ysbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = ysbVar;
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
        String str = fg7.s1(bgc.t0).N2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            gl.g(str);
        } else {
            ija.B0(context, null, str, false, str).show();
        }
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class d00 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ stb c;

    public d00(stb stbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = stbVar;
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
        String str = ah7.s1(ygc.t0).P2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            pl.g(str);
        } else {
            zja.B0(context, null, str, false, str).show();
        }
    }
}

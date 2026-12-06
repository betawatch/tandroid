// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i00 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ nvb c;

    public i00(nvb nvbVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = nvbVar;
    }

    @Override // d6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                j00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = qh7.s1(uic.t0).P2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            ul.g(str);
        } else {
            qla.B0(context, null, str, false, str).show();
        }
    }
}

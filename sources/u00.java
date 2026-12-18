// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u00 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ f6c c;

    public u00(f6c f6cVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = f6cVar;
    }

    @Override // d6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                v00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = ep7.s1(ztc.w0).S2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            cm.g(str);
        } else {
            tva.B0(context, null, str, false, str).show();
        }
    }
}

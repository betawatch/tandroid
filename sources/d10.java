// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d10 extends c6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wie c;

    public d10(wie wieVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = wieVar;
    }

    @Override // c6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                e10.X0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = gj7.w1(b6f.w0).S2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            nm.g(str);
        } else {
            rma.C0(context, null, str, false, str).show();
        }
    }
}

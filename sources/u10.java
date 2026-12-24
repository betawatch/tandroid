// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u10 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ h8c c;

    public u10(h8c h8cVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = h8cVar;
    }

    @Override // d6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                v10.X0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = pq7.v1(hwc.w0).S2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            cn.g(str);
        } else {
            jxa.C0(context, null, str, false, str).show();
        }
    }
}

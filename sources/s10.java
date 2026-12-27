// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s10 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ krd c;

    public s10(krd krdVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = krdVar;
    }

    @Override // d6
    public final void b(int i) {
        Context context = this.b;
        TL_stars.StarGift starGift = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                t10.X0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = kq7.w1(mfe.w0).S2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            an.g(str);
        } else {
            bxa.C0(context, null, str, false, str).show();
        }
    }
}

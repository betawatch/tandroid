// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s10 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bqd c;

    public s10(bqd bqdVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = bqdVar;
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
        String str = wp7.w1(aee.w0).S2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            an.g(str);
        } else {
            bwa.C0(context, null, str, false, str).show();
        }
    }
}

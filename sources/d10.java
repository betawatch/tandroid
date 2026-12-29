// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d10 extends c6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ule c;

    public d10(ule uleVar, Context context, TL_stars.StarGift starGift) {
        this.a = starGift;
        this.b = context;
        this.c = uleVar;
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
        String str = mk7.w1(t9f.w0).S2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            nm.g(str);
        } else {
            noa.C0(context, null, str, false, str).show();
        }
    }
}

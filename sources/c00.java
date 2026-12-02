// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class c00 extends d6 {
    public final /* synthetic */ TL_stars.StarGift a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ stb c;

    public c00(stb stbVar, Context context, TL_stars.StarGift starGift) {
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
                d00.W0(this.c, context, starGift);
                return;
            }
            return;
        }
        String str = zg7.s1(ygc.t0).N2 + "/auction/" + starGift.auction_slug;
        if (i == 3) {
            ol.g(str);
        } else {
            zja.B0(context, null, str, false, str).show();
        }
    }
}

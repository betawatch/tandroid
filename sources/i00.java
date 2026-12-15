// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cyb c;
    public final /* synthetic */ TL_stars.StarGift d;

    public /* synthetic */ i00(Context context, cyb cybVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = cybVar;
        this.d = starGift;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                p00.W0(this.c, this.b, this.d);
                break;
            default:
                p00.W0(this.c, this.b, this.d);
                break;
        }
    }
}

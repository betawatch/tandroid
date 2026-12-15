// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y6b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ s1b(y6b y6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = y6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        y6b y6bVar = this.b;
        switch (b) {
            case 0:
                if (y6bVar instanceof am9) {
                    ((am9) y6bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (y6bVar instanceof am9) {
                    ((am9) y6bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

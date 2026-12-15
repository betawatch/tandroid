// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w6b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ q1b(w6b w6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = w6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        w6b w6bVar = this.b;
        switch (b) {
            case 0:
                if (w6bVar instanceof yl9) {
                    ((yl9) w6bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (w6bVar instanceof yl9) {
                    ((yl9) w6bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

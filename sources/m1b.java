// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s6b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ m1b(s6b s6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = s6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        s6b s6bVar = this.b;
        switch (b) {
            case 0:
                if (s6bVar instanceof ul9) {
                    ((ul9) s6bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (s6bVar instanceof ul9) {
                    ((ul9) s6bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

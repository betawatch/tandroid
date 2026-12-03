// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ pxa(u2b u2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = u2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        u2b u2bVar = this.b;
        switch (b) {
            case 0:
                if (u2bVar instanceof pi9) {
                    ((pi9) u2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (u2bVar instanceof pi9) {
                    ((pi9) u2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

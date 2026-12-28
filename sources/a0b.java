// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class a0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g5b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ a0b(g5b g5bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = g5bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        g5b g5bVar = this.b;
        switch (b) {
            case 0:
                if (g5bVar instanceof dl9) {
                    ((dl9) g5bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (g5bVar instanceof dl9) {
                    ((dl9) g5bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

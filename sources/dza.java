// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g4b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ dza(g4b g4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = g4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        g4b g4bVar = this.b;
        switch (b) {
            case 0:
                if (g4bVar instanceof vj9) {
                    ((vj9) g4bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (g4bVar instanceof vj9) {
                    ((vj9) g4bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

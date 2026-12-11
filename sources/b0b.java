// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g5b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ b0b(g5b g5bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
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
                if (g5bVar instanceof sk9) {
                    ((sk9) g5bVar).r(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (g5bVar instanceof sk9) {
                    ((sk9) g5bVar).r(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

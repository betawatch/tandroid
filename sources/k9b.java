// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ k9b(seb sebVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = sebVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                if (sebVar instanceof ys9) {
                    ((ys9) sebVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (sebVar instanceof ys9) {
                    ((ys9) sebVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

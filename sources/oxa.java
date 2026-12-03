// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t2b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ oxa(t2b t2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = t2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        t2b t2bVar = this.b;
        switch (b) {
            case 0:
                if (t2bVar instanceof oi9) {
                    ((oi9) t2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (t2bVar instanceof oi9) {
                    ((oi9) t2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

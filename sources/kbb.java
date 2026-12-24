// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qgb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ kbb(qgb qgbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = qgbVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        qgb qgbVar = this.b;
        switch (b) {
            case 0:
                if (qgbVar instanceof pu9) {
                    ((pu9) qgbVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (qgbVar instanceof pu9) {
                    ((pu9) qgbVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

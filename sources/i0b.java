// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k5b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ i0b(k5b k5bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = k5bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        k5b k5bVar = this.b;
        switch (b) {
            case 0:
                if (k5bVar instanceof al9) {
                    ((al9) k5bVar).t(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (k5bVar instanceof al9) {
                    ((al9) k5bVar).t(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

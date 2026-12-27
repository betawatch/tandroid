// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kgb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ bbb(kgb kgbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = kgbVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        kgb kgbVar = this.b;
        switch (b) {
            case 0:
                if (kgbVar instanceof ju9) {
                    ((ju9) kgbVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (kgbVar instanceof ju9) {
                    ((ju9) kgbVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

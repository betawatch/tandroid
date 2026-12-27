// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ cab(lfb lfbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = lfbVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        lfb lfbVar = this.b;
        switch (b) {
            case 0:
                if (lfbVar instanceof kt9) {
                    ((kt9) lfbVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (lfbVar instanceof kt9) {
                    ((kt9) lfbVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

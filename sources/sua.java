// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ sua(wza wzaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                if (wzaVar instanceof yf9) {
                    ((yf9) wzaVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (wzaVar instanceof yf9) {
                    ((yf9) wzaVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

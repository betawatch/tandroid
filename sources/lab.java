// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class lab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ lab(rfb rfbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = rfbVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                if (rfbVar instanceof ot9) {
                    ((ot9) rfbVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (rfbVar instanceof ot9) {
                    ((ot9) rfbVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ pxa(u2b u2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = u2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        u2b u2bVar = this.b;
        switch (b) {
            case 0:
                if (u2bVar instanceof pi9) {
                    ((pi9) u2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (u2bVar instanceof pi9) {
                    ((pi9) u2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

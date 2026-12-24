// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ n3b(s8b s8bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = s8bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                if (s8bVar instanceof wn9) {
                    ((wn9) s8bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (s8bVar instanceof wn9) {
                    ((wn9) s8bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

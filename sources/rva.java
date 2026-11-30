// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w0b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ rva(w0b w0bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = w0bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        w0b w0bVar = this.b;
        switch (b) {
            case 0:
                if (w0bVar instanceof vg9) {
                    ((vg9) w0bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (w0bVar instanceof vg9) {
                    ((vg9) w0bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

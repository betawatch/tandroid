// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v6b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ p1b(v6b v6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        v6b v6bVar = this.b;
        switch (b) {
            case 0:
                if (v6bVar instanceof xl9) {
                    ((xl9) v6bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (v6bVar instanceof xl9) {
                    ((xl9) v6bVar).s(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

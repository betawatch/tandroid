// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oza b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ jua(oza ozaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = ozaVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        oza ozaVar = this.b;
        switch (b) {
            case 0:
                if (ozaVar instanceof of9) {
                    ((of9) ozaVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (ozaVar instanceof of9) {
                    ((of9) ozaVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ mza(p4b p4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                if (p4bVar instanceof gk9) {
                    ((gk9) p4bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (p4bVar instanceof gk9) {
                    ((gk9) p4bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}

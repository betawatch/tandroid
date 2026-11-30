// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh1 implements igc {
    public final /* synthetic */ yh1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ bh1(yh1 yh1Var, int i, View view) {
        this.a = yh1Var;
        this.b = i;
        this.c = view;
    }

    @Override // igc
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        yh1 yh1Var = this.a;
        int i = yh1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            yh1Var.n = l.longValue();
            yh1Var.g1(true);
        } else if (i2 == yh1Var.d0) {
            yh1Var.x = l.longValue();
            yh1Var.h1();
        } else if (i2 == yh1Var.g0) {
            if (l.longValue() == 0) {
                yh1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = ef7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                yh1Var.E = p0;
                yh1Var.s = -1;
                yh1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                yh1Var.E = tL_emojiStatus;
            }
            yh1Var.h1();
        }
        yh1Var.d1(true);
        ((mh1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        yh1Var.f1(true);
    }
}

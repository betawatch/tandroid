// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki1 implements blc {
    public final /* synthetic */ hj1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ ki1(hj1 hj1Var, int i, View view) {
        this.a = hj1Var;
        this.b = i;
        this.c = view;
    }

    @Override // blc
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        hj1 hj1Var = this.a;
        int i = hj1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            hj1Var.n = l.longValue();
            hj1Var.h1(true);
        } else if (i2 == hj1Var.d0) {
            hj1Var.x = l.longValue();
            hj1Var.i1();
        } else if (i2 == hj1Var.g0) {
            if (l.longValue() == 0) {
                hj1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = xi7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                hj1Var.E = p0;
                hj1Var.s = -1;
                hj1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                hj1Var.E = tL_emojiStatus;
            }
            hj1Var.i1();
        }
        hj1Var.e1(true);
        ((vi1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        hj1Var.g1(true);
    }
}

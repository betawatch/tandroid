// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh1 implements qhc {
    public final /* synthetic */ ki1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ nh1(ki1 ki1Var, int i, View view) {
        this.a = ki1Var;
        this.b = i;
        this.c = view;
    }

    @Override // qhc
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        ki1 ki1Var = this.a;
        int i = ki1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            ki1Var.n = l.longValue();
            ki1Var.h1(true);
        } else if (i2 == ki1Var.d0) {
            ki1Var.x = l.longValue();
            ki1Var.i1();
        } else if (i2 == ki1Var.g0) {
            if (l.longValue() == 0) {
                ki1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = fg7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                ki1Var.E = p0;
                ki1Var.s = -1;
                ki1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                ki1Var.E = tL_emojiStatus;
            }
            ki1Var.i1();
        }
        ki1Var.e1(true);
        ((yh1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        ki1Var.g1(true);
    }
}

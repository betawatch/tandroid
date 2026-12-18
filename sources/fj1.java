// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj1 implements tvc {
    public final /* synthetic */ ck1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ fj1(ck1 ck1Var, int i, View view) {
        this.a = ck1Var;
        this.b = i;
        this.c = view;
    }

    @Override // tvc
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        ck1 ck1Var = this.a;
        int i = ck1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            ck1Var.n = l.longValue();
            ck1Var.p1(true);
        } else if (i2 == ck1Var.g0) {
            ck1Var.x = l.longValue();
            ck1Var.q1();
        } else if (i2 == ck1Var.j0) {
            if (l.longValue() == 0) {
                ck1Var.H = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = ep7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                ck1Var.H = p0;
                ck1Var.s = -1;
                ck1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                ck1Var.H = tL_emojiStatus;
            }
            ck1Var.q1();
        }
        ck1Var.m1(true);
        ((qj1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        ck1Var.o1(true);
    }
}

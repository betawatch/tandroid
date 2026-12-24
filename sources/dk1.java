// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk1 implements fyc {
    public final /* synthetic */ al1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ dk1(al1 al1Var, int i, View view) {
        this.a = al1Var;
        this.b = i;
        this.c = view;
    }

    @Override // fyc
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        al1 al1Var = this.a;
        int i = al1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            al1Var.n = l.longValue();
            al1Var.p1(true);
        } else if (i2 == al1Var.g0) {
            al1Var.x = l.longValue();
            al1Var.q1();
        } else if (i2 == al1Var.j0) {
            if (l.longValue() == 0) {
                al1Var.H = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = pq7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                al1Var.H = p0;
                al1Var.s = -1;
                al1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                al1Var.H = tL_emojiStatus;
            }
            al1Var.q1();
        }
        al1Var.m1(true);
        ((ok1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        al1Var.o1(true);
    }
}

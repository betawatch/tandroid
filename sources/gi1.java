// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi1 implements hkc {
    public final /* synthetic */ dj1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ gi1(dj1 dj1Var, int i, View view) {
        this.a = dj1Var;
        this.b = i;
        this.c = view;
    }

    @Override // hkc
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        dj1 dj1Var = this.a;
        int i = dj1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            dj1Var.n = l.longValue();
            dj1Var.h1(true);
        } else if (i2 == dj1Var.d0) {
            dj1Var.x = l.longValue();
            dj1Var.i1();
        } else if (i2 == dj1Var.g0) {
            if (l.longValue() == 0) {
                dj1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = qh7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                dj1Var.E = p0;
                dj1Var.s = -1;
                dj1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                dj1Var.E = tL_emojiStatus;
            }
            dj1Var.i1();
        }
        dj1Var.e1(true);
        ((ri1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        dj1Var.g1(true);
    }
}

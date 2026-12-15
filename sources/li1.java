// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li1 implements xmc {
    public final /* synthetic */ ij1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ li1(ij1 ij1Var, int i, View view) {
        this.a = ij1Var;
        this.b = i;
        this.c = view;
    }

    @Override // xmc
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        ij1 ij1Var = this.a;
        int i = ij1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            ij1Var.n = l.longValue();
            ij1Var.i1(true);
        } else if (i2 == ij1Var.d0) {
            ij1Var.x = l.longValue();
            ij1Var.j1();
        } else if (i2 == ij1Var.g0) {
            if (l.longValue() == 0) {
                ij1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = oj7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                ij1Var.E = p0;
                ij1Var.s = -1;
                ij1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                ij1Var.E = tL_emojiStatus;
            }
            ij1Var.j1();
        }
        ij1Var.f1(true);
        ((wi1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        ij1Var.h1(true);
    }
}

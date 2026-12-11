// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii1 implements skc {
    public final /* synthetic */ fj1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ ii1(fj1 fj1Var, int i, View view) {
        this.a = fj1Var;
        this.b = i;
        this.c = view;
    }

    @Override // skc
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        fj1 fj1Var = this.a;
        int i = fj1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            fj1Var.n = l.longValue();
            fj1Var.i1(true);
        } else if (i2 == fj1Var.d0) {
            fj1Var.x = l.longValue();
            fj1Var.j1();
        } else if (i2 == fj1Var.g0) {
            if (l.longValue() == 0) {
                fj1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = li7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                fj1Var.E = p0;
                fj1Var.s = -1;
                fj1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                fj1Var.E = tL_emojiStatus;
            }
            fj1Var.j1();
        }
        fj1Var.f1(true);
        ((ti1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        fj1Var.h1(true);
    }
}

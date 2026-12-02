// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai1 implements lic {
    public final /* synthetic */ xi1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ ai1(xi1 xi1Var, int i, View view) {
        this.a = xi1Var;
        this.b = i;
        this.c = view;
    }

    @Override // lic
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        xi1 xi1Var = this.a;
        int i = xi1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            xi1Var.n = l.longValue();
            xi1Var.h1(true);
        } else if (i2 == xi1Var.d0) {
            xi1Var.x = l.longValue();
            xi1Var.i1();
        } else if (i2 == xi1Var.g0) {
            if (l.longValue() == 0) {
                xi1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = zg7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                xi1Var.E = p0;
                xi1Var.s = -1;
                xi1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                xi1Var.E = tL_emojiStatus;
            }
            xi1Var.i1();
        }
        xi1Var.e1(true);
        ((li1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        xi1Var.g1(true);
    }
}

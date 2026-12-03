// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r05 extends kaa {
    public final /* synthetic */ g15 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r05(g15 g15Var, Context context, int i, TL_stars.StarGift starGift, long j, m05 m05Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, m05Var, z, z2);
        this.q2 = g15Var;
    }

    @Override // kaa
    public final b41 U0() {
        g15 g15Var = this.q2;
        return new b41(g15Var.c, g15Var.H0);
    }
}

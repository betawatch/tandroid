// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class l35 extends xfa {
    public final /* synthetic */ a45 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l35(a45 a45Var, Context context, int i, TL_stars.StarGift starGift, long j, g35 g35Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, g35Var, z, z2);
        this.q2 = a45Var;
    }

    @Override // xfa
    public final j41 V0() {
        a45 a45Var = this.q2;
        return new j41(a45Var.c, a45Var.H0);
    }
}

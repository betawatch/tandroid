// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b15 extends tba {
    public final /* synthetic */ q15 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b15(q15 q15Var, Context context, int i, TL_stars.StarGift starGift, long j, w05 w05Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, w05Var, z, z2);
        this.q2 = q15Var;
    }

    @Override // tba
    public final c41 U0() {
        q15 q15Var = this.q2;
        return new c41(q15Var.c, q15Var.H0);
    }
}

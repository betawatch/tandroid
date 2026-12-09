// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l25 extends yca {
    public final /* synthetic */ a35 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l25(a35 a35Var, Context context, int i, TL_stars.StarGift starGift, long j, g25 g25Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, g25Var, z, z2);
        this.q2 = a35Var;
    }

    @Override // yca
    public final m41 U0() {
        a35 a35Var = this.q2;
        return new m41(a35Var.c, a35Var.H0);
    }
}

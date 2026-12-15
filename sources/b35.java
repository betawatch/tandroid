// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b35 extends zda {
    public final /* synthetic */ q35 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b35(q35 q35Var, Context context, int i, TL_stars.StarGift starGift, long j, w25 w25Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, w25Var, z, z2);
        this.q2 = q35Var;
    }

    @Override // zda
    public final m41 U0() {
        q35 q35Var = this.q2;
        return new m41(q35Var.c, q35Var.H0);
    }
}

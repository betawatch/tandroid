// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h85 extends fma {
    public final /* synthetic */ w85 t2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h85(w85 w85Var, Context context, int i, TL_stars.StarGift starGift, long j, c85 c85Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, c85Var, z, z2);
        this.t2 = w85Var;
    }

    @Override // fma
    public final w51 V0() {
        w85 w85Var = this.t2;
        return new w51(w85Var.c, w85Var.K0);
    }
}

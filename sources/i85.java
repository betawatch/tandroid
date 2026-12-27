// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i85 extends fna {
    public final /* synthetic */ x85 t2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i85(x85 x85Var, Context context, int i, TL_stars.StarGift starGift, long j, d85 d85Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, d85Var, z, z2);
        this.t2 = x85Var;
    }

    @Override // fna
    public final x51 V0() {
        x85 x85Var = this.t2;
        return new x51(x85Var.c, x85Var.K0);
    }
}

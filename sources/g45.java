// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g45 extends dda {
    public final /* synthetic */ w45 t2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g45(w45 w45Var, Context context, int i, TL_stars.StarGift starGift, long j, b45 b45Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, b45Var, z, z2);
        this.t2 = w45Var;
    }

    @Override // dda
    public final u41 V0() {
        w45 w45Var = this.t2;
        return new u41(w45Var.c, w45Var.K0);
    }
}

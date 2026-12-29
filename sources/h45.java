// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h45 extends xea {
    public final /* synthetic */ x45 t2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h45(x45 x45Var, Context context, int i, TL_stars.StarGift starGift, long j, c45 c45Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, c45Var, z, z2);
        this.t2 = x45Var;
    }

    @Override // xea
    public final v41 V0() {
        x45 x45Var = this.t2;
        return new v41(x45Var.c, x45Var.K0);
    }
}

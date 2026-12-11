// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l25 extends rca {
    public final /* synthetic */ a35 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l25(a35 a35Var, Context context, int i, TL_stars.StarGift starGift, long j, g25 g25Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, g25Var, z, z2);
        this.q2 = a35Var;
    }

    @Override // rca
    public final m41 U0() {
        a35 a35Var = this.q2;
        return new m41(a35Var.c, a35Var.H0);
    }
}

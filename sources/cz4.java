// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cz4 extends s7a {
    public final /* synthetic */ rz4 u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz4(rz4 rz4Var, Context context, int i, TL_stars.StarGift starGift, long j, xy4 xy4Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, xy4Var, z, z2);
        this.u2 = rz4Var;
    }

    @Override // s7a
    public final d41 a1() {
        rz4 rz4Var = this.u2;
        return new d41(rz4Var.c, rz4Var.J0);
    }
}

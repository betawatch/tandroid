// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d35 extends bea {
    public final /* synthetic */ s35 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d35(s35 s35Var, Context context, int i, TL_stars.StarGift starGift, long j, y25 y25Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, y25Var, z, z2);
        this.q2 = s35Var;
    }

    @Override // bea
    public final m41 U0() {
        s35 s35Var = this.q2;
        return new m41(s35Var.c, s35Var.H0);
    }
}

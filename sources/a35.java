// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a35 extends yda {
    public final /* synthetic */ p35 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a35(p35 p35Var, Context context, int i, TL_stars.StarGift starGift, long j, v25 v25Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, v25Var, z, z2);
        this.q2 = p35Var;
    }

    @Override // yda
    public final m41 U0() {
        p35 p35Var = this.q2;
        return new m41(p35Var.c, p35Var.H0);
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h15 extends eca {
    public final /* synthetic */ w15 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h15(w15 w15Var, Context context, int i, TL_stars.StarGift starGift, long j, c15 c15Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, c15Var, z, z2);
        this.q2 = w15Var;
    }

    @Override // eca
    public final h41 U0() {
        w15 w15Var = this.q2;
        return new h41(w15Var.c, w15Var.H0);
    }
}

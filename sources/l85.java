// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l85 extends nma {
    public final /* synthetic */ b95 t2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l85(b95 b95Var, Context context, int i, TL_stars.StarGift starGift, long j, g85 g85Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, g85Var, z, z2);
        this.t2 = b95Var;
    }

    @Override // nma
    public final b61 V0() {
        b95 b95Var = this.t2;
        return new b61(b95Var.c, b95Var.K0);
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n85 extends nna {
    public final /* synthetic */ c95 t2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n85(c95 c95Var, Context context, int i, TL_stars.StarGift starGift, long j, i85 i85Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, i85Var, z, z2);
        this.t2 = c95Var;
    }

    @Override // nna
    public final d61 V0() {
        c95 c95Var = this.t2;
        return new d61(c95Var.c, c95Var.K0);
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f75 extends wla {
    public final /* synthetic */ u75 t2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f75(u75 u75Var, Context context, int i, TL_stars.StarGift starGift, long j, a75 a75Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, a75Var, z, z2);
        this.t2 = u75Var;
    }

    @Override // wla
    public final d51 U0() {
        u75 u75Var = this.t2;
        return new d51(u75Var.c, u75Var.K0);
    }
}

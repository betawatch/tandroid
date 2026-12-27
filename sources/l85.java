// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l85 extends geb {
    public final /* synthetic */ byte F3 = 1;
    public final /* synthetic */ e11 G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l85(x85 x85Var, Context context, int i, long j, krd krdVar) {
        super(context, i, j, krdVar, null);
        this.G3 = x85Var;
    }

    @Override // d01
    public final int I() {
        switch (this.F3) {
            case 1:
                return ((geb) this.G3).I();
            default:
                return super.I();
        }
    }

    @Override // geb, d01, si0
    public final x51 j() {
        switch (this.F3) {
            case 0:
                x85 x85Var = (x85) this.G3;
                return new x51(x85Var.c, x85Var.K0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l85(geb gebVar, Context context, int i, long j, krd krdVar, View view) {
        super(context, i, j, krdVar, view);
        this.G3 = gebVar;
    }
}

// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j45 extends c3b {
    public final /* synthetic */ byte F3 = 1;
    public final /* synthetic */ d01 G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j45(w45 w45Var, Context context, int i, long j, wie wieVar) {
        super(context, i, j, wieVar, null);
        this.G3 = w45Var;
    }

    @Override // dz0
    public final int J() {
        switch (this.F3) {
            case 1:
                return ((c3b) this.G3).J();
            default:
                return super.J();
        }
    }

    @Override // c3b, dz0, zh0
    public final u41 i() {
        switch (this.F3) {
            case 0:
                w45 w45Var = (w45) this.G3;
                return new u41(w45Var.c, w45Var.K0);
            default:
                return super.i();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j45(c3b c3bVar, Context context, int i, long j, wie wieVar, View view) {
        super(context, i, j, wieVar, view);
        this.G3 = c3bVar;
    }
}

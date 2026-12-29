// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k45 extends v4b {
    public final /* synthetic */ byte F3 = 1;
    public final /* synthetic */ d01 G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k45(x45 x45Var, Context context, int i, long j, ule uleVar) {
        super(context, i, j, uleVar, null);
        this.G3 = x45Var;
    }

    @Override // dz0
    public final int J() {
        switch (this.F3) {
            case 1:
                return ((v4b) this.G3).J();
            default:
                return super.J();
        }
    }

    @Override // v4b, dz0, zh0
    public final v41 i() {
        switch (this.F3) {
            case 0:
                x45 x45Var = (x45) this.G3;
                return new v41(x45Var.c, x45Var.K0);
            default:
                return super.i();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k45(v4b v4bVar, Context context, int i, long j, ule uleVar, View view) {
        super(context, i, j, uleVar, view);
        this.G3 = v4bVar;
    }
}

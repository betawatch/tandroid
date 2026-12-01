// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b05 extends wza {
    public final /* synthetic */ byte u3 = 0;
    public final /* synthetic */ zy0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b05(n05 n05Var, Context context, int i, long j, ysb ysbVar) {
        super(context, i, j, ysbVar, null);
        this.v3 = n05Var;
    }

    @Override // yx0
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((wza) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override // wza, yx0, kg0
    public final p31 j() {
        switch (this.u3) {
            case 0:
                n05 n05Var = (n05) this.v3;
                return new p31(n05Var.c, n05Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b05(wza wzaVar, Context context, int i, long j, ysb ysbVar, View view) {
        super(context, i, j, ysbVar, view);
        this.v3 = wzaVar;
    }
}

// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class a05 extends xza {
    public final /* synthetic */ byte u3 = 0;
    public final /* synthetic */ zy0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a05(m05 m05Var, Context context, int i, long j, atb atbVar) {
        super(context, i, j, atbVar, null);
        this.v3 = m05Var;
    }

    @Override // yx0
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((xza) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override // xza, yx0, kg0
    public final p31 j() {
        switch (this.u3) {
            case 0:
                m05 m05Var = (m05) this.v3;
                return new p31(m05Var.c, m05Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a05(xza xzaVar, Context context, int i, long j, atb atbVar, View view) {
        super(context, i, j, atbVar, view);
        this.v3 = xzaVar;
    }
}

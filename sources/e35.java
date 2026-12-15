// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e35 extends t4b {
    public final /* synthetic */ wz0 A3;
    public final /* synthetic */ byte z3 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e35(q35 q35Var, Context context, int i, long j, ayb aybVar) {
        super(context, i, j, aybVar, null);
        this.A3 = q35Var;
    }

    @Override // vy0
    public final int K() {
        switch (this.z3) {
            case 1:
                return ((t4b) this.A3).K();
            default:
                return super.K();
        }
    }

    @Override // t4b, vy0, jh0
    public final m41 j() {
        switch (this.z3) {
            case 0:
                q35 q35Var = (q35) this.A3;
                return new m41(q35Var.c, q35Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e35(t4b t4bVar, Context context, int i, long j, ayb aybVar, View view) {
        super(context, i, j, aybVar, view);
        this.A3 = t4bVar;
    }
}

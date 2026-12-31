// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r15 extends zxa {
    public final /* synthetic */ byte F3 = 0;
    public final /* synthetic */ sz0 G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r15(d25 d25Var, Context context, int i, long j, wue wueVar) {
        super(context, i, j, wueVar, null);
        this.G3 = d25Var;
    }

    @Override // sy0
    public final int I() {
        switch (this.F3) {
            case 1:
                return ((zxa) this.G3).I();
            default:
                return super.I();
        }
    }

    @Override // zxa, sy0, th0
    public final j41 j() {
        switch (this.F3) {
            case 0:
                d25 d25Var = (d25) this.G3;
                return new j41(d25Var.c, d25Var.K0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r15(zxa zxaVar, Context context, int i, long j, wue wueVar, View view) {
        super(context, i, j, wueVar, view);
        this.G3 = zxaVar;
    }
}

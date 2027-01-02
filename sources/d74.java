// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class d74 extends jgf {
    public final /* synthetic */ byte T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d74(a89 a89Var, Context context, int i, int i2, boolean z, qjf qjfVar, ave aveVar, byte b) {
        super(a89Var, context, i, i2, z, qjfVar, aveVar);
        this.T = b;
    }

    @Override // jgf, z79
    public final boolean D(z89 z89Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(z89Var);
        }
    }

    @Override // jgf
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == eve.c5) {
                    return -15921907;
                }
                return eve.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}

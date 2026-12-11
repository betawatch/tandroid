// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class om6 extends pk6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ hva f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om6(qm6 qm6Var, Context context, byte b) {
        super(qm6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = qm6Var;
                super(qm6Var.v0, context);
                break;
            default:
                this.f = qm6Var;
                break;
        }
    }

    @Override // pk6
    public final boolean a() {
        byte b = this.e;
        hva hvaVar = this.f;
        switch (b) {
            case 0:
                return ((qm6) hvaVar).l0;
            case 1:
                return ((qm6) hvaVar).l0;
            default:
                return ((ol6) hvaVar).N;
        }
    }

    @Override // pk6
    public final boolean b() {
        byte b = this.e;
        hva hvaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    qm6 qm6Var = (qm6) hvaVar;
                    if (qm6Var.b0 <= 0 || qm6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                qm6 qm6Var2 = (qm6) hvaVar;
                if (isClickable() && getVisibility() == 0 && !qm6Var2.g0) {
                    om6 om6Var = qm6Var2.w;
                    if ((om6Var == null || om6Var.getVisibility() == 8) && !qm6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    ol6 ol6Var = (ol6) hvaVar;
                    if (ol6Var.Q <= 0 || ol6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om6(ol6 ol6Var, Context context) {
        super(ol6Var.b0, context);
        this.e = (byte) 2;
        this.f = ol6Var;
    }
}

// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class du6 extends bs6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ p5b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du6(fu6 fu6Var, Context context, byte b) {
        super(fu6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = fu6Var;
                super(fu6Var.y0, context);
                break;
            default:
                this.f = fu6Var;
                break;
        }
    }

    @Override // bs6
    public final boolean a() {
        byte b = this.e;
        p5b p5bVar = this.f;
        switch (b) {
            case 0:
                return ((fu6) p5bVar).o0;
            case 1:
                return ((fu6) p5bVar).o0;
            default:
                return ((ct6) p5bVar).Q;
        }
    }

    @Override // bs6
    public final boolean b() {
        byte b = this.e;
        p5b p5bVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    fu6 fu6Var = (fu6) p5bVar;
                    if (fu6Var.e0 <= 0 || fu6Var.a0 == null) {
                        break;
                    }
                }
                break;
            case 1:
                fu6 fu6Var2 = (fu6) p5bVar;
                if (isClickable() && getVisibility() == 0 && !fu6Var2.j0) {
                    du6 du6Var = fu6Var2.w;
                    if ((du6Var == null || du6Var.getVisibility() == 8) && !fu6Var2.o0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    ct6 ct6Var = (ct6) p5bVar;
                    if (ct6Var.T <= 0 || ct6Var.R == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du6(ct6 ct6Var, Context context) {
        super(ct6Var.e0, context);
        this.e = (byte) 2;
        this.f = ct6Var;
    }
}

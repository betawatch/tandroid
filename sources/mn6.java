// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mn6 extends nl6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ swa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn6(on6 on6Var, Context context, byte b) {
        super(on6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = on6Var;
                super(on6Var.v0, context);
                break;
            default:
                this.f = on6Var;
                break;
        }
    }

    @Override // nl6
    public final boolean a() {
        byte b = this.e;
        swa swaVar = this.f;
        switch (b) {
            case 0:
                return ((on6) swaVar).l0;
            case 1:
                return ((on6) swaVar).l0;
            default:
                return ((mm6) swaVar).N;
        }
    }

    @Override // nl6
    public final boolean b() {
        byte b = this.e;
        swa swaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    on6 on6Var = (on6) swaVar;
                    if (on6Var.b0 <= 0 || on6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                on6 on6Var2 = (on6) swaVar;
                if (isClickable() && getVisibility() == 0 && !on6Var2.g0) {
                    mn6 mn6Var = on6Var2.w;
                    if ((mn6Var == null || mn6Var.getVisibility() == 8) && !on6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    mm6 mm6Var = (mm6) swaVar;
                    if (mm6Var.Q <= 0 || mm6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn6(mm6 mm6Var, Context context) {
        super(mm6Var.b0, context);
        this.e = (byte) 2;
        this.f = mm6Var;
    }
}

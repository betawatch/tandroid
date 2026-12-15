// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pn6 extends ql6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ vwa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn6(rn6 rn6Var, Context context, byte b) {
        super(rn6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = rn6Var;
                super(rn6Var.v0, context);
                break;
            default:
                this.f = rn6Var;
                break;
        }
    }

    @Override // ql6
    public final boolean a() {
        byte b = this.e;
        vwa vwaVar = this.f;
        switch (b) {
            case 0:
                return ((rn6) vwaVar).l0;
            case 1:
                return ((rn6) vwaVar).l0;
            default:
                return ((pm6) vwaVar).N;
        }
    }

    @Override // ql6
    public final boolean b() {
        byte b = this.e;
        vwa vwaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    rn6 rn6Var = (rn6) vwaVar;
                    if (rn6Var.b0 <= 0 || rn6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                rn6 rn6Var2 = (rn6) vwaVar;
                if (isClickable() && getVisibility() == 0 && !rn6Var2.g0) {
                    pn6 pn6Var = rn6Var2.w;
                    if ((pn6Var == null || pn6Var.getVisibility() == 8) && !rn6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    pm6 pm6Var = (pm6) vwaVar;
                    if (pm6Var.Q <= 0 || pm6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn6(pm6 pm6Var, Context context) {
        super(pm6Var.b0, context);
        this.e = (byte) 2;
        this.f = pm6Var;
    }
}

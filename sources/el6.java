// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class el6 extends gj6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ hua f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el6(gl6 gl6Var, Context context, byte b) {
        super(gl6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = gl6Var;
                super(gl6Var.v0, context);
                break;
            default:
                this.f = gl6Var;
                break;
        }
    }

    @Override // gj6
    public final boolean a() {
        byte b = this.e;
        hua huaVar = this.f;
        switch (b) {
            case 0:
                return ((gl6) huaVar).l0;
            case 1:
                return ((gl6) huaVar).l0;
            default:
                return ((fk6) huaVar).N;
        }
    }

    @Override // gj6
    public final boolean b() {
        byte b = this.e;
        hua huaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    gl6 gl6Var = (gl6) huaVar;
                    if (gl6Var.b0 <= 0 || gl6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                gl6 gl6Var2 = (gl6) huaVar;
                if (isClickable() && getVisibility() == 0 && !gl6Var2.g0) {
                    el6 el6Var = gl6Var2.w;
                    if ((el6Var == null || el6Var.getVisibility() == 8) && !gl6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    fk6 fk6Var = (fk6) huaVar;
                    if (fk6Var.Q <= 0 || fk6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el6(fk6 fk6Var, Context context) {
        super(fk6Var.b0, context);
        this.e = (byte) 2;
        this.f = fk6Var;
    }
}

// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class si6 extends tg6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ypa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si6(vi6 vi6Var, Context context, byte b) {
        super(vi6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = vi6Var;
                super(vi6Var.v0, context);
                break;
            default:
                this.f = vi6Var;
                break;
        }
    }

    @Override // tg6
    public final boolean a() {
        byte b = this.e;
        ypa ypaVar = this.f;
        switch (b) {
            case 0:
                return ((vi6) ypaVar).l0;
            case 1:
                return ((vi6) ypaVar).l0;
            default:
                return ((th6) ypaVar).N;
        }
    }

    @Override // tg6
    public final boolean b() {
        byte b = this.e;
        ypa ypaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    vi6 vi6Var = (vi6) ypaVar;
                    if (vi6Var.b0 <= 0 || vi6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                vi6 vi6Var2 = (vi6) ypaVar;
                if (isClickable() && getVisibility() == 0 && !vi6Var2.g0) {
                    si6 si6Var = vi6Var2.w;
                    if ((si6Var == null || si6Var.getVisibility() == 8) && !vi6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    th6 th6Var = (th6) ypaVar;
                    if (th6Var.Q <= 0 || th6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si6(th6 th6Var, Context context) {
        super(th6Var.b0, context);
        this.e = (byte) 2;
        this.f = th6Var;
    }
}

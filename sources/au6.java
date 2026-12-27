// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class au6 extends xr6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ h6b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au6(cu6 cu6Var, Context context, byte b) {
        super(cu6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = cu6Var;
                super(cu6Var.y0, context);
                break;
            default:
                this.f = cu6Var;
                break;
        }
    }

    @Override // xr6
    public final boolean a() {
        byte b = this.e;
        h6b h6bVar = this.f;
        switch (b) {
            case 0:
                return ((cu6) h6bVar).o0;
            case 1:
                return ((cu6) h6bVar).o0;
            default:
                return ((ys6) h6bVar).Q;
        }
    }

    @Override // xr6
    public final boolean b() {
        byte b = this.e;
        h6b h6bVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    cu6 cu6Var = (cu6) h6bVar;
                    if (cu6Var.e0 <= 0 || cu6Var.a0 == null) {
                        break;
                    }
                }
                break;
            case 1:
                cu6 cu6Var2 = (cu6) h6bVar;
                if (isClickable() && getVisibility() == 0 && !cu6Var2.j0) {
                    au6 au6Var = cu6Var2.w;
                    if ((au6Var == null || au6Var.getVisibility() == 8) && !cu6Var2.o0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    ys6 ys6Var = (ys6) h6bVar;
                    if (ys6Var.T <= 0 || ys6Var.R == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au6(ys6 ys6Var, Context context) {
        super(ys6Var.e0, context);
        this.e = (byte) 2;
        this.f = ys6Var;
    }
}

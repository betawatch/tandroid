// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nn6 extends ol6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ twa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn6(pn6 pn6Var, Context context, byte b) {
        super(pn6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = pn6Var;
                super(pn6Var.v0, context);
                break;
            default:
                this.f = pn6Var;
                break;
        }
    }

    @Override // ol6
    public final boolean a() {
        byte b = this.e;
        twa twaVar = this.f;
        switch (b) {
            case 0:
                return ((pn6) twaVar).l0;
            case 1:
                return ((pn6) twaVar).l0;
            default:
                return ((nm6) twaVar).N;
        }
    }

    @Override // ol6
    public final boolean b() {
        byte b = this.e;
        twa twaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    pn6 pn6Var = (pn6) twaVar;
                    if (pn6Var.b0 <= 0 || pn6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                pn6 pn6Var2 = (pn6) twaVar;
                if (isClickable() && getVisibility() == 0 && !pn6Var2.g0) {
                    nn6 nn6Var = pn6Var2.w;
                    if ((nn6Var == null || nn6Var.getVisibility() == 8) && !pn6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    nm6 nm6Var = (nm6) twaVar;
                    if (nm6Var.Q <= 0 || nm6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn6(nm6 nm6Var, Context context) {
        super(nm6Var.b0, context);
        this.e = (byte) 2;
        this.f = nm6Var;
    }
}

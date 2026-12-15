// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kn6 extends ll6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ pwa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn6(mn6 mn6Var, Context context, byte b) {
        super(mn6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = mn6Var;
                super(mn6Var.v0, context);
                break;
            default:
                this.f = mn6Var;
                break;
        }
    }

    @Override // ll6
    public final boolean a() {
        byte b = this.e;
        pwa pwaVar = this.f;
        switch (b) {
            case 0:
                return ((mn6) pwaVar).l0;
            case 1:
                return ((mn6) pwaVar).l0;
            default:
                return ((km6) pwaVar).N;
        }
    }

    @Override // ll6
    public final boolean b() {
        byte b = this.e;
        pwa pwaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    mn6 mn6Var = (mn6) pwaVar;
                    if (mn6Var.b0 <= 0 || mn6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                mn6 mn6Var2 = (mn6) pwaVar;
                if (isClickable() && getVisibility() == 0 && !mn6Var2.g0) {
                    kn6 kn6Var = mn6Var2.w;
                    if ((kn6Var == null || kn6Var.getVisibility() == 8) && !mn6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    km6 km6Var = (km6) pwaVar;
                    if (km6Var.Q <= 0 || km6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn6(km6 km6Var, Context context) {
        super(km6Var.b0, context);
        this.e = (byte) 2;
        this.f = km6Var;
    }
}

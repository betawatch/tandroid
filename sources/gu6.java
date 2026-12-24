// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gu6 extends es6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ o6b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu6(iu6 iu6Var, Context context, byte b) {
        super(iu6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = iu6Var;
                super(iu6Var.y0, context);
                break;
            default:
                this.f = iu6Var;
                break;
        }
    }

    @Override // es6
    public final boolean a() {
        byte b = this.e;
        o6b o6bVar = this.f;
        switch (b) {
            case 0:
                return ((iu6) o6bVar).o0;
            case 1:
                return ((iu6) o6bVar).o0;
            default:
                return ((ft6) o6bVar).Q;
        }
    }

    @Override // es6
    public final boolean b() {
        byte b = this.e;
        o6b o6bVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    iu6 iu6Var = (iu6) o6bVar;
                    if (iu6Var.e0 <= 0 || iu6Var.a0 == null) {
                        break;
                    }
                }
                break;
            case 1:
                iu6 iu6Var2 = (iu6) o6bVar;
                if (isClickable() && getVisibility() == 0 && !iu6Var2.j0) {
                    gu6 gu6Var = iu6Var2.w;
                    if ((gu6Var == null || gu6Var.getVisibility() == 8) && !iu6Var2.o0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    ft6 ft6Var = (ft6) o6bVar;
                    if (ft6Var.T <= 0 || ft6Var.R == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu6(ft6 ft6Var, Context context) {
        super(ft6Var.e0, context);
        this.e = (byte) 2;
        this.f = ft6Var;
    }
}

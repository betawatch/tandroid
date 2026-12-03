// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sk6 extends ui6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ usa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk6(uk6 uk6Var, Context context, byte b) {
        super(uk6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = uk6Var;
                super(uk6Var.v0, context);
                break;
            default:
                this.f = uk6Var;
                break;
        }
    }

    @Override // ui6
    public final boolean a() {
        byte b = this.e;
        usa usaVar = this.f;
        switch (b) {
            case 0:
                return ((uk6) usaVar).l0;
            case 1:
                return ((uk6) usaVar).l0;
            default:
                return ((tj6) usaVar).N;
        }
    }

    @Override // ui6
    public final boolean b() {
        byte b = this.e;
        usa usaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    uk6 uk6Var = (uk6) usaVar;
                    if (uk6Var.b0 <= 0 || uk6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                uk6 uk6Var2 = (uk6) usaVar;
                if (isClickable() && getVisibility() == 0 && !uk6Var2.g0) {
                    sk6 sk6Var = uk6Var2.w;
                    if ((sk6Var == null || sk6Var.getVisibility() == 8) && !uk6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    tj6 tj6Var = (tj6) usaVar;
                    if (tj6Var.Q <= 0 || tj6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk6(tj6 tj6Var, Context context) {
        super(tj6Var.b0, context);
        this.e = (byte) 2;
        this.f = tj6Var;
    }
}

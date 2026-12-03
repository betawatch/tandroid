// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class uk6 extends wi6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ vsa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk6(wk6 wk6Var, Context context, byte b) {
        super(wk6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = wk6Var;
                super(wk6Var.v0, context);
                break;
            default:
                this.f = wk6Var;
                break;
        }
    }

    @Override // wi6
    public final boolean a() {
        byte b = this.e;
        vsa vsaVar = this.f;
        switch (b) {
            case 0:
                return ((wk6) vsaVar).l0;
            case 1:
                return ((wk6) vsaVar).l0;
            default:
                return ((vj6) vsaVar).N;
        }
    }

    @Override // wi6
    public final boolean b() {
        byte b = this.e;
        vsa vsaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    wk6 wk6Var = (wk6) vsaVar;
                    if (wk6Var.b0 <= 0 || wk6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                wk6 wk6Var2 = (wk6) vsaVar;
                if (isClickable() && getVisibility() == 0 && !wk6Var2.g0) {
                    uk6 uk6Var = wk6Var2.w;
                    if ((uk6Var == null || uk6Var.getVisibility() == 8) && !wk6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    vj6 vj6Var = (vj6) vsaVar;
                    if (vj6Var.Q <= 0 || vj6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk6(vj6 vj6Var, Context context) {
        super(vj6Var.b0, context);
        this.e = (byte) 2;
        this.f = vj6Var;
    }
}

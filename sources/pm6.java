// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pm6 extends qk6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ nva f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm6(rm6 rm6Var, Context context, byte b) {
        super(rm6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = rm6Var;
                super(rm6Var.v0, context);
                break;
            default:
                this.f = rm6Var;
                break;
        }
    }

    @Override // qk6
    public final boolean a() {
        byte b = this.e;
        nva nvaVar = this.f;
        switch (b) {
            case 0:
                return ((rm6) nvaVar).l0;
            case 1:
                return ((rm6) nvaVar).l0;
            default:
                return ((pl6) nvaVar).N;
        }
    }

    @Override // qk6
    public final boolean b() {
        byte b = this.e;
        nva nvaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    rm6 rm6Var = (rm6) nvaVar;
                    if (rm6Var.b0 <= 0 || rm6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                rm6 rm6Var2 = (rm6) nvaVar;
                if (isClickable() && getVisibility() == 0 && !rm6Var2.g0) {
                    pm6 pm6Var = rm6Var2.w;
                    if ((pm6Var == null || pm6Var.getVisibility() == 8) && !rm6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    pl6 pl6Var = (pl6) nvaVar;
                    if (pl6Var.Q <= 0 || pl6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm6(pl6 pl6Var, Context context) {
        super(pl6Var.b0, context);
        this.e = (byte) 2;
        this.f = pl6Var;
    }
}

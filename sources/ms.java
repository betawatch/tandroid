// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ms extends g96 {
    public final /* synthetic */ byte I;

    public ms(xg1 xg1Var) {
        this.I = (byte) 2;
    }

    @Override // g96
    public final int V0(re9 re9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return pl.M(4000.0f);
            default:
                return super.V0(re9Var);
        }
    }

    @Override // g96, fe9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // fe9
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        switch (this.I) {
            case 2:
                i96 i96Var = new i96(recyclerView.getContext(), 0);
                i96Var.a = i;
                v0(i96Var);
                break;
            case 11:
                bi8 bi8Var = new bi8(recyclerView.getContext());
                bi8Var.a = i;
                v0(bi8Var);
                break;
            default:
                super.u0(recyclerView, re9Var, i);
                break;
        }
    }

    @Override // g96, fe9
    public final boolean x0() {
        switch (this.I) {
            case 0:
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 13:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
                return false;
            case 1:
            case 4:
            case 7:
            case 11:
            case 12:
            default:
                return super.x0();
            case 2:
            case 15:
            case 16:
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ ms(byte b) {
        this.I = b;
    }
}

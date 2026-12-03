// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ms extends w86 {
    public final /* synthetic */ byte I;

    public ms(yg1 yg1Var) {
        this.I = (byte) 2;
    }

    @Override // w86
    public final int V0(md9 md9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return pl.M(4000.0f);
            default:
                return super.V0(md9Var);
        }
    }

    @Override // w86, ad9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        switch (this.I) {
            case 2:
                y86 y86Var = new y86(recyclerView.getContext(), 0);
                y86Var.a = i;
                v0(y86Var);
                break;
            case 11:
                ug8 ug8Var = new ug8(recyclerView.getContext());
                ug8Var.a = i;
                v0(ug8Var);
                break;
            default:
                super.u0(recyclerView, md9Var, i);
                break;
        }
    }

    @Override // w86, ad9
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

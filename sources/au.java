// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class au extends di6 {
    public final /* synthetic */ byte I;

    public au(aj1 aj1Var) {
        this.I = (byte) 2;
    }

    @Override // di6
    public final int V0(sp9 sp9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return cn.M(4000.0f);
            default:
                return super.V0(sp9Var);
        }
    }

    @Override // di6, gp9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // gp9
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        switch (this.I) {
            case 2:
                fi6 fi6Var = new fi6(recyclerView.getContext(), 0);
                fi6Var.a = i;
                v0(fi6Var);
                break;
            case 11:
                ps8 ps8Var = new ps8(recyclerView.getContext());
                ps8Var.a = i;
                v0(ps8Var);
                break;
            default:
                super.u0(recyclerView, sp9Var, i);
                break;
        }
    }

    @Override // di6, gp9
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
    public /* synthetic */ au(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ au(byte b) {
        this.I = b;
    }
}

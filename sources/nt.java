// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nt extends l86 {
    public final /* synthetic */ byte I;

    public nt(vg1 vg1Var) {
        this.I = (byte) 2;
    }

    @Override // l86
    public final int V0(oc9 oc9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return pm.M(4000.0f);
            default:
                return super.V0(oc9Var);
        }
    }

    @Override // l86, cc9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // cc9
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        switch (this.I) {
            case 2:
                n86 n86Var = new n86(recyclerView.getContext(), 0);
                n86Var.a = i;
                v0(n86Var);
                break;
            case 11:
                yg8 yg8Var = new yg8(recyclerView.getContext());
                yg8Var.a = i;
                v0(yg8Var);
                break;
            default:
                super.u0(recyclerView, oc9Var, i);
                break;
        }
    }

    @Override // l86, cc9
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
    public /* synthetic */ nt(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ nt(byte b) {
        this.I = b;
    }
}

// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lt extends tb6 {
    public final /* synthetic */ byte I;

    public lt(jh1 jh1Var) {
        this.I = (byte) 2;
    }

    @Override // tb6
    public final int V0(hg9 hg9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return nm.M(4000.0f);
            default:
                return super.V0(hg9Var);
        }
    }

    @Override // tb6, vf9
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // vf9
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        switch (this.I) {
            case 2:
                vb6 vb6Var = new vb6(recyclerView.getContext(), 0);
                vb6Var.a = i;
                v0(vb6Var);
                break;
            case 11:
                bk8 bk8Var = new bk8(recyclerView.getContext());
                bk8Var.a = i;
                v0(bk8Var);
                break;
            default:
                super.u0(recyclerView, hg9Var, i);
                break;
        }
    }

    @Override // tb6, vf9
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
    public /* synthetic */ lt(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ lt(byte b) {
        this.I = b;
    }
}

// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ls extends v86 {
    public final /* synthetic */ byte I;

    public ls(xg1 xg1Var) {
        this.I = (byte) 2;
    }

    @Override // v86
    public final int V0(md9 md9Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return ol.M(4000.0f);
            default:
                return super.V0(md9Var);
        }
    }

    @Override // v86, ad9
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
                x86 x86Var = new x86(recyclerView.getContext(), 0);
                x86Var.a = i;
                v0(x86Var);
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

    @Override // v86, ad9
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
    public /* synthetic */ ls(byte b, int i, boolean z) {
        super(i, z);
        this.I = b;
    }

    public /* synthetic */ ls(byte b) {
        this.I = b;
    }
}

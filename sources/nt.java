// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nt extends h66 {
    public final /* synthetic */ byte I;

    public nt(pg1 pg1Var) {
        this.I = (byte) 2;
    }

    @Override // h66
    public final int V0(w89 w89Var) {
        switch (this.I) {
            case 4:
                return 5000;
            case 12:
                return pm.M(4000.0f);
            default:
                return super.V0(w89Var);
        }
    }

    @Override // h66, k89
    public final boolean e() {
        switch (this.I) {
            case 7:
                return false;
            default:
                return super.e();
        }
    }

    @Override // k89
    public final void u0(RecyclerView recyclerView, w89 w89Var, int i) {
        switch (this.I) {
            case 2:
                j66 j66Var = new j66(recyclerView.getContext(), 0);
                j66Var.a = i;
                v0(j66Var);
                break;
            case 11:
                ee8 ee8Var = new ee8(recyclerView.getContext());
                ee8Var.a = i;
                v0(ee8Var);
                break;
            default:
                super.u0(recyclerView, w89Var, i);
                break;
        }
    }

    @Override // h66, k89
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

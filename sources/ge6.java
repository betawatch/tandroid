// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ge6 extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe6 b;

    public /* synthetic */ ge6(qe6 qe6Var, byte b) {
        this.a = b;
        this.b = qe6Var;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        qe6 qe6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && qe6Var.x0 && qe6Var.y0) {
                    pm.x1(qe6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                qe6Var.Q = z;
                if (!z && qe6Var.L != null) {
                    qe6Var.L = null;
                    break;
                }
                break;
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                qe6 qe6Var = this.b;
                qe6Var.V0(false);
                if (qe6Var.L != null) {
                    qe6Var.N += i2;
                    break;
                }
                break;
        }
    }
}

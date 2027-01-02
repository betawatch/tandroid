// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uz9 extends z85 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ d1a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uz9(d1a d1aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = d1aVar;
    }

    @Override // k89
    public final void u0(RecyclerView recyclerView, w89 w89Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    vw3 vw3Var = new vw3((byte) 3, recyclerView.getContext(), this);
                    vw3Var.a = i;
                    v0(vw3Var);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            default:
                try {
                    vw3 vw3Var2 = new vw3((byte) 5, recyclerView.getContext(), this);
                    vw3Var2.a = i;
                    v0(vw3Var2);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
        }
    }
}

// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s7a extends gb5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ e9a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s7a(e9a e9aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = e9aVar;
    }

    @Override // kf9
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    my3 my3Var = new my3((byte) 3, recyclerView.getContext(), this);
                    my3Var.a = i;
                    v0(my3Var);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            default:
                try {
                    my3 my3Var2 = new my3((byte) 5, recyclerView.getContext(), this);
                    my3Var2.a = i;
                    v0(my3Var2);
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }
}

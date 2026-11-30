// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m2a extends r65 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ y3a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m2a(y3a y3aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = y3aVar;
    }

    @Override // y99
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    jw3 jw3Var = new jw3((byte) 3, recyclerView.getContext(), this);
                    jw3Var.a = i;
                    v0(jw3Var);
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            default:
                try {
                    jw3 jw3Var2 = new jw3((byte) 5, recyclerView.getContext(), this);
                    jw3Var2.a = i;
                    v0(jw3Var2);
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
        }
    }
}

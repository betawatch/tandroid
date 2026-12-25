// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mva extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jwa b;

    public /* synthetic */ mva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y41 y41Var;
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    jwaVar.Q0();
                    jwaVar.k2 = jwaVar.j2;
                }
                u51 u51Var = u51.x;
                if (u51Var != null && (y41Var = u51Var.e) != null && (y41Var.getParent() instanceof View) && ((View) u51.x.e.getParent()).getParent() == jwaVar.v1) {
                    u51.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    jwaVar.Q0();
                    jwaVar.k2 = jwaVar.j2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    jwaVar.Q0();
                    jwaVar.k2 = jwaVar.j2;
                    break;
                }
                break;
        }
    }
}

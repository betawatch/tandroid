// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ila extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gma b;

    public /* synthetic */ ila(gma gmaVar, byte b) {
        this.a = b;
        this.b = gmaVar;
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        gma gmaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    gmaVar.P0();
                    gmaVar.h2 = gmaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == gmaVar.s1) {
                    e41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    gmaVar.P0();
                    gmaVar.h2 = gmaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    gmaVar.P0();
                    gmaVar.h2 = gmaVar.g2;
                    break;
                }
                break;
        }
    }
}

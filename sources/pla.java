// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pla extends yf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nma b;

    public /* synthetic */ pla(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    nmaVar.P0();
                    nmaVar.h2 = nmaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == nmaVar.s1) {
                    e41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    nmaVar.P0();
                    nmaVar.h2 = nmaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    nmaVar.P0();
                    nmaVar.h2 = nmaVar.g2;
                    break;
                }
                break;
        }
    }
}

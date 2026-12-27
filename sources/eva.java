// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eva extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwa b;

    public /* synthetic */ eva(bwa bwaVar, byte b) {
        this.a = b;
        this.b = bwaVar;
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        t41 t41Var;
        byte b = this.a;
        bwa bwaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    bwaVar.Q0();
                    bwaVar.k2 = bwaVar.j2;
                }
                p51 p51Var = p51.x;
                if (p51Var != null && (t41Var = p51Var.e) != null && (t41Var.getParent() instanceof View) && ((View) p51.x.e.getParent()).getParent() == bwaVar.v1) {
                    p51.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    bwaVar.Q0();
                    bwaVar.k2 = bwaVar.j2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    bwaVar.Q0();
                    bwaVar.k2 = bwaVar.j2;
                    break;
                }
                break;
        }
    }
}

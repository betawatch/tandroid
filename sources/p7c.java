// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p7c extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7c b;

    public /* synthetic */ p7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ct3 ct3Var;
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                z7cVar.A0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ct3Var = z7cVar.i1) != null) {
                    ct3Var.f(i, i2);
                    z7cVar.z0();
                    break;
                }
                break;
        }
    }
}

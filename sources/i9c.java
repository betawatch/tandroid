// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i9c extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s9c b;

    public /* synthetic */ i9c(s9c s9cVar, byte b) {
        this.a = b;
        this.b = s9cVar;
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qt3 qt3Var;
        byte b = this.a;
        s9c s9cVar = this.b;
        switch (b) {
            case 0:
                s9cVar.A0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (qt3Var = s9cVar.i1) != null) {
                    qt3Var.f(i, i2);
                    s9cVar.z0();
                    break;
                }
                break;
        }
    }
}

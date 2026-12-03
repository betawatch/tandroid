// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g5c extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5c b;

    public /* synthetic */ g5c(r5c r5cVar, byte b) {
        this.a = b;
        this.b = r5cVar;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vs3 vs3Var;
        byte b = this.a;
        r5c r5cVar = this.b;
        switch (b) {
            case 0:
                r5cVar.z0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (vs3Var = r5cVar.i1) != null) {
                    vs3Var.f(i, i2);
                    r5cVar.y0();
                    break;
                }
                break;
        }
    }
}

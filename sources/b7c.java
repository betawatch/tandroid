// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b7c extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7c b;

    public /* synthetic */ b7c(l7c l7cVar, byte b) {
        this.a = b;
        this.b = l7cVar;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        at3 at3Var;
        byte b = this.a;
        l7c l7cVar = this.b;
        switch (b) {
            case 0:
                l7cVar.z0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (at3Var = l7cVar.i1) != null) {
                    at3Var.f(i, i2);
                    l7cVar.y0();
                    break;
                }
                break;
        }
    }
}

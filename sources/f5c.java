// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f5c extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5c b;

    public /* synthetic */ f5c(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        us3 us3Var;
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                q5cVar.z0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (us3Var = q5cVar.i1) != null) {
                    us3Var.f(i, i2);
                    q5cVar.y0();
                    break;
                }
                break;
        }
    }
}

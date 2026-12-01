// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l4c extends oc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4c b;

    public /* synthetic */ l4c(w4c w4cVar, byte b) {
        this.a = b;
        this.b = w4cVar;
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bs3 bs3Var;
        byte b = this.a;
        w4c w4cVar = this.b;
        switch (b) {
            case 0:
                w4cVar.y0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (bs3Var = w4cVar.i1) != null) {
                    bs3Var.f(i, i2);
                    w4cVar.x0();
                    break;
                }
                break;
        }
    }
}

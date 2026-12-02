// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class n4c extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y4c b;

    public /* synthetic */ n4c(y4c y4cVar, byte b) {
        this.a = b;
        this.b = y4cVar;
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        as3 as3Var;
        byte b = this.a;
        y4c y4cVar = this.b;
        switch (b) {
            case 0:
                y4cVar.z0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = y4cVar.i1) != null) {
                    as3Var.f(i, i2);
                    y4cVar.y0();
                    break;
                }
                break;
        }
    }
}

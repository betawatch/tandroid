// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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

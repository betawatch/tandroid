// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class icc extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;

    public /* synthetic */ icc(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wt3 wt3Var;
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                sccVar.A0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (wt3Var = sccVar.i1) != null) {
                    wt3Var.f(i, i2);
                    sccVar.z0();
                    break;
                }
                break;
        }
    }
}

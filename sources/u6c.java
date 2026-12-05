// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u6c extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7c b;

    public /* synthetic */ u6c(f7c f7cVar, byte b) {
        this.a = b;
        this.b = f7cVar;
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ws3 ws3Var;
        byte b = this.a;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                f7cVar.z0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ws3Var = f7cVar.i1) != null) {
                    ws3Var.f(i, i2);
                    f7cVar.y0();
                    break;
                }
                break;
        }
    }
}

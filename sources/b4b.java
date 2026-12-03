// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b4b implements lqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u45 b;

    public /* synthetic */ b4b(u45 u45Var, byte b) {
        this.a = b;
        this.b = u45Var;
    }

    @Override // lqa
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        u45 u45Var = this.b;
        switch (b) {
            case 0:
                lc9 lc9Var = (lc9) recyclerView;
                rl0.a(lc9Var, canvas, rectF, lc9Var, u45Var);
                break;
            default:
                lc9 lc9Var2 = (lc9) recyclerView;
                rl0.a(lc9Var2, canvas, rectF, lc9Var2, u45Var);
                break;
        }
    }
}

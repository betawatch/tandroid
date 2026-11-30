// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e2b implements ooa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d35 b;

    public /* synthetic */ e2b(d35 d35Var, byte b) {
        this.a = b;
        this.b = d35Var;
    }

    @Override // ooa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        d35 d35Var = this.b;
        switch (b) {
            case 0:
                ra9 ra9Var = (ra9) recyclerView;
                uk0.a(ra9Var, canvas, rectF, ra9Var, d35Var);
                break;
            default:
                ra9 ra9Var2 = (ra9) recyclerView;
                uk0.a(ra9Var2, canvas, rectF, ra9Var2, d35Var);
                break;
        }
    }
}

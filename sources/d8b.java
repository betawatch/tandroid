// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d8b implements gua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g75 b;

    public /* synthetic */ d8b(g75 g75Var, byte b) {
        this.a = b;
        this.b = g75Var;
    }

    @Override // gua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        g75 g75Var = this.b;
        switch (b) {
            case 0:
                dg9 dg9Var = (dg9) recyclerView;
                em0.a(dg9Var, canvas, rectF, dg9Var, g75Var);
                break;
            default:
                dg9 dg9Var2 = (dg9) recyclerView;
                em0.a(dg9Var2, canvas, rectF, dg9Var2, g75Var);
                break;
        }
    }
}

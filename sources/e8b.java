// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e8b implements hua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h75 b;

    public /* synthetic */ e8b(h75 h75Var, byte b) {
        this.a = b;
        this.b = h75Var;
    }

    @Override // hua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        h75 h75Var = this.b;
        switch (b) {
            case 0:
                eg9 eg9Var = (eg9) recyclerView;
                em0.a(eg9Var, canvas, rectF, eg9Var, h75Var);
                break;
            default:
                eg9 eg9Var2 = (eg9) recyclerView;
                em0.a(eg9Var2, canvas, rectF, eg9Var2, h75Var);
                break;
        }
    }
}

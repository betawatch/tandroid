// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tgb implements k2b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc5 b;

    public /* synthetic */ tgb(zc5 zc5Var, byte b) {
        this.a = b;
        this.b = zc5Var;
    }

    @Override // k2b
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        zc5 zc5Var = this.b;
        switch (b) {
            case 0:
                pn9 pn9Var = (pn9) recyclerView;
                rn0.a(pn9Var, canvas, rectF, pn9Var, zc5Var);
                break;
            default:
                pn9 pn9Var2 = (pn9) recyclerView;
                rn0.a(pn9Var2, canvas, rectF, pn9Var2, zc5Var);
                break;
        }
    }
}

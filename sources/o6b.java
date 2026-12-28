// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o6b implements lsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x85 b;

    public /* synthetic */ o6b(x85 x85Var, byte b) {
        this.a = b;
        this.b = x85Var;
    }

    @Override // lsa
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        x85 x85Var = this.b;
        switch (b) {
            case 0:
                kf9 kf9Var = (kf9) recyclerView;
                vm0.a(kf9Var, canvas, rectF, kf9Var, x85Var);
                break;
            default:
                kf9 kf9Var2 = (kf9) recyclerView;
                vm0.a(kf9Var2, canvas, rectF, kf9Var2, x85Var);
                break;
        }
    }
}

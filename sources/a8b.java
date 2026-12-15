// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a8b implements dua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e75 b;

    public /* synthetic */ a8b(e75 e75Var, byte b) {
        this.a = b;
        this.b = e75Var;
    }

    @Override // dua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        e75 e75Var = this.b;
        switch (b) {
            case 0:
                ag9 ag9Var = (ag9) recyclerView;
                em0.a(ag9Var, canvas, rectF, ag9Var, e75Var);
                break;
            default:
                ag9 ag9Var2 = (ag9) recyclerView;
                em0.a(ag9Var2, canvas, rectF, ag9Var2, e75Var);
                break;
        }
    }
}

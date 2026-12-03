// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c4b implements mqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w45 b;

    public /* synthetic */ c4b(w45 w45Var, byte b) {
        this.a = b;
        this.b = w45Var;
    }

    @Override // mqa
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        w45 w45Var = this.b;
        switch (b) {
            case 0:
                mc9 mc9Var = (mc9) recyclerView;
                sl0.a(mc9Var, canvas, rectF, mc9Var, w45Var);
                break;
            default:
                mc9 mc9Var2 = (mc9) recyclerView;
                sl0.a(mc9Var2, canvas, rectF, mc9Var2, w45Var);
                break;
        }
    }
}

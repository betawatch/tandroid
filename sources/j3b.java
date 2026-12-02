// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j3b implements wpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a45 b;

    public /* synthetic */ j3b(a45 a45Var, byte b) {
        this.a = b;
        this.b = a45Var;
    }

    @Override // wpa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        a45 a45Var = this.b;
        switch (b) {
            case 0:
                ub9 ub9Var = (ub9) recyclerView;
                fl0.a(ub9Var, canvas, rectF, ub9Var, a45Var);
                break;
            default:
                ub9 ub9Var2 = (ub9) recyclerView;
                fl0.a(ub9Var2, canvas, rectF, ub9Var2, a45Var);
                break;
        }
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o5b implements sra {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e55 b;

    public /* synthetic */ o5b(e55 e55Var, byte b) {
        this.a = b;
        this.b = e55Var;
    }

    @Override // sra
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        e55 e55Var = this.b;
        switch (b) {
            case 0:
                td9 td9Var = (td9) recyclerView;
                sl0.a(td9Var, canvas, rectF, td9Var, e55Var);
                break;
            default:
                td9 td9Var2 = (td9) recyclerView;
                sl0.a(td9Var2, canvas, rectF, td9Var2, e55Var);
                break;
        }
    }
}

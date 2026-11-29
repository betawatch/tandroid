// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e1b implements qna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d35 b;

    public /* synthetic */ e1b(d35 d35Var, byte b) {
        this.a = b;
        this.b = d35Var;
    }

    @Override // qna
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        d35 d35Var = this.b;
        switch (b) {
            case 0:
                u99 u99Var = (u99) recyclerView;
                ul0.a(u99Var, canvas, rectF, u99Var, d35Var);
                break;
            default:
                u99 u99Var2 = (u99) recyclerView;
                ul0.a(u99Var2, canvas, rectF, u99Var2, d35Var);
                break;
        }
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i3b implements vpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b45 b;

    public /* synthetic */ i3b(b45 b45Var, byte b) {
        this.a = b;
        this.b = b45Var;
    }

    @Override // vpa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        b45 b45Var = this.b;
        switch (b) {
            case 0:
                tb9 tb9Var = (tb9) recyclerView;
                fl0.a(tb9Var, canvas, rectF, tb9Var, b45Var);
                break;
            default:
                tb9 tb9Var2 = (tb9) recyclerView;
                fl0.a(tb9Var2, canvas, rectF, tb9Var2, b45Var);
                break;
        }
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o6b implements usa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o65 b;

    public /* synthetic */ o6b(o65 o65Var, byte b) {
        this.a = b;
        this.b = o65Var;
    }

    @Override // usa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        o65 o65Var = this.b;
        switch (b) {
            case 0:
                ye9 ye9Var = (ye9) recyclerView;
                em0.a(ye9Var, canvas, rectF, ye9Var, o65Var);
                break;
            default:
                ye9 ye9Var2 = (ye9) recyclerView;
                em0.a(ye9Var2, canvas, rectF, ye9Var2, o65Var);
                break;
        }
    }
}

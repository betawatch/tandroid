// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class agb implements d2b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb5 b;

    public /* synthetic */ agb(xb5 xb5Var, byte b) {
        this.a = b;
        this.b = xb5Var;
    }

    @Override // d2b
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        xb5 xb5Var = this.b;
        switch (b) {
            case 0:
                bn9 bn9Var = (bn9) recyclerView;
                um0.a(bn9Var, canvas, rectF, bn9Var, xb5Var);
                break;
            default:
                bn9 bn9Var2 = (bn9) recyclerView;
                um0.a(bn9Var2, canvas, rectF, bn9Var2, xb5Var);
                break;
        }
    }
}

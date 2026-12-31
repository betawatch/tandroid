// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class l1b implements nna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d65 b;

    public /* synthetic */ l1b(d65 d65Var, byte b) {
        this.a = b;
        this.b = d65Var;
    }

    @Override // nna
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        d65 d65Var = this.b;
        switch (b) {
            case 0:
                rb9 rb9Var = (rb9) recyclerView;
                pm0.a(rb9Var, canvas, rectF, rb9Var, d65Var);
                break;
            default:
                rb9 rb9Var2 = (rb9) recyclerView;
                pm0.a(rb9Var2, canvas, rectF, rb9Var2, d65Var);
                break;
        }
    }
}

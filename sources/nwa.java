// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class nwa implements qia {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h45 b;

    public /* synthetic */ nwa(h45 h45Var, byte b) {
        this.a = b;
        this.b = h45Var;
    }

    @Override // qia
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        h45 h45Var = this.b;
        switch (b) {
            case 0:
                a89 a89Var = (a89) recyclerView;
                mm0.a(a89Var, canvas, rectF, a89Var, h45Var);
                break;
            default:
                a89 a89Var2 = (a89) recyclerView;
                mm0.a(a89Var2, canvas, rectF, a89Var2, h45Var);
                break;
        }
    }
}

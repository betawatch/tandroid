// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s6b implements bta {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o65 b;

    public /* synthetic */ s6b(o65 o65Var, byte b) {
        this.a = b;
        this.b = o65Var;
    }

    @Override // bta
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        o65 o65Var = this.b;
        switch (b) {
            case 0:
                hf9 hf9Var = (hf9) recyclerView;
                dm0.a(hf9Var, canvas, rectF, hf9Var, o65Var);
                break;
            default:
                hf9 hf9Var2 = (hf9) recyclerView;
                dm0.a(hf9Var2, canvas, rectF, hf9Var2, o65Var);
                break;
        }
    }
}

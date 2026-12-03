// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c4b implements mqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v45 b;

    public /* synthetic */ c4b(v45 v45Var, byte b) {
        this.a = b;
        this.b = v45Var;
    }

    @Override // mqa
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        v45 v45Var = this.b;
        switch (b) {
            case 0:
                mc9 mc9Var = (mc9) recyclerView;
                rl0.a(mc9Var, canvas, rectF, mc9Var, v45Var);
                break;
            default:
                mc9 mc9Var2 = (mc9) recyclerView;
                rl0.a(mc9Var2, canvas, rectF, mc9Var2, v45Var);
                break;
        }
    }
}

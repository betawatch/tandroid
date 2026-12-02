// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

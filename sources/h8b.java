// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h8b implements jua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j75 b;

    public /* synthetic */ h8b(j75 j75Var, byte b) {
        this.a = b;
        this.b = j75Var;
    }

    @Override // jua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        j75 j75Var = this.b;
        switch (b) {
            case 0:
                gg9 gg9Var = (gg9) recyclerView;
                em0.a(gg9Var, canvas, rectF, gg9Var, j75Var);
                break;
            default:
                gg9 gg9Var2 = (gg9) recyclerView;
                em0.a(gg9Var2, canvas, rectF, gg9Var2, j75Var);
                break;
        }
    }
}

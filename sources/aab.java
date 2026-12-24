// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aab implements awa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r75 b;

    public /* synthetic */ aab(r75 r75Var, byte b) {
        this.a = b;
        this.b = r75Var;
    }

    @Override // awa
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        r75 r75Var = this.b;
        switch (b) {
            case 0:
                bi9 bi9Var = (bi9) recyclerView;
                dm0.a(bi9Var, canvas, rectF, bi9Var, r75Var);
                break;
            default:
                bi9 bi9Var2 = (bi9) recyclerView;
                dm0.a(bi9Var2, canvas, rectF, bi9Var2, r75Var);
                break;
        }
    }
}

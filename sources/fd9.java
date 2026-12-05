// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fd9 extends ee9 implements bn5 {
    public final gkc a;
    public final td9 b;
    public final int c;
    public final boolean d;

    public fd9(td9 td9Var, gkc gkcVar, int i, boolean z) {
        this.b = td9Var;
        this.a = gkcVar;
        this.c = i;
        this.d = z;
    }

    @Override // bn5
    public final void a(amb ambVar, RectF rectF) {
        ambVar.b = true;
    }

    @Override // ee9
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            ue9 U = recyclerView.U(view);
            yd9 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : pl.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // bn5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.U0(canvas);
        canvas.restore();
    }

    @Override // ee9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof td9) {
            ((td9) recyclerView).U0(canvas);
        }
    }
}

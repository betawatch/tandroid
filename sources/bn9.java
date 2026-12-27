// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bn9 extends ao9 implements yu5 {
    public final fge a;
    public final pn9 b;
    public final int c;
    public final boolean d;

    public bn9(pn9 pn9Var, fge fgeVar, int i, boolean z) {
        this.b = pn9Var;
        this.a = fgeVar;
        this.c = i;
        this.d = z;
    }

    @Override // yu5
    public final void a(mxb mxbVar, RectF rectF) {
        mxbVar.b = true;
    }

    @Override // ao9
    public final void d(Rect rect, View view, RecyclerView recyclerView, no9 no9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            qo9 W = recyclerView.W(view);
            un9 adapter = recyclerView.getAdapter();
            if (W == null || adapter == null || (b = W.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : an.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // yu5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override // ao9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof pn9) {
            ((pn9) recyclerView).X0(canvas);
        }
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nm9 extends mn9 implements cu5 {
    public final zvc a;
    public final bn9 b;
    public final int c;
    public final boolean d;

    public nm9(bn9 bn9Var, zvc zvcVar, int i, boolean z) {
        this.b = bn9Var;
        this.a = zvcVar;
        this.c = i;
        this.d = z;
    }

    @Override // cu5
    public final void a(xwb xwbVar, RectF rectF) {
        xwbVar.b = true;
    }

    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            co9 W = recyclerView.W(view);
            gn9 adapter = recyclerView.getAdapter();
            if (W == null || adapter == null || (b = W.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : cm.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // cu5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.W0(canvas);
        canvas.restore();
    }

    @Override // mn9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof bn9) {
            ((bn9) recyclerView).W0(canvas);
        }
    }
}

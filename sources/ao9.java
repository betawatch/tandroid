// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ao9 extends zo9 implements av5 {
    public final rhe a;
    public final oo9 b;
    public final int c;
    public final boolean d;

    public ao9(oo9 oo9Var, rhe rheVar, int i, boolean z) {
        this.b = oo9Var;
        this.a = rheVar;
        this.c = i;
        this.d = z;
    }

    @Override // av5
    public final void a(tyb tybVar, RectF rectF) {
        tybVar.b = true;
    }

    @Override // zo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            pp9 W = recyclerView.W(view);
            to9 adapter = recyclerView.getAdapter();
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

    @Override // av5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override // zo9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof oo9) {
            ((oo9) recyclerView).X0(canvas);
        }
    }
}

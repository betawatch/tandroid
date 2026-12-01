// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fb9 extends hc9 implements zl5 {
    public final thc a;
    public final tb9 b;
    public final int c;
    public final boolean d;

    public fb9(tb9 tb9Var, thc thcVar, int i, boolean z) {
        this.b = tb9Var;
        this.a = thcVar;
        this.c = i;
        this.d = z;
    }

    @Override // zl5
    public final void a(tjb tjbVar, RectF rectF) {
        tjbVar.b = true;
    }

    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            yc9 U = recyclerView.U(view);
            bc9 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : gl.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // zl5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.U0(canvas);
        canvas.restore();
    }

    @Override // hc9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof tb9) {
            ((tb9) recyclerView).U0(canvas);
        }
    }
}

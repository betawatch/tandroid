// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class gb9 extends ic9 implements yl5 {
    public final whc a;
    public final ub9 b;
    public final int c;
    public final boolean d;

    public gb9(ub9 ub9Var, whc whcVar, int i, boolean z) {
        this.b = ub9Var;
        this.a = whcVar;
        this.c = i;
        this.d = z;
    }

    @Override // yl5
    public final void a(ujb ujbVar, RectF rectF) {
        ujbVar.b = true;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            zc9 U = recyclerView.U(view);
            cc9 adapter = recyclerView.getAdapter();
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

    @Override // yl5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.U0(canvas);
        canvas.restore();
    }

    @Override // ic9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof ub9) {
            ((ub9) recyclerView).U0(canvas);
        }
    }
}

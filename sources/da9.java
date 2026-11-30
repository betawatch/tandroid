// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class da9 extends db9 implements bl5 {
    public final ogc a;
    public final ra9 b;
    public final int c;
    public final boolean d;

    public da9(ra9 ra9Var, ogc ogcVar, int i, boolean z) {
        this.b = ra9Var;
        this.a = ogcVar;
        this.c = i;
        this.d = z;
    }

    @Override // bl5
    public final void a(oib oibVar, RectF rectF) {
        oibVar.b = true;
    }

    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            ub9 U = recyclerView.U(view);
            xa9 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : hl.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // db9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof ra9) {
            ((ra9) recyclerView).T0(canvas);
        }
    }

    @Override // bl5
    public final void f(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.T0(canvas);
        canvas.restore();
    }
}

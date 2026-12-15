// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pf9 extends og9 implements hp5 {
    public final ymc a;
    public final dg9 b;
    public final int c;
    public final boolean d;

    public pf9(dg9 dg9Var, ymc ymcVar, int i, boolean z) {
        this.b = dg9Var;
        this.a = ymcVar;
        this.c = i;
        this.d = z;
    }

    @Override // hp5
    public final void a(sob sobVar, RectF rectF) {
        sobVar.b = true;
    }

    @Override // og9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            eh9 V = recyclerView.V(view);
            ig9 adapter = recyclerView.getAdapter();
            if (V == null || adapter == null || (b = V.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : bm.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // hp5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.W0(canvas);
        canvas.restore();
    }

    @Override // og9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof dg9) {
            ((dg9) recyclerView).W0(canvas);
        }
    }
}

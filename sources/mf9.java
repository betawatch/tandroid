// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mf9 extends lg9 implements fp5 {
    public final rmc a;
    public final ag9 b;
    public final int c;
    public final boolean d;

    public mf9(ag9 ag9Var, rmc rmcVar, int i, boolean z) {
        this.b = ag9Var;
        this.a = rmcVar;
        this.c = i;
        this.d = z;
    }

    @Override // fp5
    public final void a(lob lobVar, RectF rectF) {
        lobVar.b = true;
    }

    @Override // lg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            bh9 V = recyclerView.V(view);
            fg9 adapter = recyclerView.getAdapter();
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

    @Override // fp5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.W0(canvas);
        canvas.restore();
    }

    @Override // lg9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof ag9) {
            ((ag9) recyclerView).W0(canvas);
        }
    }
}

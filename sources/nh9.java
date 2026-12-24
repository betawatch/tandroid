// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nh9 extends mi9 implements vp5 {
    public final dqc a;
    public final bi9 b;
    public final int c;
    public final boolean d;

    public nh9(bi9 bi9Var, dqc dqcVar, int i, boolean z) {
        this.b = bi9Var;
        this.a = dqcVar;
        this.c = i;
        this.d = z;
    }

    @Override // vp5
    public final void a(erb erbVar, RectF rectF) {
        erbVar.b = true;
    }

    @Override // mi9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            cj9 W = recyclerView.W(view);
            gi9 adapter = recyclerView.getAdapter();
            if (W == null || adapter == null || (b = W.b()) == -1) {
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

    @Override // vp5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override // mi9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof bi9) {
            ((bi9) recyclerView).X0(canvas);
        }
    }
}

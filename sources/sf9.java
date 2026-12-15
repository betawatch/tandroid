// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sf9 extends rg9 implements kp5 {
    public final dnc a;
    public final gg9 b;
    public final int c;
    public final boolean d;

    public sf9(gg9 gg9Var, dnc dncVar, int i, boolean z) {
        this.b = gg9Var;
        this.a = dncVar;
        this.c = i;
        this.d = z;
    }

    @Override // kp5
    public final void a(xob xobVar, RectF rectF) {
        xobVar.b = true;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            hh9 V = recyclerView.V(view);
            lg9 adapter = recyclerView.getAdapter();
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

    @Override // kp5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.W0(canvas);
        canvas.restore();
    }

    @Override // rg9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof gg9) {
            ((gg9) recyclerView).W0(canvas);
        }
    }
}

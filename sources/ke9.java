// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ke9 extends jf9 implements ko5 {
    public final ykc a;
    public final ye9 b;
    public final int c;
    public final boolean d;

    public ke9(ye9 ye9Var, ykc ykcVar, int i, boolean z) {
        this.b = ye9Var;
        this.a = ykcVar;
        this.c = i;
        this.d = z;
    }

    @Override // ko5
    public final void a(anb anbVar, RectF rectF) {
        anbVar.b = true;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            zf9 U = recyclerView.U(view);
            df9 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : am.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // jf9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof ye9) {
            ((ye9) recyclerView).V0(canvas);
        }
    }

    @Override // ko5
    public final void f(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.V0(canvas);
        canvas.restore();
    }
}

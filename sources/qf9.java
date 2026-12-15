// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qf9 extends pg9 implements ip5 {
    public final anc a;
    public final eg9 b;
    public final int c;
    public final boolean d;

    public qf9(eg9 eg9Var, anc ancVar, int i, boolean z) {
        this.b = eg9Var;
        this.a = ancVar;
        this.c = i;
        this.d = z;
    }

    @Override // ip5
    public final void a(vob vobVar, RectF rectF) {
        vobVar.b = true;
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            fh9 V = recyclerView.V(view);
            jg9 adapter = recyclerView.getAdapter();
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

    @Override // ip5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.W0(canvas);
        canvas.restore();
    }

    @Override // pg9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof eg9) {
            ((eg9) recyclerView).W0(canvas);
        }
    }
}

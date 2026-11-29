// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g99 extends ga9 implements sk5 {
    public final sfc a;
    public final u99 b;
    public final int c;
    public final boolean d;

    public g99(u99 u99Var, sfc sfcVar, int i, boolean z) {
        this.b = u99Var;
        this.a = sfcVar;
        this.c = i;
        this.d = z;
    }

    @Override // sk5
    public final void a(rhb rhbVar, RectF rectF) {
        rhbVar.b = true;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            xa9 U = recyclerView.U(view);
            aa9 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : hm.L(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // ga9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof u99) {
            ((u99) recyclerView).S0(canvas);
        }
    }

    @Override // sk5
    public final void g(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.S0(canvas);
        canvas.restore();
    }
}

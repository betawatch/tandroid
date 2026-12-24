// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class go9 extends fp9 implements jv5 {
    public final lyc a;
    public final uo9 b;
    public final int c;
    public final boolean d;

    public go9(uo9 uo9Var, lyc lycVar, int i, boolean z) {
        this.b = uo9Var;
        this.a = lycVar;
        this.c = i;
        this.d = z;
    }

    @Override // jv5
    public final void a(zyb zybVar, RectF rectF) {
        zybVar.b = true;
    }

    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            vp9 W = recyclerView.W(view);
            zo9 adapter = recyclerView.getAdapter();
            if (W == null || adapter == null || (b = W.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : cn.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // jv5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override // fp9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof uo9) {
            ((uo9) recyclerView).X0(canvas);
        }
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class od9 extends oe9 implements hn5 {
    public final nkc a;
    public final ce9 b;
    public final int c;
    public final boolean d;

    public od9(ce9 ce9Var, nkc nkcVar, int i, boolean z) {
        this.b = ce9Var;
        this.a = nkcVar;
        this.c = i;
        this.d = z;
    }

    @Override // hn5
    public final void a(imb imbVar, RectF rectF) {
        imbVar.b = true;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            ef9 U = recyclerView.U(view);
            ie9 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : ul.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // oe9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof ce9) {
            ((ce9) recyclerView).V0(canvas);
        }
    }

    @Override // hn5
    public final void f(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.V0(canvas);
        canvas.restore();
    }
}

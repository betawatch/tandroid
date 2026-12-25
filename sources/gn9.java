// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gn9 extends fo9 implements fv5 {
    public final dxc a;
    public final un9 b;
    public final int c;
    public final boolean d;

    public gn9(un9 un9Var, dxc dxcVar, int i, boolean z) {
        this.b = un9Var;
        this.a = dxcVar;
        this.c = i;
        this.d = z;
    }

    @Override // fv5
    public final void a(txb txbVar, RectF rectF) {
        txbVar.b = true;
    }

    @Override // fo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            vo9 W = recyclerView.W(view);
            zn9 adapter = recyclerView.getAdapter();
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

    @Override // fv5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override // fo9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof un9) {
            ((un9) recyclerView).X0(canvas);
        }
    }
}

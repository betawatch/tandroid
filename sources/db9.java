// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class db9 extends bc9 implements hm5 {
    public final zjf a;
    public final rb9 b;
    public final int c;
    public final boolean d;

    public db9(rb9 rb9Var, zjf zjfVar, int i, boolean z) {
        this.b = rb9Var;
        this.a = zjfVar;
        this.c = i;
        this.d = z;
    }

    @Override // hm5
    public final void a(thb thbVar, RectF rectF) {
        thbVar.b = true;
    }

    @Override // bc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            rc9 W = recyclerView.W(view);
            vb9 adapter = recyclerView.getAdapter();
            if (W == null || adapter == null || (b = W.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : pm.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // hm5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override // bc9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof rb9) {
            ((rb9) recyclerView).X0(canvas);
        }
    }
}

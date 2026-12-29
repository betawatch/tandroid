// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class og9 extends mh9 implements np5 {
    public final vbf a;
    public final ch9 b;
    public final int c;
    public final boolean d;

    public og9(ch9 ch9Var, vbf vbfVar, int i, boolean z) {
        this.b = ch9Var;
        this.a = vbfVar;
        this.c = i;
        this.d = z;
    }

    @Override // np5
    public final void a(epb epbVar, RectF rectF) {
        epbVar.b = true;
    }

    @Override // mh9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            ci9 W = recyclerView.W(view);
            gh9 adapter = recyclerView.getAdapter();
            if (W == null || adapter == null || (b = W.b()) == -1) {
                return;
            }
            boolean z = b == 0;
            boolean z2 = b == adapter.b() - 1;
            if (z) {
                rect.top = this.d ? i : nm.M(4.0f);
            }
            if (z2) {
                rect.bottom = i;
            }
        }
    }

    @Override // np5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override // mh9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof ch9) {
            ((ch9) recyclerView).X0(canvas);
        }
    }
}

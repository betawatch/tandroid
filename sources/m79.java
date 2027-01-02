// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m79 extends j89 implements jk5 {
    public final yjf a;
    public final a89 b;
    public final int c;
    public final boolean d;

    public m79(a89 a89Var, yjf yjfVar, int i, boolean z) {
        this.b = a89Var;
        this.a = yjfVar;
        this.c = i;
        this.d = z;
    }

    @Override // jk5
    public final void b(lcb lcbVar, RectF rectF) {
        lcbVar.b = true;
    }

    @Override // j89
    public final void d(Rect rect, View view, RecyclerView recyclerView, w89 w89Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            z89 W = recyclerView.W(view);
            d89 adapter = recyclerView.getAdapter();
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

    @Override // jk5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.X0(canvas);
        canvas.restore();
    }

    @Override // j89
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof a89) {
            ((a89) recyclerView).X0(canvas);
        }
    }
}

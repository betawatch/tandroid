// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class te9 extends sf9 implements lo5 {
    public final hlc a;
    public final hf9 b;
    public final int c;
    public final boolean d;

    public te9(hf9 hf9Var, hlc hlcVar, int i, boolean z) {
        this.b = hf9Var;
        this.a = hlcVar;
        this.c = i;
        this.d = z;
    }

    @Override // lo5
    public final void a(enb enbVar, RectF rectF) {
        enbVar.b = true;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        int b;
        if (((Boolean) this.a.a(view)).booleanValue()) {
            int i = this.c;
            rect.right = i;
            rect.left = i;
            ig9 U = recyclerView.U(view);
            mf9 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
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

    @Override // sf9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        if (recyclerView instanceof hf9) {
            ((hf9) recyclerView).V0(canvas);
        }
    }

    @Override // lo5
    public final void f(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        this.b.V0(canvas);
        canvas.restore();
    }
}

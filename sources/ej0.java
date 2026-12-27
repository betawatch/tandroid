// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ej0 extends FrameLayout implements ja8 {
    public final bqd a;
    public final pn9 b;
    public final vh6 c;

    public ej0(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        pn9 pn9Var = new pn9(context, bqdVar);
        this.b = pn9Var;
        pn9Var.setNestedScrollingEnabled(true);
        pn9Var.setAdapter(a());
        vh6 vh6Var = new vh6(1, false);
        this.c = vh6Var;
        pn9Var.setLayoutManager(vh6Var);
        pn9Var.setClipToPadding(false);
        addView(pn9Var, hyg.c(-1.0f, -1));
    }

    public un9 a() {
        return new zc(this, (byte) 5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = fqd.V0(this.a);
        if (V0 == null) {
            V0 = fqd.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override // ja8
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            pn9 pn9Var = this.b;
            if (pn9Var.N(0) == null || pn9Var.N(0).a.getTop() != pn9Var.getPaddingTop()) {
                pn9Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}

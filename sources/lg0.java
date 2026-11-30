// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class lg0 extends FrameLayout implements zx7 {
    public final trb a;
    public final ra9 b;
    public final e76 c;

    public lg0(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        ra9 ra9Var = new ra9(context, trbVar);
        this.b = ra9Var;
        ra9Var.setNestedScrollingEnabled(true);
        ra9Var.setAdapter(a());
        e76 e76Var = new e76(1, false);
        this.c = e76Var;
        ra9Var.setLayoutManager(e76Var);
        ra9Var.setClipToPadding(false);
        addView(ra9Var, rwe.c(-1.0f, -1));
    }

    public xa9 a() {
        return new ox0(this, (byte) 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint U0 = xrb.U0("paintDivider", this.a);
        if (U0 == null) {
            U0 = xrb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, U0);
    }

    @Override // zx7
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            ra9 ra9Var = this.b;
            if (ra9Var.L(0) == null || ra9Var.L(0).a.getTop() != ra9Var.getPaddingTop()) {
                ra9Var.y0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}

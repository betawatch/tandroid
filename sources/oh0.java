// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class oh0 extends FrameLayout implements i18 {
    public final nvb a;
    public final ce9 b;
    public final l96 c;

    public oh0(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        ce9 ce9Var = new ce9(context, nvbVar);
        this.b = ce9Var;
        ce9Var.setNestedScrollingEnabled(true);
        ce9Var.setAdapter(a());
        l96 l96Var = new l96(1, false);
        this.c = l96Var;
        ce9Var.setLayoutManager(l96Var);
        ce9Var.setClipToPadding(false);
        addView(ce9Var, n0f.c(-1.0f, -1));
    }

    public ie9 a() {
        return new ry0(this, (byte) 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = svb.V0("paintDivider", this.a);
        if (V0 == null) {
            V0 = svb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override // i18
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            ce9 ce9Var = this.b;
            if (ce9Var.L(0) == null || ce9Var.L(0).a.getTop() != ce9Var.getPaddingTop()) {
                ce9Var.z0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}

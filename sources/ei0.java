// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ei0 extends FrameLayout implements jy7 {
    public final ave a;
    public final a89 b;
    public final h66 c;

    public ei0(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        a89 a89Var = new a89(context, aveVar);
        this.b = a89Var;
        a89Var.setNestedScrollingEnabled(true);
        a89Var.setAdapter(a());
        h66 h66Var = new h66(1, false);
        this.c = h66Var;
        a89Var.setLayoutManager(h66Var);
        a89Var.setClipToPadding(false);
        addView(a89Var, f2i.c(-1.0f, -1));
    }

    public d89 a() {
        return new xc(this, (byte) 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = eve.V0(this.a);
        if (V0 == null) {
            V0 = eve.h0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override // jy7
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            a89 a89Var = this.b;
            if (a89Var.N(0) == null || a89Var.N(0).a.getTop() != a89Var.getPaddingTop()) {
                a89Var.B0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}

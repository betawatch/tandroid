// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class du5 extends mec {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public uq9 s;
    public final /* synthetic */ lu5 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du5(lu5 lu5Var, Context context) {
        super(lu5Var, context);
        this.w = lu5Var;
        this.n = new Paint();
    }

    @Override // mec, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lu5 lu5Var = this.w;
        lu5Var.P1.setTranslationY(gl.M(64.0f) + gl.M(6.0f) + (lu5Var.x1 - lu5Var.t0));
        float f = lu5Var.i2 + lu5Var.o2;
        o5b o5bVar = lu5Var.t1;
        if (o5bVar.getVisibility() != 0) {
            this.f = f;
            this.h = f;
        } else {
            float f2 = this.h;
            if (f2 != f) {
                this.h = f;
                this.r = (f - this.f) * 0.10666667f;
            } else {
                f = f2;
            }
        }
        float f3 = this.f;
        if (f3 != f) {
            float f4 = this.r;
            float f5 = f3 + f4;
            this.f = f5;
            if (f4 > 0.0f && f5 > f) {
                this.f = f;
            } else if (f4 >= 0.0f || f5 >= f) {
                invalidate();
            } else {
                this.f = f;
            }
        }
        o5bVar.setTranslationY(lu5Var.x1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lu5 lu5Var = this.w;
        if (view != lu5Var.P1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, view.getY() - gl.M(4.0f), getMeasuredWidth(), view.getY() + lu5Var.e2 + 1.0f);
        canvas.drawColor(en2.o(pqb.w0(null, pqb.d6, false), (int) (lu5Var.b2 * 255.0f)));
        int o = en2.o(pqb.w0(null, pqb.d7, false), (int) (lu5Var.b2 * 255.0f));
        Paint paint = this.n;
        paint.setColor(o);
        canvas.drawRect(0.0f, view.getY() + lu5Var.e2, getMeasuredWidth(), view.getY() + lu5Var.e2 + 1.0f, paint);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq9 uq9Var = this.s;
        if (uq9Var != null) {
            ((sgc) uq9Var.b).b = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view == this.w.n2 && this.s == null) {
            this.s = new uq9(view);
        }
    }
}

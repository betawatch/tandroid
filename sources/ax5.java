// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ax5 extends whc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public ys9 s;
    public final /* synthetic */ ix5 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax5(ix5 ix5Var, Context context) {
        super(ix5Var, context);
        this.w = ix5Var;
        this.n = new Paint();
    }

    @Override // whc, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ix5 ix5Var = this.w;
        ix5Var.L1.setTranslationY(pl.M(64.0f) + pl.M(6.0f) + (ix5Var.t1 - ix5Var.r0));
        float f = ix5Var.e2 + ix5Var.k2;
        t8b t8bVar = ix5Var.p1;
        if (t8bVar.getVisibility() != 0) {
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
        t8bVar.setTranslationY(ix5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ix5 ix5Var = this.w;
        if (view != ix5Var.L1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, view.getY() - pl.M(4.0f), getMeasuredWidth(), view.getY() + ix5Var.a2 + 1.0f);
        canvas.drawColor(mo2.o(wtb.w0(null, wtb.d6, false), (int) (ix5Var.X1 * 255.0f)));
        int o = mo2.o(wtb.w0(null, wtb.d7, false), (int) (ix5Var.X1 * 255.0f));
        Paint paint = this.n;
        paint.setColor(o);
        canvas.drawRect(0.0f, view.getY() + ix5Var.a2, getMeasuredWidth(), view.getY() + ix5Var.a2 + 1.0f, paint);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ys9 ys9Var = this.s;
        if (ys9Var != null) {
            ((ckc) ys9Var.b).b = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new ys9(view);
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gd8 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final /* synthetic */ vn8 d;
    public final /* synthetic */ xub e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd8(xub xubVar, Context context, vn8 vn8Var) {
        super(context);
        this.e = xubVar;
        this.d = vn8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = xubVar.d1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        super.onDraw(canvas);
        xub xubVar = this.e;
        s0c s0cVar = xubVar.g1;
        Paint paint = xubVar.e1;
        Paint paint2 = xubVar.d1;
        Paint paint3 = xubVar.f1;
        barView = xubVar.getBarView();
        RectF rectF = cn.P;
        int left = barView.getLeft();
        id8 id8Var = xubVar.c1;
        rectF.set(cn.Y1(xubVar.j1, left, id8Var.getLeft()), cn.Y1(xubVar.j1, barView.getTop(), id8Var.getTop()), cn.Y1(xubVar.j1, barView.getRight(), id8Var.getRight()), cn.Y1(xubVar.j1, barView.getBottom(), id8Var.getBottom()));
        float Y1 = cn.Y1(xubVar.j1, cn.M(32.0f), cn.M(24.0f));
        canvas.drawRoundRect(rectF, Y1, Y1, xubVar.k1);
        if (barView.getChildCount() < 1 || xubVar.j1 == 1.0f) {
            return;
        }
        canvas.save();
        canvas.translate(barView.getLeft(), barView.getTop());
        View childAt = barView.getChildAt(0);
        if (barView instanceof ec8) {
            childAt = ((ec8) barView).getColorClickableView();
        }
        if (childAt.getAlpha() != 0.0f) {
            canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
            paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - xubVar.j1) * 255.0f));
            int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
            int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
            float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
            float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
            int i = s0cVar.a;
            int i2 = xubVar.D0;
            View view = childAt;
            if (i2 != -1) {
                ViewGroup viewGroup = i2 == 0 ? xubVar.O0 : i2 == 2 ? xubVar.P0 : null;
                View childAt2 = (viewGroup == null ? barView : viewGroup).getChildAt(0);
                if (viewGroup instanceof ec8) {
                    childAt2 = ((ec8) viewGroup).getColorClickableView();
                }
                x = cn.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), xubVar.E0);
                y = cn.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), xubVar.E0);
            }
            if (id8Var != null && id8Var.getChildCount() > 0) {
                View childAt3 = id8Var.getChildAt(0);
                x = cn.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (id8Var.getX() - barView.getLeft()), xubVar.j1);
                y = cn.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (id8Var.getY() - barView.getTop()), xubVar.j1);
                i = or2.f(xubVar.j1, s0cVar.a, this.d.b(0));
            }
            if (x != this.a || y != this.b) {
                this.a = x;
                this.b = y;
                paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
            }
            float min = (Math.min(width, height) / 2.0f) - cn.M(0.5f);
            if (id8Var != null && id8Var.getChildCount() > 0) {
                View childAt4 = id8Var.getChildAt(0);
                min = cn.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - cn.M(2.0f), xubVar.j1);
            }
            float f = min;
            rectF.set(x - f, y - f, x + f, y + f);
            canvas2 = canvas;
            canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
            paint.setColor(i);
            paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
            paint3.setColor(i);
            paint3.setAlpha((int) (view.getAlpha() * 255.0f));
            float M = f - cn.M(3.0f);
            if (id8Var != null && id8Var.getSelectedColorIndex() != 0) {
                M = cn.V1(f - cn.M(3.0f), cn.M(2.0f) + f, xubVar.j1);
            }
            xb8.I1(x, y, M, paint.getColor(), canvas2);
            if (id8Var != null && id8Var.getSelectedColorIndex() == 0) {
                paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * xubVar.j1));
                canvas2.drawCircle(x, y, dg9.d(1.0f, xubVar.j1, paint3.getStrokeWidth() + cn.M(3.0f), f), paint3);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        hd8 hd8Var = this.e.y0;
        if (hd8Var != null) {
            hd8Var.invalidate();
        }
    }
}

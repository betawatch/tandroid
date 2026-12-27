// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lb6 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final /* synthetic */ bs8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb6(bs8 bs8Var, Context context) {
        super(context);
        this.d = bs8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = bs8Var.m1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        super.onDraw(canvas);
        bs8 bs8Var = this.d;
        ezb ezbVar = bs8Var.p1;
        Paint paint = bs8Var.n1;
        Paint paint2 = bs8Var.m1;
        Paint paint3 = bs8Var.o1;
        barView = bs8Var.getBarView();
        Rect rect = an.Q;
        int left = barView.getLeft();
        bb6 bb6Var = bs8Var.l1;
        rect.set(an.Y1(bs8Var.s1, left, bb6Var.getLeft()), an.Y1(bs8Var.s1, barView.getTop(), bb6Var.getTop()), an.Y1(bs8Var.s1, barView.getRight(), bb6Var.getRight()), an.Y1(bs8Var.s1, barView.getBottom(), bb6Var.getBottom()));
        RectF rectF = an.P;
        rectF.set(rect);
        float Y1 = an.Y1(bs8Var.s1, an.M(32.0f), an.M(24.0f));
        if (bs8Var.L1 != null) {
            rect.inset(-an.M(4.0f), -an.M(4.0f));
            bs8Var.L1.s(Y1);
            bs8Var.L1.setBounds(rect);
            bs8Var.L1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, Y1, Y1, bs8Var.t1);
        }
        if (barView.getChildCount() < 1 || bs8Var.s1 == 1.0f) {
            return;
        }
        canvas.save();
        canvas.translate(barView.getLeft(), barView.getTop());
        View childAt = barView.getChildAt(0);
        if (barView instanceof ab8) {
            childAt = ((ab8) barView).getColorClickableView();
        }
        if (childAt.getAlpha() != 0.0f) {
            canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
            paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - bs8Var.s1) * 255.0f));
            int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
            int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
            float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
            float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
            int i = ezbVar.a;
            int i2 = bs8Var.L0;
            View view = childAt;
            if (i2 != -1) {
                ViewGroup viewGroup = i2 == 0 ? bs8Var.X0 : i2 == 2 ? bs8Var.Y0 : null;
                View childAt2 = (viewGroup == null ? barView : viewGroup).getChildAt(0);
                if (viewGroup instanceof ab8) {
                    childAt2 = ((ab8) viewGroup).getColorClickableView();
                }
                x = an.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), bs8Var.M0);
                y = an.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), bs8Var.M0);
            }
            if (bb6Var != null && bb6Var.getChildCount() > 0) {
                View childAt3 = bb6Var.getChildAt(0);
                x = an.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (bb6Var.getX() - barView.getLeft()), bs8Var.s1);
                y = an.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (bb6Var.getY() - barView.getTop()), bs8Var.s1);
                i = fr2.f(bs8Var.s1, ezbVar.a, bs8Var.A1.b(0));
            }
            float f = x;
            float f2 = y;
            if (f != this.a || f2 != this.b) {
                this.a = f;
                this.b = f2;
                paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
            }
            float min = (Math.min(width, height) / 2.0f) - an.M(0.5f);
            if (bb6Var != null && bb6Var.getChildCount() > 0) {
                View childAt4 = bb6Var.getChildAt(0);
                min = an.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - an.M(2.0f), bs8Var.s1);
            }
            float f3 = min;
            rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
            canvas2 = canvas;
            canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
            paint.setColor(i);
            paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
            paint3.setColor(i);
            paint3.setAlpha((int) (view.getAlpha() * 255.0f));
            float M = f3 - an.M(3.0f);
            if (bb6Var != null && bb6Var.getSelectedColorIndex() != 0) {
                M = an.V1(f3 - an.M(3.0f), an.M(2.0f) + f3, bs8Var.s1);
            }
            ta8.J1(f, f2, M, paint.getColor(), canvas2);
            if (bb6Var != null && bb6Var.getSelectedColorIndex() == 0) {
                paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * bs8Var.s1));
                canvas2.drawCircle(f, f2, dd9.d(1.0f, bs8Var.s1, paint3.getStrokeWidth() + an.M(3.0f), f3), paint3);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        kb6 kb6Var = this.d.H0;
        if (kb6Var != null) {
            kb6Var.invalidate();
        }
    }
}

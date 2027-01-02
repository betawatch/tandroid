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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c06 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final /* synthetic */ ue8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c06(ue8 ue8Var, Context context) {
        super(context);
        this.d = ue8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = ue8Var.m1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        super.onDraw(canvas);
        ue8 ue8Var = this.d;
        ceb cebVar = ue8Var.p1;
        Paint paint = ue8Var.n1;
        Paint paint2 = ue8Var.m1;
        Paint paint3 = ue8Var.o1;
        barView = ue8Var.getBarView();
        Rect rect = pm.Q;
        int left = barView.getLeft();
        uz5 uz5Var = ue8Var.l1;
        rect.set(pm.Y1(ue8Var.s1, left, uz5Var.getLeft()), pm.Y1(ue8Var.s1, barView.getTop(), uz5Var.getTop()), pm.Y1(ue8Var.s1, barView.getRight(), uz5Var.getRight()), pm.Y1(ue8Var.s1, barView.getBottom(), uz5Var.getBottom()));
        RectF rectF = pm.P;
        rectF.set(rect);
        float Y1 = pm.Y1(ue8Var.s1, pm.M(32.0f), pm.M(24.0f));
        if (ue8Var.L1 != null) {
            rect.inset(-pm.M(4.0f), -pm.M(4.0f));
            ue8Var.L1.s(Y1);
            ue8Var.L1.setBounds(rect);
            ue8Var.L1.draw(canvas);
        } else {
            canvas.drawRoundRect(rectF, Y1, Y1, ue8Var.t1);
        }
        if (barView.getChildCount() < 1 || ue8Var.s1 == 1.0f) {
            return;
        }
        canvas.save();
        canvas.translate(barView.getLeft(), barView.getTop());
        View childAt = barView.getChildAt(0);
        if (barView instanceof zy7) {
            childAt = ((zy7) barView).getColorClickableView();
        }
        if (childAt.getAlpha() != 0.0f) {
            canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
            paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - ue8Var.s1) * 255.0f));
            int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
            int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
            float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
            float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
            int i = cebVar.a;
            int i2 = ue8Var.L0;
            View view = childAt;
            if (i2 != -1) {
                ViewGroup viewGroup = i2 == 0 ? ue8Var.X0 : i2 == 2 ? ue8Var.Y0 : null;
                View childAt2 = (viewGroup == null ? barView : viewGroup).getChildAt(0);
                if (viewGroup instanceof zy7) {
                    childAt2 = ((zy7) viewGroup).getColorClickableView();
                }
                x = pm.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), ue8Var.M0);
                y = pm.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), ue8Var.M0);
            }
            if (uz5Var != null && uz5Var.getChildCount() > 0) {
                View childAt3 = uz5Var.getChildAt(0);
                x = pm.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (uz5Var.getX() - barView.getLeft()), ue8Var.s1);
                y = pm.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (uz5Var.getY() - barView.getTop()), ue8Var.s1);
                i = im2.f(ue8Var.s1, cebVar.a, ue8Var.A1.b(0));
            }
            float f = x;
            float f2 = y;
            if (f != this.a || f2 != this.b) {
                this.a = f;
                this.b = f2;
                paint2.setShader(new SweepGradient(f, f2, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
            }
            float min = (Math.min(width, height) / 2.0f) - pm.M(0.5f);
            if (uz5Var != null && uz5Var.getChildCount() > 0) {
                View childAt4 = uz5Var.getChildAt(0);
                min = pm.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - pm.M(2.0f), ue8Var.s1);
            }
            float f3 = min;
            rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
            canvas2 = canvas;
            canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
            paint.setColor(i);
            paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
            paint3.setColor(i);
            paint3.setAlpha((int) (view.getAlpha() * 255.0f));
            float M = f3 - pm.M(3.0f);
            if (uz5Var != null && uz5Var.getSelectedColorIndex() != 0) {
                M = pm.V1(f3 - pm.M(3.0f), pm.M(2.0f) + f3, ue8Var.s1);
            }
            sy7.J1(f, f2, M, paint.getColor(), canvas2);
            if (uz5Var != null && uz5Var.getSelectedColorIndex() == 0) {
                paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * ue8Var.s1));
                canvas2.drawCircle(f, f2, s98.t(1.0f, ue8Var.s1, paint3.getStrokeWidth() + pm.M(3.0f), f3), paint3);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        b06 b06Var = this.d.H0;
        if (b06Var != null) {
            b06Var.invalidate();
        }
    }
}

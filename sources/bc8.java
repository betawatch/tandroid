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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bc8 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final /* synthetic */ rm8 d;
    public final /* synthetic */ rtb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc8(rtb rtbVar, Context context, rm8 rm8Var) {
        super(context);
        this.e = rtbVar;
        this.d = rm8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = rtbVar.d1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        super.onDraw(canvas);
        rtb rtbVar = this.e;
        ezb ezbVar = rtbVar.g1;
        Paint paint = rtbVar.e1;
        Paint paint2 = rtbVar.d1;
        Paint paint3 = rtbVar.f1;
        barView = rtbVar.getBarView();
        RectF rectF = an.P;
        int left = barView.getLeft();
        dc8 dc8Var = rtbVar.c1;
        rectF.set(an.Y1(rtbVar.j1, left, dc8Var.getLeft()), an.Y1(rtbVar.j1, barView.getTop(), dc8Var.getTop()), an.Y1(rtbVar.j1, barView.getRight(), dc8Var.getRight()), an.Y1(rtbVar.j1, barView.getBottom(), dc8Var.getBottom()));
        float Y1 = an.Y1(rtbVar.j1, an.M(32.0f), an.M(24.0f));
        canvas.drawRoundRect(rectF, Y1, Y1, rtbVar.k1);
        if (barView.getChildCount() < 1 || rtbVar.j1 == 1.0f) {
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
            paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - rtbVar.j1) * 255.0f));
            int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
            int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
            float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
            float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
            int i = ezbVar.a;
            int i2 = rtbVar.D0;
            View view = childAt;
            if (i2 != -1) {
                ViewGroup viewGroup = i2 == 0 ? rtbVar.O0 : i2 == 2 ? rtbVar.P0 : null;
                View childAt2 = (viewGroup == null ? barView : viewGroup).getChildAt(0);
                if (viewGroup instanceof ab8) {
                    childAt2 = ((ab8) viewGroup).getColorClickableView();
                }
                x = an.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), rtbVar.E0);
                y = an.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), rtbVar.E0);
            }
            if (dc8Var != null && dc8Var.getChildCount() > 0) {
                View childAt3 = dc8Var.getChildAt(0);
                x = an.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (dc8Var.getX() - barView.getLeft()), rtbVar.j1);
                y = an.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (dc8Var.getY() - barView.getTop()), rtbVar.j1);
                i = fr2.f(rtbVar.j1, ezbVar.a, this.d.b(0));
            }
            if (x != this.a || y != this.b) {
                this.a = x;
                this.b = y;
                paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
            }
            float min = (Math.min(width, height) / 2.0f) - an.M(0.5f);
            if (dc8Var != null && dc8Var.getChildCount() > 0) {
                View childAt4 = dc8Var.getChildAt(0);
                min = an.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - an.M(2.0f), rtbVar.j1);
            }
            float f = min;
            rectF.set(x - f, y - f, x + f, y + f);
            canvas2 = canvas;
            canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
            paint.setColor(i);
            paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
            paint3.setColor(i);
            paint3.setAlpha((int) (view.getAlpha() * 255.0f));
            float M = f - an.M(3.0f);
            if (dc8Var != null && dc8Var.getSelectedColorIndex() != 0) {
                M = an.V1(f - an.M(3.0f), an.M(2.0f) + f, rtbVar.j1);
            }
            ta8.J1(x, y, M, paint.getColor(), canvas2);
            if (dc8Var != null && dc8Var.getSelectedColorIndex() == 0) {
                paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * rtbVar.j1));
                canvas2.drawCircle(x, y, dd9.d(1.0f, rtbVar.j1, paint3.getStrokeWidth() + an.M(3.0f), f), paint3);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        cc8 cc8Var = this.e.y0;
        if (cc8Var != null) {
            cc8Var.invalidate();
        }
    }
}

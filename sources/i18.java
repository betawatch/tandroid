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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class i18 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final /* synthetic */ kb8 d;
    public final /* synthetic */ zfb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i18(zfb zfbVar, Context context, kb8 kb8Var) {
        super(context);
        this.e = zfbVar;
        this.d = kb8Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = zfbVar.n1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        super.onDraw(canvas);
        zfb zfbVar = this.e;
        llb llbVar = zfbVar.q1;
        Paint paint = zfbVar.o1;
        Paint paint2 = zfbVar.n1;
        Paint paint3 = zfbVar.p1;
        barView = zfbVar.getBarView();
        RectF rectF = gl.P;
        int left = barView.getLeft();
        w08 w08Var = zfbVar.m1;
        rectF.set(gl.V1(zfbVar.t1, left, w08Var.getLeft()), gl.V1(zfbVar.t1, barView.getTop(), w08Var.getTop()), gl.V1(zfbVar.t1, barView.getRight(), w08Var.getRight()), gl.V1(zfbVar.t1, barView.getBottom(), w08Var.getBottom()));
        float V1 = gl.V1(zfbVar.t1, gl.M(32.0f), gl.M(24.0f));
        canvas.drawRoundRect(rectF, V1, V1, zfbVar.u1);
        if (barView.getChildCount() < 1 || zfbVar.t1 == 1.0f) {
            return;
        }
        canvas.save();
        canvas.translate(barView.getLeft(), barView.getTop());
        View childAt = barView.getChildAt(0);
        if (barView instanceof vz7) {
            childAt = ((vz7) barView).getColorClickableView();
        }
        if (childAt.getAlpha() != 0.0f) {
            canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
            paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - zfbVar.t1) * 255.0f));
            int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
            int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
            float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
            float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
            int i = llbVar.a;
            int i2 = zfbVar.P0;
            View view = childAt;
            if (i2 != -1) {
                ViewGroup viewGroup = i2 == 0 ? zfbVar.a1 : i2 == 2 ? zfbVar.b1 : null;
                View childAt2 = (viewGroup == null ? barView : viewGroup).getChildAt(0);
                if (viewGroup instanceof vz7) {
                    childAt2 = ((vz7) viewGroup).getColorClickableView();
                }
                x = gl.S1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), zfbVar.Q0);
                y = gl.S1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), zfbVar.Q0);
            }
            if (w08Var != null && w08Var.getChildCount() > 0) {
                View childAt3 = w08Var.getChildAt(0);
                x = gl.S1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (w08Var.getX() - barView.getLeft()), zfbVar.t1);
                y = gl.S1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (w08Var.getY() - barView.getTop()), zfbVar.t1);
                i = yn2.f(zfbVar.t1, llbVar.a, this.d.b(0));
            }
            if (x != this.a || y != this.b) {
                this.a = x;
                this.b = y;
                paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
            }
            float min = (Math.min(width, height) / 2.0f) - gl.M(0.5f);
            if (w08Var != null && w08Var.getChildCount() > 0) {
                View childAt4 = w08Var.getChildAt(0);
                min = gl.S1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - gl.M(2.0f), zfbVar.t1);
            }
            float f = min;
            rectF.set(x - f, y - f, x + f, y + f);
            canvas2 = canvas;
            canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
            paint.setColor(i);
            paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
            paint3.setColor(i);
            paint3.setAlpha((int) (view.getAlpha() * 255.0f));
            float M = f - gl.M(3.0f);
            if (w08Var != null && w08Var.getSelectedColorIndex() != 0) {
                M = gl.S1(f - gl.M(3.0f), gl.M(2.0f) + f, zfbVar.t1);
            }
            oz7.G1(x, y, M, paint.getColor(), canvas2);
            if (w08Var != null && w08Var.getSelectedColorIndex() == 0) {
                paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * zfbVar.t1));
                canvas2.drawCircle(x, y, rw6.B(1.0f, zfbVar.t1, paint3.getStrokeWidth() + gl.M(3.0f), f), paint3);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        v08 v08Var = this.e.K0;
        if (v08Var != null) {
            v08Var.invalidate();
        }
    }
}

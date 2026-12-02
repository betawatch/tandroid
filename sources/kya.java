// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kya extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ xza d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kya(xza xzaVar, Context context) {
        super(context);
        this.d = xzaVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        xza xzaVar = this.d;
        return (xzaVar.S2.a(3) * xzaVar.u2.getMeasuredHeight()) + (xzaVar.S2.a(2) * xzaVar.s2.getMeasuredHeight()) + (xzaVar.S2.a(1) * xzaVar.j2.getMeasuredHeight()) + (xzaVar.S2.a(0) * xzaVar.X1.getMeasuredHeight()) + xzaVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        zya zyaVar;
        float max = Math.max(0.0f, getHeight() - a());
        xza xzaVar = this.d;
        ub9 ub9Var = xzaVar.j1;
        int childCount = ub9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ub9Var.getChildAt(childCount);
            ub9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                }
                if (S == 1) {
                    max = childAt.getY();
                    break;
                }
                if (S == 0) {
                    max = childAt.getY() - xzaVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (xzaVar.S2.a(4) * xzaVar.K()) + max;
        Float f = xzaVar.R2;
        return (f == null || (zyaVar = xzaVar.S2) == null || zyaVar.c >= 1.0f) ? a : gl.S1(f.floatValue(), a, xzaVar.S2.c);
    }

    public final void c() {
        float b = b();
        xza xzaVar = this.d;
        iya iyaVar = xzaVar.V1;
        iyaVar.setTranslationY(b - iyaVar.getHeight());
        float l = Utilities.l(gl.y1(b - iyaVar.getHeight(), 0.0f, gl.M(32.0f)));
        iyaVar.setAlpha(xzaVar.S2.a(0) * l);
        iyaVar.setScaleX(gl.S1(0.5f, 1.0f, l));
        iyaVar.setScaleY(gl.S1(0.5f, 1.0f, l));
        tza tzaVar = xzaVar.W1;
        tzaVar.setTranslationY(b);
        xzaVar.X1.setTranslationY(tzaVar.getRealHeight() + b);
        xzaVar.j2.setTranslationY(tzaVar.getRealHeight() + b);
        xzaVar.s2.setTranslationY(tzaVar.getRealHeight() + b);
        xzaVar.u2.setTranslationY(tzaVar.getRealHeight() + b);
        FrameLayout frameLayout = xzaVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - gl.n);
        }
        gl.S3(xzaVar.f2, xzaVar.j1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xza xzaVar = this.d;
        vy0 vy0Var = xzaVar.k1;
        FrameLayout frameLayout = xzaVar.c2;
        xzaVar.M0(canvas, this);
        canvas.save();
        float b = b();
        float M = gl.M(12.0f);
        RectF rectF = this.a;
        rectF.set(xzaVar.s0, b, getWidth() - xzaVar.s0, getHeight() + M);
        int v0 = etb.v0(etb.h5, xzaVar.H0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(xzaVar.s0, getHeight() - getPaddingBottom(), getWidth() - xzaVar.s0, getHeight(), paint);
            paint.setAlpha(or7.d4);
        }
        c();
        canvas.restore();
        if (vy0Var != null && vy0Var.getVisibility() == 0 && vy0Var.getAlpha() > 0.0f) {
            if (vy0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(vy0Var.getX(), vy0Var.getY(), vy0Var.getMeasuredWidth() + vy0Var.getX(), vy0Var.getMeasuredHeight() + vy0Var.getY(), (int) (vy0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(vy0Var.getX(), vy0Var.getY(), vy0Var.getX() + vy0Var.getMeasuredWidth(), vy0Var.getY() + vy0Var.getMeasuredHeight());
            }
            canvas.translate(vy0Var.getX(), vy0Var.getY());
            vy0Var.draw(canvas);
            canvas.restore();
        }
        xzaVar.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            xza xzaVar = this.d;
            if (xzaVar.b.isAttachedToWindow()) {
                xzaVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xza xzaVar = this.d;
        if (view == xzaVar.k1) {
            return false;
        }
        if (view == xzaVar.V1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipPath(this.c);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xza xzaVar = this.d;
        FrameLayout frameLayout = xzaVar.e2;
        zx0 zx0Var = xzaVar.K2;
        if (zx0Var != null) {
            zx0Var.H(xzaVar.W1.getFinalHeight(), xzaVar.k1() + ((xzaVar.S2.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        xzaVar.J1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        xza xzaVar = this.d;
        FrameLayout frameLayout = xzaVar.e2;
        int K = xzaVar.K();
        int i3 = 0;
        setPadding(0, 0, 0, K);
        tza tzaVar = xzaVar.W1;
        tzaVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        xzaVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof kj5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(gl.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == xzaVar.j1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - K, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        zx0 zx0Var = xzaVar.K2;
        if (zx0Var != null) {
            int finalHeight = tzaVar.getFinalHeight();
            int k1 = xzaVar.k1();
            if (xzaVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            zx0Var.H(finalHeight, k1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - gl.n);
        }
    }
}

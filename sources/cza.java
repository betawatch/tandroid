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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cza extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ p0b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cza(p0b p0bVar, Context context) {
        super(context);
        this.d = p0bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        p0b p0bVar = this.d;
        return (p0bVar.S2.a(3) * p0bVar.u2.getMeasuredHeight()) + (p0bVar.S2.a(2) * p0bVar.s2.getMeasuredHeight()) + (p0bVar.S2.a(1) * p0bVar.j2.getMeasuredHeight()) + (p0bVar.S2.a(0) * p0bVar.X1.getMeasuredHeight()) + p0bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        rza rzaVar;
        float max = Math.max(0.0f, getHeight() - a());
        p0b p0bVar = this.d;
        lc9 lc9Var = p0bVar.j1;
        int childCount = lc9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = lc9Var.getChildAt(childCount);
            lc9Var.getClass();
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
                    max = childAt.getY() - p0bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (p0bVar.S2.a(4) * p0bVar.K()) + max;
        Float f = p0bVar.R2;
        return (f == null || (rzaVar = p0bVar.S2) == null || rzaVar.c >= 1.0f) ? a : ol.S1(f.floatValue(), a, p0bVar.S2.c);
    }

    public final void c() {
        float b = b();
        p0b p0bVar = this.d;
        aza azaVar = p0bVar.V1;
        azaVar.setTranslationY(b - azaVar.getHeight());
        float l = Utilities.l(ol.y1(b - azaVar.getHeight(), 0.0f, ol.M(32.0f)));
        azaVar.setAlpha(p0bVar.S2.a(0) * l);
        azaVar.setScaleX(ol.S1(0.5f, 1.0f, l));
        azaVar.setScaleY(ol.S1(0.5f, 1.0f, l));
        l0b l0bVar = p0bVar.W1;
        l0bVar.setTranslationY(b);
        p0bVar.X1.setTranslationY(l0bVar.getRealHeight() + b);
        p0bVar.j2.setTranslationY(l0bVar.getRealHeight() + b);
        p0bVar.s2.setTranslationY(l0bVar.getRealHeight() + b);
        p0bVar.u2.setTranslationY(l0bVar.getRealHeight() + b);
        FrameLayout frameLayout = p0bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - ol.n);
        }
        ol.S3(p0bVar.f2, p0bVar.j1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        p0b p0bVar = this.d;
        hz0 hz0Var = p0bVar.k1;
        FrameLayout frameLayout = p0bVar.c2;
        p0bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        float M = ol.M(12.0f);
        RectF rectF = this.a;
        rectF.set(p0bVar.s0, b, getWidth() - p0bVar.s0, getHeight() + M);
        int v0 = wtb.v0(wtb.h5, p0bVar.H0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(p0bVar.s0, getHeight() - getPaddingBottom(), getWidth() - p0bVar.s0, getHeight(), paint);
            paint.setAlpha(ds7.d4);
        }
        c();
        canvas.restore();
        if (hz0Var != null && hz0Var.getVisibility() == 0 && hz0Var.getAlpha() > 0.0f) {
            if (hz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(hz0Var.getX(), hz0Var.getY(), hz0Var.getMeasuredWidth() + hz0Var.getX(), hz0Var.getMeasuredHeight() + hz0Var.getY(), (int) (hz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(hz0Var.getX(), hz0Var.getY(), hz0Var.getX() + hz0Var.getMeasuredWidth(), hz0Var.getY() + hz0Var.getMeasuredHeight());
            }
            canvas.translate(hz0Var.getX(), hz0Var.getY());
            hz0Var.draw(canvas);
            canvas.restore();
        }
        p0bVar.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            p0b p0bVar = this.d;
            if (p0bVar.b.isAttachedToWindow()) {
                p0bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p0b p0bVar = this.d;
        if (view == p0bVar.k1) {
            return false;
        }
        if (view == p0bVar.V1) {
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
        p0b p0bVar = this.d;
        FrameLayout frameLayout = p0bVar.e2;
        ly0 ly0Var = p0bVar.K2;
        if (ly0Var != null) {
            ly0Var.H(p0bVar.W1.getFinalHeight(), p0bVar.k1() + ((p0bVar.S2.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        p0bVar.J1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        p0b p0bVar = this.d;
        FrameLayout frameLayout = p0bVar.e2;
        int K = p0bVar.K();
        int i3 = 0;
        setPadding(0, 0, 0, K);
        l0b l0bVar = p0bVar.W1;
        l0bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        p0bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof ek5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(ol.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == p0bVar.j1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - K, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        ly0 ly0Var = p0bVar.K2;
        if (ly0Var != null) {
            int finalHeight = l0bVar.getFinalHeight();
            int k1 = p0bVar.k1();
            if (p0bVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            ly0Var.H(finalHeight, k1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - ol.n);
        }
    }
}

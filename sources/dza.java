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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dza extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ q0b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dza(q0b q0bVar, Context context) {
        super(context);
        this.d = q0bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        q0b q0bVar = this.d;
        return (q0bVar.S2.a(3) * q0bVar.u2.getMeasuredHeight()) + (q0bVar.S2.a(2) * q0bVar.s2.getMeasuredHeight()) + (q0bVar.S2.a(1) * q0bVar.j2.getMeasuredHeight()) + (q0bVar.S2.a(0) * q0bVar.X1.getMeasuredHeight()) + q0bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        sza szaVar;
        float max = Math.max(0.0f, getHeight() - a());
        q0b q0bVar = this.d;
        mc9 mc9Var = q0bVar.j1;
        int childCount = mc9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = mc9Var.getChildAt(childCount);
            mc9Var.getClass();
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
                    max = childAt.getY() - q0bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (q0bVar.S2.a(4) * q0bVar.K()) + max;
        Float f = q0bVar.R2;
        return (f == null || (szaVar = q0bVar.S2) == null || szaVar.c >= 1.0f) ? a : ol.S1(f.floatValue(), a, q0bVar.S2.c);
    }

    public final void c() {
        float b = b();
        q0b q0bVar = this.d;
        bza bzaVar = q0bVar.V1;
        bzaVar.setTranslationY(b - bzaVar.getHeight());
        float l = Utilities.l(ol.y1(b - bzaVar.getHeight(), 0.0f, ol.M(32.0f)));
        bzaVar.setAlpha(q0bVar.S2.a(0) * l);
        bzaVar.setScaleX(ol.S1(0.5f, 1.0f, l));
        bzaVar.setScaleY(ol.S1(0.5f, 1.0f, l));
        m0b m0bVar = q0bVar.W1;
        m0bVar.setTranslationY(b);
        q0bVar.X1.setTranslationY(m0bVar.getRealHeight() + b);
        q0bVar.j2.setTranslationY(m0bVar.getRealHeight() + b);
        q0bVar.s2.setTranslationY(m0bVar.getRealHeight() + b);
        q0bVar.u2.setTranslationY(m0bVar.getRealHeight() + b);
        FrameLayout frameLayout = q0bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - ol.n);
        }
        ol.S3(q0bVar.f2, q0bVar.j1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        q0b q0bVar = this.d;
        hz0 hz0Var = q0bVar.k1;
        FrameLayout frameLayout = q0bVar.c2;
        q0bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        float M = ol.M(12.0f);
        RectF rectF = this.a;
        rectF.set(q0bVar.s0, b, getWidth() - q0bVar.s0, getHeight() + M);
        int v0 = xtb.v0(xtb.h5, q0bVar.H0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(q0bVar.s0, getHeight() - getPaddingBottom(), getWidth() - q0bVar.s0, getHeight(), paint);
            paint.setAlpha(es7.d4);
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
        q0bVar.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            q0b q0bVar = this.d;
            if (q0bVar.b.isAttachedToWindow()) {
                q0bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        q0b q0bVar = this.d;
        if (view == q0bVar.k1) {
            return false;
        }
        if (view == q0bVar.V1) {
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
        q0b q0bVar = this.d;
        FrameLayout frameLayout = q0bVar.e2;
        ly0 ly0Var = q0bVar.K2;
        if (ly0Var != null) {
            ly0Var.H(q0bVar.W1.getFinalHeight(), q0bVar.k1() + ((q0bVar.S2.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        q0bVar.J1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        q0b q0bVar = this.d;
        FrameLayout frameLayout = q0bVar.e2;
        int K = q0bVar.K();
        int i3 = 0;
        setPadding(0, 0, 0, K);
        m0b m0bVar = q0bVar.W1;
        m0bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        q0bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof fk5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(ol.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == q0bVar.j1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - K, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        ly0 ly0Var = q0bVar.K2;
        if (ly0Var != null) {
            int finalHeight = m0bVar.getFinalHeight();
            int k1 = q0bVar.k1();
            if (q0bVar.S2.d(1) && frameLayout.getVisibility() == 0) {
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

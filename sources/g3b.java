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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g3b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ v4b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3b(v4b v4bVar, Context context) {
        super(context);
        this.d = v4bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        v4b v4bVar = this.d;
        return (v4bVar.W2.a(3) * v4bVar.x2.getMeasuredHeight()) + (v4bVar.W2.a(2) * v4bVar.v2.getMeasuredHeight()) + (v4bVar.W2.a(1) * v4bVar.m2.getMeasuredHeight()) + (v4bVar.W2.a(0) * v4bVar.X1.getMeasuredHeight()) + v4bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        w3b w3bVar;
        float max = Math.max(0.0f, getHeight() - a());
        v4b v4bVar = this.d;
        gg9 gg9Var = v4bVar.j1;
        int childCount = gg9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = gg9Var.getChildAt(childCount);
            gg9Var.getClass();
            int T = RecyclerView.T(childAt);
            if (T >= 0) {
                if (T == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                }
                if (T == 1) {
                    max = childAt.getY();
                    break;
                }
                if (T == 0) {
                    max = childAt.getY() - v4bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (v4bVar.W2.a(4) * v4bVar.K()) + max;
        Float f = v4bVar.V2;
        return (f == null || (w3bVar = v4bVar.W2) == null || w3bVar.c >= 1.0f) ? a : bm.U1(f.floatValue(), a, v4bVar.W2.c);
    }

    public final void c() {
        float b = b();
        v4b v4bVar = this.d;
        e3b e3bVar = v4bVar.V1;
        e3bVar.setTranslationY(b - e3bVar.getHeight());
        float l = Utilities.l(bm.A1(b - e3bVar.getHeight(), 0.0f, bm.M(32.0f)));
        e3bVar.setAlpha(v4bVar.W2.a(0) * l);
        e3bVar.setScaleX(bm.U1(0.5f, 1.0f, l));
        e3bVar.setScaleY(bm.U1(0.5f, 1.0f, l));
        r4b r4bVar = v4bVar.W1;
        r4bVar.setTranslationY(b);
        v4bVar.X1.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.m2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.v2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.x2.setTranslationY(r4bVar.getRealHeight() + b);
        FrameLayout frameLayout = v4bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - bm.n);
        }
        bm.U3(v4bVar.i2, v4bVar.j1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v4b v4bVar = this.d;
        sz0 sz0Var = v4bVar.k1;
        FrameLayout frameLayout = v4bVar.f2;
        v4bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        r4b r4bVar = v4bVar.W1;
        float M = bm.M((r4bVar == null || !r4bVar.P) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(v4bVar.s0, b, getWidth() - v4bVar.s0, getHeight() + M);
        int u0 = gyb.u0(gyb.b5, v4bVar.H0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(v4bVar.s0, getHeight() - getPaddingBottom(), getWidth() - v4bVar.s0, getHeight(), paint);
            paint.setAlpha(uv7.d4);
        }
        c();
        canvas.restore();
        if (sz0Var != null && sz0Var.getVisibility() == 0 && sz0Var.getAlpha() > 0.0f) {
            if (sz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(sz0Var.getX(), sz0Var.getY(), sz0Var.getMeasuredWidth() + sz0Var.getX(), sz0Var.getMeasuredHeight() + sz0Var.getY(), (int) (sz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(sz0Var.getX(), sz0Var.getY(), sz0Var.getX() + sz0Var.getMeasuredWidth(), sz0Var.getY() + sz0Var.getMeasuredHeight());
            }
            canvas.translate(sz0Var.getX(), sz0Var.getY());
            sz0Var.draw(canvas);
            canvas.restore();
        }
        v4bVar.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            v4b v4bVar = this.d;
            if (v4bVar.b.isAttachedToWindow()) {
                v4bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v4b v4bVar = this.d;
        if (view == v4bVar.k1) {
            return false;
        }
        if (view == v4bVar.V1) {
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
        v4b v4bVar = this.d;
        FrameLayout frameLayout = v4bVar.h2;
        wy0 wy0Var = v4bVar.O2;
        if (wy0Var != null) {
            wy0Var.H(v4bVar.W1.getFinalHeight(), v4bVar.l1() + ((v4bVar.W2.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        v4bVar.L1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v4b v4bVar = this.d;
        FrameLayout frameLayout = v4bVar.h2;
        int K = v4bVar.K();
        int i3 = 0;
        setPadding(0, 0, 0, K);
        r4b r4bVar = v4bVar.W1;
        r4bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        v4bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof xm5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == v4bVar.j1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - K, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        wy0 wy0Var = v4bVar.O2;
        if (wy0Var != null) {
            int finalHeight = r4bVar.getFinalHeight();
            int l1 = v4bVar.l1();
            if (v4bVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            wy0Var.H(finalHeight, l1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - bm.n);
        }
    }
}

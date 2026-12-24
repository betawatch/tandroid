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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class a5b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ o6b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5b(o6b o6bVar, Context context) {
        super(context);
        this.d = o6bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        o6b o6bVar = this.d;
        return (o6bVar.Z2.a(3) * o6bVar.x2.getMeasuredHeight()) + (o6bVar.Z2.a(2) * o6bVar.v2.getMeasuredHeight()) + (o6bVar.Z2.a(1) * o6bVar.m2.getMeasuredHeight()) + (o6bVar.Z2.a(0) * o6bVar.X1.getMeasuredHeight()) + o6bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        q5b q5bVar;
        float max = Math.max(0.0f, getHeight() - a());
        o6b o6bVar = this.d;
        bi9 bi9Var = o6bVar.j1;
        int childCount = bi9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = bi9Var.getChildAt(childCount);
            bi9Var.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                if (U == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                }
                if (U == 1) {
                    max = childAt.getY();
                    break;
                }
                if (U == 0) {
                    max = childAt.getY() - o6bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (o6bVar.Z2.a(4) * o6bVar.J()) + max;
        Float f = o6bVar.Y2;
        return (f == null || (q5bVar = o6bVar.Z2) == null || q5bVar.c >= 1.0f) ? a : bm.V1(f.floatValue(), a, o6bVar.Z2.c);
    }

    public final void c() {
        float b = b();
        o6b o6bVar = this.d;
        y4b y4bVar = o6bVar.V1;
        y4bVar.setTranslationY(b - y4bVar.getHeight());
        float l = Utilities.l(bm.B1(b - y4bVar.getHeight(), 0.0f, bm.M(32.0f)));
        y4bVar.setAlpha(o6bVar.Z2.a(0) * l);
        y4bVar.setScaleX(bm.V1(0.5f, 1.0f, l));
        y4bVar.setScaleY(bm.V1(0.5f, 1.0f, l));
        k6b k6bVar = o6bVar.W1;
        k6bVar.setTranslationY(b);
        o6bVar.X1.setTranslationY(k6bVar.getRealHeight() + b);
        o6bVar.m2.setTranslationY(k6bVar.getRealHeight() + b);
        o6bVar.v2.setTranslationY(k6bVar.getRealHeight() + b);
        o6bVar.x2.setTranslationY(k6bVar.getRealHeight() + b);
        FrameLayout frameLayout = o6bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - bm.n);
        }
        bm.V3(o6bVar.i2, o6bVar.j1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        o6b o6bVar = this.d;
        oz0 oz0Var = o6bVar.k1;
        FrameLayout frameLayout = o6bVar.f2;
        o6bVar.N0(canvas, this);
        canvas.save();
        float b = b();
        k6b k6bVar = o6bVar.W1;
        float M = bm.M((k6bVar == null || !k6bVar.P) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(o6bVar.s0, b, getWidth() - o6bVar.s0, getHeight() + M);
        int u0 = p0c.u0(p0c.b5, o6bVar.H0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(o6bVar.s0, getHeight() - getPaddingBottom(), getWidth() - o6bVar.s0, getHeight(), paint);
            paint.setAlpha(xw7.d4);
        }
        c();
        canvas.restore();
        if (oz0Var != null && oz0Var.getVisibility() == 0 && oz0Var.getAlpha() > 0.0f) {
            if (oz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(oz0Var.getX(), oz0Var.getY(), oz0Var.getMeasuredWidth() + oz0Var.getX(), oz0Var.getMeasuredHeight() + oz0Var.getY(), (int) (oz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(oz0Var.getX(), oz0Var.getY(), oz0Var.getX() + oz0Var.getMeasuredWidth(), oz0Var.getY() + oz0Var.getMeasuredHeight());
            }
            canvas.translate(oz0Var.getX(), oz0Var.getY());
            oz0Var.draw(canvas);
            canvas.restore();
        }
        o6bVar.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            o6b o6bVar = this.d;
            if (o6bVar.b.isAttachedToWindow()) {
                o6bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o6b o6bVar = this.d;
        if (view == o6bVar.k1) {
            return false;
        }
        if (view == o6bVar.V1) {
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
        o6b o6bVar = this.d;
        FrameLayout frameLayout = o6bVar.h2;
        sy0 sy0Var = o6bVar.P2;
        if (sy0Var != null) {
            sy0Var.H(o6bVar.W1.getFinalHeight(), o6bVar.o1() + ((o6bVar.Z2.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        o6bVar.O1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        o6b o6bVar = this.d;
        FrameLayout frameLayout = o6bVar.h2;
        int J = o6bVar.J();
        int i3 = 0;
        setPadding(0, 0, 0, J);
        k6b k6bVar = o6bVar.W1;
        k6bVar.N.setPadding(0, 0, 0, J);
        int size = View.MeasureSpec.getSize(i2);
        o6bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof in5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == o6bVar.j1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - J, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        sy0 sy0Var = o6bVar.P2;
        if (sy0Var != null) {
            int finalHeight = k6bVar.getFinalHeight();
            int o1 = o6bVar.o1();
            if (o6bVar.Z2.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            sy0Var.H(finalHeight, o1 + i3);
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

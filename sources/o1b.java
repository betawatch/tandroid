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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o1b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ c3b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1b(c3b c3bVar, Context context) {
        super(context);
        this.d = c3bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        c3b c3bVar = this.d;
        return (c3bVar.c3.a(3) * c3bVar.A2.getMeasuredHeight()) + (c3bVar.c3.a(2) * c3bVar.y2.getMeasuredHeight()) + (c3bVar.c3.a(1) * c3bVar.p2.getMeasuredHeight()) + (c3bVar.c3.a(0) * c3bVar.a2.getMeasuredHeight()) + c3bVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        e2b e2bVar;
        float max = Math.max(0.0f, getHeight() - a());
        c3b c3bVar = this.d;
        kf9 kf9Var = c3bVar.m1;
        int childCount = kf9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = kf9Var.getChildAt(childCount);
            kf9Var.getClass();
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
                    max = childAt.getY() - c3bVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (c3bVar.c3.a(4) * c3bVar.J()) + max;
        Float f = c3bVar.b3;
        return (f == null || (e2bVar = c3bVar.c3) == null || e2bVar.c >= 1.0f) ? a : nm.V1(f.floatValue(), a, c3bVar.c3.c);
    }

    public final void c() {
        float b = b();
        c3b c3bVar = this.d;
        m1b m1bVar = c3bVar.Y1;
        m1bVar.setTranslationY(b - m1bVar.getHeight());
        float l = Utilities.l(nm.B1(b - m1bVar.getHeight(), 0.0f, nm.M(32.0f)));
        m1bVar.setAlpha(c3bVar.c3.a(0) * l);
        m1bVar.setScaleX(nm.V1(0.5f, 1.0f, l));
        m1bVar.setScaleY(nm.V1(0.5f, 1.0f, l));
        y2b y2bVar = c3bVar.Z1;
        y2bVar.setTranslationY(b);
        c3bVar.a2.setTranslationY(y2bVar.getRealHeight() + b);
        c3bVar.p2.setTranslationY(y2bVar.getRealHeight() + b);
        c3bVar.y2.setTranslationY(y2bVar.getRealHeight() + b);
        c3bVar.A2.setTranslationY(y2bVar.getRealHeight() + b);
        FrameLayout frameLayout = c3bVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - nm.n);
        }
        nm.W3(c3bVar.l2, c3bVar.m1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        c3b c3bVar = this.d;
        a01 a01Var = c3bVar.n1;
        FrameLayout frameLayout = c3bVar.i2;
        c3bVar.N0(canvas, this);
        canvas.save();
        float b = b();
        y2b y2bVar = c3bVar.Z1;
        float M = nm.M((y2bVar == null || !y2bVar.S) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(c3bVar.v0, b, getWidth() - c3bVar.v0, getHeight() + M);
        int u0 = aje.u0(aje.b5, c3bVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(c3bVar.v0, getHeight() - getPaddingBottom(), getWidth() - c3bVar.v0, getHeight(), paint);
            paint.setAlpha(yv7.d4);
        }
        c();
        canvas.restore();
        if (a01Var != null && a01Var.getVisibility() == 0 && a01Var.getAlpha() > 0.0f) {
            if (a01Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(a01Var.getX(), a01Var.getY(), a01Var.getMeasuredWidth() + a01Var.getX(), a01Var.getMeasuredHeight() + a01Var.getY(), (int) (a01Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(a01Var.getX(), a01Var.getY(), a01Var.getX() + a01Var.getMeasuredWidth(), a01Var.getY() + a01Var.getMeasuredHeight());
            }
            canvas.translate(a01Var.getX(), a01Var.getY());
            a01Var.draw(canvas);
            canvas.restore();
        }
        c3bVar.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            c3b c3bVar = this.d;
            if (c3bVar.b.isAttachedToWindow()) {
                c3bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c3b c3bVar = this.d;
        if (view == c3bVar.n1) {
            return false;
        }
        if (view == c3bVar.Y1) {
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
        c3b c3bVar = this.d;
        FrameLayout frameLayout = c3bVar.k2;
        vc vcVar = c3bVar.S2;
        if (vcVar != null) {
            vcVar.K(c3bVar.Z1.getFinalHeight(), c3bVar.o1() + ((c3bVar.c3.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        c3bVar.O1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        c3b c3bVar = this.d;
        FrameLayout frameLayout = c3bVar.k2;
        int J = c3bVar.J();
        int i3 = 0;
        setPadding(0, 0, 0, J);
        y2b y2bVar = c3bVar.Z1;
        y2bVar.Q.setPadding(0, 0, 0, J);
        int size = View.MeasureSpec.getSize(i2);
        c3bVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof ym5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(nm.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == c3bVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - J, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        vc vcVar = c3bVar.S2;
        if (vcVar != null) {
            int finalHeight = y2bVar.getFinalHeight();
            int o1 = c3bVar.o1();
            if (c3bVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            vcVar.K(finalHeight, o1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - nm.n);
        }
    }
}

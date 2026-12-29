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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h3b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ v4b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3b(v4b v4bVar, Context context) {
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
        return (v4bVar.c3.a(3) * v4bVar.A2.getMeasuredHeight()) + (v4bVar.c3.a(2) * v4bVar.y2.getMeasuredHeight()) + (v4bVar.c3.a(1) * v4bVar.p2.getMeasuredHeight()) + (v4bVar.c3.a(0) * v4bVar.a2.getMeasuredHeight()) + v4bVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        x3b x3bVar;
        float max = Math.max(0.0f, getHeight() - a());
        v4b v4bVar = this.d;
        ch9 ch9Var = v4bVar.m1;
        int childCount = ch9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ch9Var.getChildAt(childCount);
            ch9Var.getClass();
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
                    max = childAt.getY() - v4bVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (v4bVar.c3.a(4) * v4bVar.J()) + max;
        Float f = v4bVar.b3;
        return (f == null || (x3bVar = v4bVar.c3) == null || x3bVar.c >= 1.0f) ? a : nm.V1(f.floatValue(), a, v4bVar.c3.c);
    }

    public final void c() {
        float b = b();
        v4b v4bVar = this.d;
        f3b f3bVar = v4bVar.Y1;
        f3bVar.setTranslationY(b - f3bVar.getHeight());
        float l = Utilities.l(nm.B1(b - f3bVar.getHeight(), 0.0f, nm.M(32.0f)));
        f3bVar.setAlpha(v4bVar.c3.a(0) * l);
        f3bVar.setScaleX(nm.V1(0.5f, 1.0f, l));
        f3bVar.setScaleY(nm.V1(0.5f, 1.0f, l));
        r4b r4bVar = v4bVar.Z1;
        r4bVar.setTranslationY(b);
        v4bVar.a2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.p2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.y2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.A2.setTranslationY(r4bVar.getRealHeight() + b);
        FrameLayout frameLayout = v4bVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - nm.n);
        }
        nm.W3(v4bVar.l2, v4bVar.m1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v4b v4bVar = this.d;
        a01 a01Var = v4bVar.n1;
        FrameLayout frameLayout = v4bVar.i2;
        v4bVar.N0(canvas, this);
        canvas.save();
        float b = b();
        r4b r4bVar = v4bVar.Z1;
        float M = nm.M((r4bVar == null || !r4bVar.S) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(v4bVar.v0, b, getWidth() - v4bVar.v0, getHeight() + M);
        int u0 = yle.u0(yle.b5, v4bVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(v4bVar.v0, getHeight() - getPaddingBottom(), getWidth() - v4bVar.v0, getHeight(), paint);
            paint.setAlpha(ex7.d4);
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
        v4bVar.M0(canvas, this);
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
        if (view == v4bVar.n1) {
            return false;
        }
        if (view == v4bVar.Y1) {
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
        FrameLayout frameLayout = v4bVar.k2;
        vc vcVar = v4bVar.S2;
        if (vcVar != null) {
            vcVar.K(v4bVar.Z1.getFinalHeight(), v4bVar.o1() + ((v4bVar.c3.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        v4bVar.O1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v4b v4bVar = this.d;
        FrameLayout frameLayout = v4bVar.k2;
        int J = v4bVar.J();
        int i3 = 0;
        setPadding(0, 0, 0, J);
        r4b r4bVar = v4bVar.Z1;
        r4bVar.Q.setPadding(0, 0, 0, J);
        int size = View.MeasureSpec.getSize(i2);
        v4bVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof an5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(nm.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == v4bVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - J, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        vc vcVar = v4bVar.S2;
        if (vcVar != null) {
            int finalHeight = r4bVar.getFinalHeight();
            int o1 = v4bVar.o1();
            if (v4bVar.c3.d(1) && frameLayout.getVisibility() == 0) {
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

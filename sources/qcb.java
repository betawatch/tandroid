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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qcb extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ geb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qcb(geb gebVar, Context context) {
        super(context);
        this.d = gebVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        geb gebVar = this.d;
        return (gebVar.c3.a(3) * gebVar.A2.getMeasuredHeight()) + (gebVar.c3.a(2) * gebVar.y2.getMeasuredHeight()) + (gebVar.c3.a(1) * gebVar.p2.getMeasuredHeight()) + (gebVar.c3.a(0) * gebVar.a2.getMeasuredHeight()) + gebVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        idb idbVar;
        float max = Math.max(0.0f, getHeight() - a());
        geb gebVar = this.d;
        oo9 oo9Var = gebVar.m1;
        int childCount = oo9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = oo9Var.getChildAt(childCount);
            oo9Var.getClass();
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
                    max = childAt.getY() - gebVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (gebVar.c3.a(4) * gebVar.I()) + max;
        Float f = gebVar.b3;
        return (f == null || (idbVar = gebVar.c3) == null || idbVar.c >= 1.0f) ? a : an.V1(f.floatValue(), a, gebVar.c3.c);
    }

    public final void c() {
        float b = b();
        geb gebVar = this.d;
        ocb ocbVar = gebVar.Y1;
        ocbVar.setTranslationY(b - ocbVar.getHeight());
        float l = Utilities.l(an.B1(b - ocbVar.getHeight(), 0.0f, an.M(32.0f)));
        ocbVar.setAlpha(gebVar.c3.a(0) * l);
        ocbVar.setScaleX(an.V1(0.5f, 1.0f, l));
        ocbVar.setScaleY(an.V1(0.5f, 1.0f, l));
        ceb cebVar = gebVar.Z1;
        cebVar.setTranslationY(b);
        gebVar.a2.setTranslationY(cebVar.getRealHeight() + b);
        gebVar.p2.setTranslationY(cebVar.getRealHeight() + b);
        gebVar.y2.setTranslationY(cebVar.getRealHeight() + b);
        gebVar.A2.setTranslationY(cebVar.getRealHeight() + b);
        FrameLayout frameLayout = gebVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - an.n);
        }
        an.W3(gebVar.l2, gebVar.m1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        geb gebVar = this.d;
        a11 a11Var = gebVar.n1;
        FrameLayout frameLayout = gebVar.i2;
        gebVar.N0(canvas, this);
        canvas.save();
        float b = b();
        ceb cebVar = gebVar.Z1;
        float M = an.M((cebVar == null || !cebVar.S) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(gebVar.v0, b, getWidth() - gebVar.v0, getHeight() + M);
        int u0 = ord.u0(ord.b5, gebVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(gebVar.v0, getHeight() - getPaddingBottom(), getWidth() - gebVar.v0, getHeight(), paint);
            paint.setAlpha(e38.d4);
        }
        c();
        canvas.restore();
        if (a11Var != null && a11Var.getVisibility() == 0 && a11Var.getAlpha() > 0.0f) {
            if (a11Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(a11Var.getX(), a11Var.getY(), a11Var.getMeasuredWidth() + a11Var.getX(), a11Var.getMeasuredHeight() + a11Var.getY(), (int) (a11Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(a11Var.getX(), a11Var.getY(), a11Var.getX() + a11Var.getMeasuredWidth(), a11Var.getY() + a11Var.getMeasuredHeight());
            }
            canvas.translate(a11Var.getX(), a11Var.getY());
            a11Var.draw(canvas);
            canvas.restore();
        }
        gebVar.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            geb gebVar = this.d;
            if (gebVar.b.isAttachedToWindow()) {
                gebVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        geb gebVar = this.d;
        if (view == gebVar.n1) {
            return false;
        }
        if (view == gebVar.Y1) {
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
        geb gebVar = this.d;
        FrameLayout frameLayout = gebVar.k2;
        zc zcVar = gebVar.S2;
        if (zcVar != null) {
            zcVar.H(gebVar.Z1.getFinalHeight(), gebVar.o1() + ((gebVar.c3.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        gebVar.O1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        geb gebVar = this.d;
        FrameLayout frameLayout = gebVar.k2;
        int I = gebVar.I();
        int i3 = 0;
        setPadding(0, 0, 0, I);
        ceb cebVar = gebVar.Z1;
        cebVar.Q.setPadding(0, 0, 0, I);
        int size = View.MeasureSpec.getSize(i2);
        gebVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof ns5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(an.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == gebVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - I, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        zc zcVar = gebVar.S2;
        if (zcVar != null) {
            int finalHeight = cebVar.getFinalHeight();
            int o1 = gebVar.o1();
            if (gebVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            zcVar.H(finalHeight, o1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - an.n);
        }
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rbb extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ hdb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rbb(hdb hdbVar, Context context) {
        super(context);
        this.d = hdbVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        hdb hdbVar = this.d;
        return (hdbVar.c3.a(3) * hdbVar.A2.getMeasuredHeight()) + (hdbVar.c3.a(2) * hdbVar.y2.getMeasuredHeight()) + (hdbVar.c3.a(1) * hdbVar.p2.getMeasuredHeight()) + (hdbVar.c3.a(0) * hdbVar.a2.getMeasuredHeight()) + hdbVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        jcb jcbVar;
        float max = Math.max(0.0f, getHeight() - a());
        hdb hdbVar = this.d;
        pn9 pn9Var = hdbVar.m1;
        int childCount = pn9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = pn9Var.getChildAt(childCount);
            pn9Var.getClass();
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
                    max = childAt.getY() - hdbVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (hdbVar.c3.a(4) * hdbVar.I()) + max;
        Float f = hdbVar.b3;
        return (f == null || (jcbVar = hdbVar.c3) == null || jcbVar.c >= 1.0f) ? a : an.V1(f.floatValue(), a, hdbVar.c3.c);
    }

    public final void c() {
        float b = b();
        hdb hdbVar = this.d;
        pbb pbbVar = hdbVar.Y1;
        pbbVar.setTranslationY(b - pbbVar.getHeight());
        float l = Utilities.l(an.B1(b - pbbVar.getHeight(), 0.0f, an.M(32.0f)));
        pbbVar.setAlpha(hdbVar.c3.a(0) * l);
        pbbVar.setScaleX(an.V1(0.5f, 1.0f, l));
        pbbVar.setScaleY(an.V1(0.5f, 1.0f, l));
        ddb ddbVar = hdbVar.Z1;
        ddbVar.setTranslationY(b);
        hdbVar.a2.setTranslationY(ddbVar.getRealHeight() + b);
        hdbVar.p2.setTranslationY(ddbVar.getRealHeight() + b);
        hdbVar.y2.setTranslationY(ddbVar.getRealHeight() + b);
        hdbVar.A2.setTranslationY(ddbVar.getRealHeight() + b);
        FrameLayout frameLayout = hdbVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - an.n);
        }
        an.W3(hdbVar.l2, hdbVar.m1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hdb hdbVar = this.d;
        a11 a11Var = hdbVar.n1;
        FrameLayout frameLayout = hdbVar.i2;
        hdbVar.N0(canvas, this);
        canvas.save();
        float b = b();
        ddb ddbVar = hdbVar.Z1;
        float M = an.M((ddbVar == null || !ddbVar.S) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(hdbVar.v0, b, getWidth() - hdbVar.v0, getHeight() + M);
        int u0 = fqd.u0(fqd.b5, hdbVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(hdbVar.v0, getHeight() - getPaddingBottom(), getWidth() - hdbVar.v0, getHeight(), paint);
            paint.setAlpha(q28.d4);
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
        hdbVar.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            hdb hdbVar = this.d;
            if (hdbVar.b.isAttachedToWindow()) {
                hdbVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hdb hdbVar = this.d;
        if (view == hdbVar.n1) {
            return false;
        }
        if (view == hdbVar.Y1) {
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
        hdb hdbVar = this.d;
        FrameLayout frameLayout = hdbVar.k2;
        zc zcVar = hdbVar.S2;
        if (zcVar != null) {
            zcVar.H(hdbVar.Z1.getFinalHeight(), hdbVar.o1() + ((hdbVar.c3.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        hdbVar.O1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        hdb hdbVar = this.d;
        FrameLayout frameLayout = hdbVar.k2;
        int I = hdbVar.I();
        int i3 = 0;
        setPadding(0, 0, 0, I);
        ddb ddbVar = hdbVar.Z1;
        ddbVar.Q.setPadding(0, 0, 0, I);
        int size = View.MeasureSpec.getSize(i2);
        hdbVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof ls5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(an.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == hdbVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - I, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        zc zcVar = hdbVar.S2;
        if (zcVar != null) {
            int finalHeight = ddbVar.getFinalHeight();
            int o1 = hdbVar.o1();
            if (hdbVar.c3.d(1) && frameLayout.getVisibility() == 0) {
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

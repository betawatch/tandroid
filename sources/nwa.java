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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nwa extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ zxa d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwa(zxa zxaVar, Context context) {
        super(context);
        this.d = zxaVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        zxa zxaVar = this.d;
        return (zxaVar.c3.a(3) * zxaVar.A2.getMeasuredHeight()) + (zxaVar.c3.a(2) * zxaVar.y2.getMeasuredHeight()) + (zxaVar.c3.a(1) * zxaVar.p2.getMeasuredHeight()) + (zxaVar.c3.a(0) * zxaVar.a2.getMeasuredHeight()) + zxaVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        cxa cxaVar;
        float max = Math.max(0.0f, getHeight() - a());
        zxa zxaVar = this.d;
        rb9 rb9Var = zxaVar.m1;
        int childCount = rb9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = rb9Var.getChildAt(childCount);
            rb9Var.getClass();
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
                    max = childAt.getY() - zxaVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (zxaVar.c3.a(4) * zxaVar.I()) + max;
        Float f = zxaVar.b3;
        return (f == null || (cxaVar = zxaVar.c3) == null || cxaVar.c >= 1.0f) ? a : pm.V1(f.floatValue(), a, zxaVar.c3.c);
    }

    public final void c() {
        float b = b();
        zxa zxaVar = this.d;
        lwa lwaVar = zxaVar.Y1;
        lwaVar.setTranslationY(b - lwaVar.getHeight());
        float l = Utilities.l(pm.B1(b - lwaVar.getHeight(), 0.0f, pm.M(32.0f)));
        lwaVar.setAlpha(zxaVar.c3.a(0) * l);
        lwaVar.setScaleX(pm.V1(0.5f, 1.0f, l));
        lwaVar.setScaleY(pm.V1(0.5f, 1.0f, l));
        vxa vxaVar = zxaVar.Z1;
        vxaVar.setTranslationY(b);
        zxaVar.a2.setTranslationY(vxaVar.getRealHeight() + b);
        zxaVar.p2.setTranslationY(vxaVar.getRealHeight() + b);
        zxaVar.y2.setTranslationY(vxaVar.getRealHeight() + b);
        zxaVar.A2.setTranslationY(vxaVar.getRealHeight() + b);
        FrameLayout frameLayout = zxaVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - pm.n);
        }
        pm.W3(zxaVar.l2, zxaVar.m1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zxa zxaVar = this.d;
        pz0 pz0Var = zxaVar.n1;
        FrameLayout frameLayout = zxaVar.i2;
        zxaVar.N0(canvas, this);
        canvas.save();
        float b = b();
        vxa vxaVar = zxaVar.Z1;
        float M = pm.M((vxaVar == null || !vxaVar.S) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(zxaVar.v0, b, getWidth() - zxaVar.v0, getHeight() + M);
        int u0 = ave.u0(ave.b5, zxaVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(zxaVar.v0, getHeight() - getPaddingBottom(), getWidth() - zxaVar.v0, getHeight(), paint);
            paint.setAlpha(ws7.d4);
        }
        c();
        canvas.restore();
        if (pz0Var != null && pz0Var.getVisibility() == 0 && pz0Var.getAlpha() > 0.0f) {
            if (pz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(pz0Var.getX(), pz0Var.getY(), pz0Var.getMeasuredWidth() + pz0Var.getX(), pz0Var.getMeasuredHeight() + pz0Var.getY(), (int) (pz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(pz0Var.getX(), pz0Var.getY(), pz0Var.getX() + pz0Var.getMeasuredWidth(), pz0Var.getY() + pz0Var.getMeasuredHeight());
            }
            canvas.translate(pz0Var.getX(), pz0Var.getY());
            pz0Var.draw(canvas);
            canvas.restore();
        }
        zxaVar.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            zxa zxaVar = this.d;
            if (zxaVar.b.isAttachedToWindow()) {
                zxaVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zxa zxaVar = this.d;
        if (view == zxaVar.n1) {
            return false;
        }
        if (view == zxaVar.Y1) {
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
        zxa zxaVar = this.d;
        FrameLayout frameLayout = zxaVar.k2;
        xc xcVar = zxaVar.S2;
        if (xcVar != null) {
            xcVar.R(zxaVar.Z1.getFinalHeight(), zxaVar.p1() + ((zxaVar.c3.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        zxaVar.P1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zxa zxaVar = this.d;
        FrameLayout frameLayout = zxaVar.k2;
        int I = zxaVar.I();
        int i3 = 0;
        setPadding(0, 0, 0, I);
        vxa vxaVar = zxaVar.Z1;
        vxaVar.Q.setPadding(0, 0, 0, I);
        int size = View.MeasureSpec.getSize(i2);
        zxaVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof wj5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == zxaVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - I, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        xc xcVar = zxaVar.S2;
        if (xcVar != null) {
            int finalHeight = vxaVar.getFinalHeight();
            int p1 = zxaVar.p1();
            if (zxaVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            xcVar.R(finalHeight, p1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - pm.n);
        }
    }
}

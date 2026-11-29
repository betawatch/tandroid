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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ewa extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ sxa d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ewa(sxa sxaVar, Context context) {
        super(context);
        this.d = sxaVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        sxa sxaVar = this.d;
        return (sxaVar.W2.a(3) * sxaVar.y2.getMeasuredHeight()) + (sxaVar.W2.a(2) * sxaVar.w2.getMeasuredHeight()) + (sxaVar.W2.a(1) * sxaVar.n2.getMeasuredHeight()) + (sxaVar.W2.a(0) * sxaVar.b2.getMeasuredHeight()) + sxaVar.a2.getRealHeight() + 0.0f;
    }

    public final float b() {
        uwa uwaVar;
        float max = Math.max(0.0f, getHeight() - a());
        sxa sxaVar = this.d;
        u99 u99Var = sxaVar.n1;
        int childCount = u99Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = u99Var.getChildAt(childCount);
            u99Var.getClass();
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
                    max = childAt.getY() - sxaVar.a2.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (sxaVar.W2.a(4) * sxaVar.O()) + max;
        Float f = sxaVar.V2;
        return (f == null || (uwaVar = sxaVar.W2) == null || uwaVar.c >= 1.0f) ? a : hm.R1(f.floatValue(), a, sxaVar.W2.c);
    }

    public final void c() {
        float b = b();
        sxa sxaVar = this.d;
        cwa cwaVar = sxaVar.Z1;
        cwaVar.setTranslationY(b - cwaVar.getHeight());
        float l = Utilities.l(hm.x1(b - cwaVar.getHeight(), 0.0f, hm.L(32.0f)));
        cwaVar.setAlpha(sxaVar.W2.a(0) * l);
        cwaVar.setScaleX(hm.R1(0.5f, 1.0f, l));
        cwaVar.setScaleY(hm.R1(0.5f, 1.0f, l));
        oxa oxaVar = sxaVar.a2;
        oxaVar.setTranslationY(b);
        sxaVar.b2.setTranslationY(oxaVar.getRealHeight() + b);
        sxaVar.n2.setTranslationY(oxaVar.getRealHeight() + b);
        sxaVar.w2.setTranslationY(oxaVar.getRealHeight() + b);
        sxaVar.y2.setTranslationY(oxaVar.getRealHeight() + b);
        FrameLayout frameLayout = sxaVar.F;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - hm.n);
        }
        hm.R3(sxaVar.j2, sxaVar.n1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sxa sxaVar = this.d;
        jz0 jz0Var = sxaVar.o1;
        FrameLayout frameLayout = sxaVar.g2;
        sxaVar.S0(canvas, this);
        canvas.save();
        float b = b();
        float L = hm.L(12.0f);
        RectF rectF = this.a;
        rectF.set(sxaVar.u0, b, getWidth() - sxaVar.u0, getHeight() + L);
        int v0 = brb.v0(brb.h5, sxaVar.J0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, L, L, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(sxaVar.u0, getHeight() - getPaddingBottom(), getWidth() - sxaVar.u0, getHeight(), paint);
            paint.setAlpha(op7.d4);
        }
        c();
        canvas.restore();
        if (jz0Var != null && jz0Var.getVisibility() == 0 && jz0Var.getAlpha() > 0.0f) {
            if (jz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(jz0Var.getX(), jz0Var.getY(), jz0Var.getMeasuredWidth() + jz0Var.getX(), jz0Var.getMeasuredHeight() + jz0Var.getY(), (int) (jz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(jz0Var.getX(), jz0Var.getY(), jz0Var.getX() + jz0Var.getMeasuredWidth(), jz0Var.getY() + jz0Var.getMeasuredHeight());
            }
            canvas.translate(jz0Var.getX(), jz0Var.getY());
            jz0Var.draw(canvas);
            canvas.restore();
        }
        sxaVar.R0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            sxa sxaVar = this.d;
            if (sxaVar.b.isAttachedToWindow()) {
                sxaVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sxa sxaVar = this.d;
        if (view == sxaVar.o1) {
            return false;
        }
        if (view == sxaVar.Z1) {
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
        sxa sxaVar = this.d;
        FrameLayout frameLayout = sxaVar.i2;
        ny0 ny0Var = sxaVar.O2;
        if (ny0Var != null) {
            ny0Var.H(sxaVar.a2.getFinalHeight(), sxaVar.q1() + ((sxaVar.W2.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        sxaVar.P1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        sxa sxaVar = this.d;
        FrameLayout frameLayout = sxaVar.i2;
        int O = sxaVar.O();
        int i3 = 0;
        setPadding(0, 0, 0, O);
        oxa oxaVar = sxaVar.a2;
        oxaVar.N.setPadding(0, 0, 0, O);
        int size = View.MeasureSpec.getSize(i2);
        sxaVar.q1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof ei5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(hm.L(100.0f), TLObject.FLAG_30));
            } else if (childAt == sxaVar.n1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - O, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        ny0 ny0Var = sxaVar.O2;
        if (ny0Var != null) {
            int finalHeight = oxaVar.getFinalHeight();
            int q1 = sxaVar.q1();
            if (sxaVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            ny0Var.H(finalHeight, q1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.F;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - hm.n);
        }
    }
}

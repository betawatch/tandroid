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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qra extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ bta d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qra(bta btaVar, Context context) {
        super(context);
        this.d = btaVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        bta btaVar = this.d;
        return (btaVar.c3.a(3) * btaVar.A2.getMeasuredHeight()) + (btaVar.c3.a(2) * btaVar.y2.getMeasuredHeight()) + (btaVar.c3.a(1) * btaVar.p2.getMeasuredHeight()) + (btaVar.c3.a(0) * btaVar.a2.getMeasuredHeight()) + btaVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        fsa fsaVar;
        float max = Math.max(0.0f, getHeight() - a());
        bta btaVar = this.d;
        a89 a89Var = btaVar.m1;
        int childCount = a89Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = a89Var.getChildAt(childCount);
            a89Var.getClass();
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
                    max = childAt.getY() - btaVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (btaVar.c3.a(4) * btaVar.I()) + max;
        Float f = btaVar.b3;
        return (f == null || (fsaVar = btaVar.c3) == null || fsaVar.c >= 1.0f) ? a : pm.V1(f.floatValue(), a, btaVar.c3.c);
    }

    public final void c() {
        float b = b();
        bta btaVar = this.d;
        ora oraVar = btaVar.Y1;
        oraVar.setTranslationY(b - oraVar.getHeight());
        float l = Utilities.l(pm.B1(b - oraVar.getHeight(), 0.0f, pm.M(32.0f)));
        oraVar.setAlpha(btaVar.c3.a(0) * l);
        oraVar.setScaleX(pm.V1(0.5f, 1.0f, l));
        oraVar.setScaleY(pm.V1(0.5f, 1.0f, l));
        xsa xsaVar = btaVar.Z1;
        xsaVar.setTranslationY(b);
        btaVar.a2.setTranslationY(xsaVar.getRealHeight() + b);
        btaVar.p2.setTranslationY(xsaVar.getRealHeight() + b);
        btaVar.y2.setTranslationY(xsaVar.getRealHeight() + b);
        btaVar.A2.setTranslationY(xsaVar.getRealHeight() + b);
        FrameLayout frameLayout = btaVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - pm.n);
        }
        pm.W3(btaVar.l2, btaVar.m1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bta btaVar = this.d;
        kz0 kz0Var = btaVar.n1;
        FrameLayout frameLayout = btaVar.i2;
        btaVar.N0(canvas, this);
        canvas.save();
        float b = b();
        xsa xsaVar = btaVar.Z1;
        float M = pm.M((xsaVar == null || !xsaVar.S) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(btaVar.v0, b, getWidth() - btaVar.v0, getHeight() + M);
        int u0 = eve.u0(eve.b5, btaVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(btaVar.v0, getHeight() - getPaddingBottom(), getWidth() - btaVar.v0, getHeight(), paint);
            paint.setAlpha(jq7.d4);
        }
        c();
        canvas.restore();
        if (kz0Var != null && kz0Var.getVisibility() == 0 && kz0Var.getAlpha() > 0.0f) {
            if (kz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(kz0Var.getX(), kz0Var.getY(), kz0Var.getMeasuredWidth() + kz0Var.getX(), kz0Var.getMeasuredHeight() + kz0Var.getY(), (int) (kz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(kz0Var.getX(), kz0Var.getY(), kz0Var.getX() + kz0Var.getMeasuredWidth(), kz0Var.getY() + kz0Var.getMeasuredHeight());
            }
            canvas.translate(kz0Var.getX(), kz0Var.getY());
            kz0Var.draw(canvas);
            canvas.restore();
        }
        btaVar.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            bta btaVar = this.d;
            if (btaVar.b.isAttachedToWindow()) {
                btaVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bta btaVar = this.d;
        if (view == btaVar.n1) {
            return false;
        }
        if (view == btaVar.Y1) {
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
        bta btaVar = this.d;
        FrameLayout frameLayout = btaVar.k2;
        xc xcVar = btaVar.S2;
        if (xcVar != null) {
            xcVar.X(btaVar.Z1.getFinalHeight(), btaVar.p1() + ((btaVar.c3.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        btaVar.P1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        bta btaVar = this.d;
        FrameLayout frameLayout = btaVar.k2;
        int I = btaVar.I();
        int i3 = 0;
        setPadding(0, 0, 0, I);
        xsa xsaVar = btaVar.Z1;
        xsaVar.Q.setPadding(0, 0, 0, I);
        int size = View.MeasureSpec.getSize(i2);
        btaVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof yh5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == btaVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - I, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        xc xcVar = btaVar.S2;
        if (xcVar != null) {
            int finalHeight = xsaVar.getFinalHeight();
            int p1 = btaVar.p1();
            if (btaVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            xcVar.X(finalHeight, p1 + i3);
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

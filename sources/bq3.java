// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class bq3 extends jo implements ypd {
    public FragmentContextView H;
    public boolean I;
    public boolean J;
    public eo0 s;
    private final Path w;
    public final RectF x;
    public int y;

    public bq3(Context context) {
        super(context);
        this.w = new Path();
        this.x = new RectF();
        this.y = 24;
        setOrientation(1);
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int currentStyle;
        FragmentContextView fragmentContextView;
        Canvas canvas2 = canvas;
        if (getMetadata().c.a != 0.0f) {
            eo0 eo0Var = this.s;
            if (eo0Var != null) {
                eo0Var.draw(canvas2);
            }
            FragmentContextView fragmentContextView2 = this.H;
            zj6 zj6Var = this.c;
            View view = null;
            if (fragmentContextView2 != null && ((currentStyle = fragmentContextView2.getCurrentStyle()) == 3 || currentStyle == 1)) {
                int entriesCount = getEntriesCount();
                for (int i = 0; i < entriesCount; i++) {
                    wj6 g = zj6Var.g(i);
                    float paddingTop = getPaddingTop() + g.b().top;
                    View view2 = ((io) g.a).a;
                    float c = g.c();
                    if (c > 0.0f && (fragmentContextView = this.H) != null && (fragmentContextView == view2 || fragmentContextView.getParent() == view2)) {
                        zd1 capsuleBlobDrawable = this.H.getCapsuleBlobDrawable();
                        int M = an.M(1.0f) + ((int) capsuleBlobDrawable.d());
                        int i2 = -M;
                        capsuleBlobDrawable.setBounds(getPaddingLeft() - M, i2, (getMeasuredWidth() - getPaddingRight()) + M, an.M(36.0f) + (M << 1) + i2);
                        capsuleBlobDrawable.setAlpha((int) (c * 255.0f));
                        canvas2.save();
                        canvas2.translate(0.0f, paddingTop);
                        capsuleBlobDrawable.draw(canvas2);
                        canvas2.restore();
                        view = view2;
                    }
                }
            }
            View view3 = view;
            canvas2.save();
            canvas2.clipPath(this.w);
            int entriesCount2 = getEntriesCount();
            int i3 = 0;
            while (i3 < entriesCount2) {
                wj6 g2 = zj6Var.g(i3);
                float paddingTop2 = getPaddingTop() + g2.b().top;
                View view4 = ((io) g2.a).a;
                float min = Math.min(1.0f, g2.c.a) * g2.c();
                if (min > 0.0f && view3 != view4) {
                    int alpha = fqd.h0.getAlpha();
                    fqd.h0.setAlpha((int) (alpha * min));
                    float f = 1.0f - min;
                    canvas2.drawLine(getPaddingLeft() + (an.M(16.0f) * f), paddingTop2, getWidth() - ((an.M(16.0f) * f) + getPaddingRight()), paddingTop2, fqd.h0);
                    fqd.h0.setAlpha(alpha);
                }
                i3++;
                canvas2 = canvas;
            }
            this.I = view3 != null;
            this.J = false;
            super.dispatchDraw(canvas);
            canvas.restore();
            if (view3 != null) {
                this.J = true;
                this.I = false;
                super.dispatchDraw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        eo0 eo0Var;
        if (super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return motionEvent.getAction() == 0 && (eo0Var = this.s) != null && eo0Var.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        FragmentContextView fragmentContextView = this.H;
        if (fragmentContextView == null || !(fragmentContextView == view || fragmentContextView.getParent() == view)) {
            if (this.J) {
                return false;
            }
        } else if (this.I) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // jo
    public final void f() {
        k();
        invalidate();
    }

    public final void k() {
        float f = getMetadata().g.a;
        float f2 = getMetadata().c.a;
        RectF rectF = this.x;
        rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getPaddingTop() + f);
        float min = Math.min(an.M(this.y), Math.min(rectF.width(), rectF.height()) / 2.0f);
        this.w.rewind();
        this.w.addRoundRect(rectF, min, min, Path.Direction.CW);
        eo0 eo0Var = this.s;
        if (eo0Var != null) {
            eo0Var.setAlpha((int) (f2 * 255.0f));
            this.s.setBounds(an.M(4.0f), an.M(14.0f), getMeasuredWidth() - an.M(4.0f), ((getPaddingBottom() + getPaddingTop()) + ((int) f)) - an.M(14.0f));
            this.s.s(Math.min(an.M(this.y), f / 2.0f));
        }
    }

    @Override // jo, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    public void setBlurredBackground(eo0 eo0Var) {
        this.s = eo0Var;
    }

    public void setCallFragmentContextView(FragmentContextView fragmentContextView) {
        this.H = fragmentContextView;
        fragmentContextView.getCapsuleBlobDrawable().setCallback(this);
    }

    public void setDefaultRadiusDp(int i) {
        this.y = i;
    }

    @Override // ypd
    public final void updateColors() {
        eo0 eo0Var = this.s;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        FragmentContextView fragmentContextView = this.H;
        return fragmentContextView != null && fragmentContextView.getCapsuleBlobDrawable() == drawable;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

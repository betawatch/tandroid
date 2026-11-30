// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class nka extends FrameLayout {
    public lx6 E;
    public int F;
    public ot8 G;
    public x9a H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public kqb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public ic3 d;
    public fa9 e;
    public fa9 f;
    public xia h;
    public mka n;
    public yia r;
    public hja s;
    public jja w;
    public via x;
    public gja y;

    public nka(Context context) {
        super(context);
        this.N = new Paint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDrawPageBackground(boolean z) {
        if (this.M != z) {
            this.M = z;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWallpaper(Drawable drawable) {
        Drawable drawable2 = this.P;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.P = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
            invalidate();
        }
    }

    public final void c(Canvas canvas) {
        int min = Math.min(0, this.h.getTop());
        int max = Math.max(getHeight(), this.h.getBottom());
        int M = gl.M(2.0f);
        if (this.P != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.P.setBounds(i, min, getWidth() + M, max);
            this.P.draw(canvas);
            canvas.restore();
            return;
        }
        if (this.M) {
            int v0 = pqb.v0(pqb.a7, this.O);
            Paint paint = this.N;
            paint.setColor(v0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
        ot8 ot8Var = this.G;
        if (ot8Var == null || ot8Var.getVisibility() != 0) {
            return;
        }
        s89 fastScroll = this.h.getFastScroll();
        if (fastScroll != null) {
            float M = gl.M(36.0f) + fastScroll.getScrollBarY();
            if (this.F == 9) {
                M += gl.M(64.0f);
            }
            int i = this.F;
            if (i == 8 || sla.t0(i)) {
                M += gl.M(42.0f);
            }
            float measuredWidth = (getMeasuredWidth() - this.G.getMeasuredWidth()) - gl.M(16.0f);
            this.G.setPivotX(r2.getMeasuredWidth());
            this.G.setPivotY(0.0f);
            this.G.setTranslationX(measuredWidth);
            this.G.setTranslationY(M);
        }
        if (fastScroll.getProgress() > 0.85f) {
            sla.m1(this, null, false);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P || super.verifyDrawable(drawable);
    }
}

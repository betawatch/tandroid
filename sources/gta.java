// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class gta extends FrameLayout {
    public static final /* synthetic */ int Q = 0;
    public y19 E;
    public qma F;
    public boolean G;
    public int H;
    public boolean I;
    public float J;
    public final q22 K;
    public pc5 L;
    public boolean M;
    public final Paint N;
    public k0c O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public qe3 d;
    public ui9 e;
    public ui9 f;
    public tra h;
    public bsa n;
    public dsa r;
    public rra s;
    public asa w;
    public q37 x;
    public int y;

    public gta(Context context) {
        super(context);
        this.K = new q22();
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
        int M = bm.M(2.0f);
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
            int u0 = p0c.u0(p0c.U6, this.O);
            Paint paint = this.N;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            rc5 rc5Var = this.L.c;
            return rc5.i(rc5Var.a(0), rc5Var.a(1), rc5Var.G);
        }
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            this.h.getClass();
            if (RecyclerView.U(childAt) == 0) {
                return childAt.getTop();
            }
        }
        return Float.NaN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
        y19 y19Var = this.E;
        if (y19Var == null || y19Var.getVisibility() != 0) {
            return;
        }
        ih9 fastScroll = this.h.getFastScroll();
        if (fastScroll != null) {
            float M = bm.M(36.0f) + fastScroll.getScrollBarY();
            if (this.y == 9) {
                M += bm.M(64.0f);
            }
            int i = this.y;
            if (i == 8 || kua.z0(i)) {
                M += bm.M(42.0f);
            }
            float measuredWidth = (getMeasuredWidth() - this.E.getMeasuredWidth()) - bm.M(16.0f);
            this.E.setPivotX(r2.getMeasuredWidth());
            this.E.setPivotY(0.0f);
            this.E.setTranslationX(measuredWidth);
            this.E.setTranslationY(M);
        }
        if (fastScroll.getProgress() > 0.85f) {
            kua.s1(this, null, false);
        }
    }

    public final boolean e() {
        pc5 pc5Var = this.L;
        return pc5Var != null && pc5Var.g();
    }

    public final void f(nua nuaVar) {
        if (e()) {
            nuaVar.a0 = false;
            nuaVar.W = false;
            nuaVar.b0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(nuaVar);
        int i = this.s.J;
        nuaVar.b0 = U >= 0 && U < i;
        int i2 = U % i;
        nuaVar.W = i2 == 0;
        nuaVar.a0 = i2 == i - 1;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof nua) {
                f((nua) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.P || super.verifyDrawable(drawable);
    }
}

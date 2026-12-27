// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class pza extends FrameLayout {
    public static final /* synthetic */ int T = 0;
    public l69 H;
    public oma I;
    public boolean J;
    public int K;
    public boolean L;
    public float M;
    public final o42 N;
    public vh5 O;
    public boolean P;
    public final Paint Q;
    public bqd R;
    public Drawable S;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public kh3 d;
    public io9 e;
    public io9 f;
    public cya h;
    public kya n;
    public mya r;
    public aya s;
    public jya w;
    public v87 x;
    public int y;

    public pza(Context context) {
        super(context);
        this.N = new o42();
        this.Q = new Paint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDrawPageBackground(boolean z) {
        if (this.P != z) {
            this.P = z;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWallpaper(Drawable drawable) {
        Drawable drawable2 = this.S;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.S = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
            invalidate();
        }
    }

    public final void c(Canvas canvas) {
        int min = Math.min(0, this.h.getTop());
        int max = Math.max(getHeight(), this.h.getBottom());
        int M = an.M(2.0f);
        if (this.S != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.S.setBounds(i, min, getWidth() + M, max);
            this.S.draw(canvas);
            canvas.restore();
            return;
        }
        if (this.P) {
            int u0 = fqd.u0(fqd.U6, this.R);
            Paint paint = this.Q;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            xh5 xh5Var = this.O.c;
            return xh5.i(xh5Var.a(0), xh5Var.a(1), xh5Var.G);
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
        l69 l69Var = this.H;
        if (l69Var == null || l69Var.getVisibility() != 0) {
            return;
        }
        wm9 fastScroll = this.h.getFastScroll();
        if (fastScroll != null) {
            float M = an.M(36.0f) + fastScroll.getScrollBarY();
            if (this.y == 9) {
                M += an.M(64.0f);
            }
            int i = this.y;
            if (i == 8 || t0b.z0(i)) {
                M += an.M(42.0f);
            }
            float measuredWidth = (getMeasuredWidth() - this.H.getMeasuredWidth()) - an.M(16.0f);
            this.H.setPivotX(r2.getMeasuredWidth());
            this.H.setPivotY(0.0f);
            this.H.setTranslationX(measuredWidth);
            this.H.setTranslationY(M);
        }
        if (fastScroll.getProgress() > 0.85f) {
            t0b.s1(this, null, false);
        }
    }

    public final boolean e() {
        vh5 vh5Var = this.O;
        return vh5Var != null && vh5Var.g();
    }

    public final void f(w0b w0bVar) {
        if (e()) {
            w0bVar.d0 = false;
            w0bVar.c0 = false;
            w0bVar.e0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(w0bVar);
        int i = this.s.J;
        w0bVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        w0bVar.c0 = i2 == 0;
        w0bVar.d0 = i2 == i - 1;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof w0b) {
                f((w0b) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S || super.verifyDrawable(drawable);
    }
}

// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class o0b extends FrameLayout {
    public static final /* synthetic */ int T = 0;
    public k79 H;
    public tja I;
    public boolean J;
    public int K;
    public boolean L;
    public float M;
    public final p42 N;
    public xh5 O;
    public boolean P;
    public final Paint Q;
    public krd R;
    public Drawable S;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public lh3 d;
    public hp9 e;
    public hp9 f;
    public bza h;
    public jza n;
    public lza r;
    public zya s;
    public iza w;
    public j97 x;
    public int y;

    public o0b(Context context) {
        super(context);
        this.N = new p42();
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
            int u0 = ord.u0(ord.U6, this.R);
            Paint paint = this.Q;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            zh5 zh5Var = this.O.c;
            return zh5.i(zh5Var.a(0), zh5Var.a(1), zh5Var.G);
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
        k79 k79Var = this.H;
        if (k79Var == null || k79Var.getVisibility() != 0) {
            return;
        }
        vn9 fastScroll = this.h.getFastScroll();
        if (fastScroll != null) {
            float M = an.M(36.0f) + fastScroll.getScrollBarY();
            if (this.y == 9) {
                M += an.M(64.0f);
            }
            int i = this.y;
            if (i == 8 || s1b.z0(i)) {
                M += an.M(42.0f);
            }
            float measuredWidth = (getMeasuredWidth() - this.H.getMeasuredWidth()) - an.M(16.0f);
            this.H.setPivotX(r2.getMeasuredWidth());
            this.H.setPivotY(0.0f);
            this.H.setTranslationX(measuredWidth);
            this.H.setTranslationY(M);
        }
        if (fastScroll.getProgress() > 0.85f) {
            s1b.s1(this, null, false);
        }
    }

    public final boolean e() {
        xh5 xh5Var = this.O;
        return xh5Var != null && xh5Var.g();
    }

    public final void f(v1b v1bVar) {
        if (e()) {
            v1bVar.d0 = false;
            v1bVar.c0 = false;
            v1bVar.e0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(v1bVar);
        int i = this.s.J;
        v1bVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        v1bVar.c0 = i2 == 0;
        v1bVar.d0 = i2 == i - 1;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof v1b) {
                f((v1b) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S || super.verifyDrawable(drawable);
    }
}

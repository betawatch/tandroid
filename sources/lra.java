// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class lra extends FrameLayout {
    public static final /* synthetic */ int T = 0;
    public sn8 H;
    public t8a I;
    public boolean J;
    public int K;
    public boolean L;
    public float M;
    public final s22 N;
    public vd5 O;
    public boolean P;
    public final Paint Q;
    public ule R;
    public Drawable S;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public re3 d;
    public uh9 e;
    public uh9 f;
    public kqa h;
    public ws0 n;
    public p42 r;
    public iqa s;
    public rqa w;
    public t37 x;
    public int y;

    public lra(Context context) {
        super(context);
        this.N = new s22();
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
        int M = nm.M(2.0f);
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
            int u0 = yle.u0(yle.U6, this.R);
            Paint paint = this.Q;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            xd5 xd5Var = this.O.c;
            return xd5.i(xd5Var.a(0), xd5Var.a(1), xd5Var.G);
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
        sn8 sn8Var = this.H;
        if (sn8Var == null || sn8Var.getVisibility() != 0) {
            return;
        }
        jg9 fastScroll = this.h.getFastScroll();
        if (fastScroll != null) {
            float M = nm.M(36.0f) + fastScroll.getScrollBarY();
            if (this.y == 9) {
                M += nm.M(64.0f);
            }
            int i = this.y;
            if (i == 8 || nsa.A0(i)) {
                M += nm.M(42.0f);
            }
            float measuredWidth = (getMeasuredWidth() - this.H.getMeasuredWidth()) - nm.M(16.0f);
            this.H.setPivotX(r2.getMeasuredWidth());
            this.H.setPivotY(0.0f);
            this.H.setTranslationX(measuredWidth);
            this.H.setTranslationY(M);
        }
        if (fastScroll.getProgress() > 0.85f) {
            nsa.t1(this, null, false);
        }
    }

    public final boolean e() {
        vd5 vd5Var = this.O;
        return vd5Var != null && vd5Var.g();
    }

    public final void f(qsa qsaVar) {
        if (e()) {
            qsaVar.d0 = false;
            qsaVar.c0 = false;
            qsaVar.e0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(qsaVar);
        int i = this.s.J;
        qsaVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        qsaVar.c0 = i2 == 0;
        qsaVar.d0 = i2 == i - 1;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof qsa) {
                f((qsa) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S || super.verifyDrawable(drawable);
    }
}

// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ega extends FrameLayout {
    public static final /* synthetic */ int T = 0;
    public eg8 H;
    public iy9 I;
    public boolean J;
    public int K;
    public boolean L;
    public float M;
    public final b12 N;
    public f95 O;
    public boolean P;
    public final Paint Q;
    public ave R;
    public Drawable S;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public wb3 d;
    public r89 e;
    public r89 f;
    public ifa h;
    public js0 n;
    public y22 r;
    public gfa s;
    public nfa w;
    public ox6 x;
    public int y;

    public ega(Context context) {
        super(context);
        this.N = new b12();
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
        int M = pm.M(2.0f);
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
            int u0 = eve.u0(eve.U6, this.R);
            Paint paint = this.Q;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            h95 h95Var = this.O.c;
            return h95.i(h95Var.a(0), h95Var.a(1), h95Var.G);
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
        eg8 eg8Var = this.H;
        if (eg8Var == null || eg8Var.getVisibility() != 0) {
            return;
        }
        h79 fastScroll = this.h.getFastScroll();
        if (fastScroll != null) {
            float M = pm.M(36.0f) + fastScroll.getScrollBarY();
            if (this.y == 9) {
                M += pm.M(64.0f);
            }
            int i = this.y;
            if (i == 8 || yga.A0(i)) {
                M += pm.M(42.0f);
            }
            float measuredWidth = (getMeasuredWidth() - this.H.getMeasuredWidth()) - pm.M(16.0f);
            this.H.setPivotX(r2.getMeasuredWidth());
            this.H.setPivotY(0.0f);
            this.H.setTranslationX(measuredWidth);
            this.H.setTranslationY(M);
        }
        if (fastScroll.getProgress() > 0.85f) {
            yga.t1(this, null, false);
        }
    }

    public final boolean e() {
        f95 f95Var = this.O;
        return f95Var != null && f95Var.g();
    }

    public final void f(bha bhaVar) {
        if (e()) {
            bhaVar.d0 = false;
            bhaVar.c0 = false;
            bhaVar.e0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(bhaVar);
        int i = this.s.J;
        bhaVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        bhaVar.c0 = i2 == 0;
        bhaVar.d0 = i2 == i - 1;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof bha) {
                f((bha) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S || super.verifyDrawable(drawable);
    }
}

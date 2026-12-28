// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class spa extends FrameLayout {
    public static final /* synthetic */ int T = 0;
    public am8 H;
    public mda I;
    public boolean J;
    public int K;
    public boolean L;
    public float M;
    public final r22 N;
    public td5 O;
    public boolean P;
    public final Paint Q;
    public wie R;
    public Drawable S;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public qe3 d;
    public cg9 e;
    public cg9 f;
    public roa h;
    public ws0 n;
    public o42 r;
    public poa s;
    public yoa w;
    public m27 x;
    public int y;

    public spa(Context context) {
        super(context);
        this.N = new r22();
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
            int u0 = aje.u0(aje.U6, this.R);
            Paint paint = this.Q;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            vd5 vd5Var = this.O.c;
            return vd5.i(vd5Var.a(0), vd5Var.a(1), vd5Var.G);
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
        am8 am8Var = this.H;
        if (am8Var == null || am8Var.getVisibility() != 0) {
            return;
        }
        re9 fastScroll = this.h.getFastScroll();
        if (fastScroll != null) {
            float M = nm.M(36.0f) + fastScroll.getScrollBarY();
            if (this.y == 9) {
                M += nm.M(64.0f);
            }
            int i = this.y;
            if (i == 8 || uqa.A0(i)) {
                M += nm.M(42.0f);
            }
            float measuredWidth = (getMeasuredWidth() - this.H.getMeasuredWidth()) - nm.M(16.0f);
            this.H.setPivotX(r2.getMeasuredWidth());
            this.H.setPivotY(0.0f);
            this.H.setTranslationX(measuredWidth);
            this.H.setTranslationY(M);
        }
        if (fastScroll.getProgress() > 0.85f) {
            uqa.t1(this, null, false);
        }
    }

    public final boolean e() {
        td5 td5Var = this.O;
        return td5Var != null && td5Var.g();
    }

    public final void f(xqa xqaVar) {
        if (e()) {
            xqaVar.d0 = false;
            xqaVar.c0 = false;
            xqaVar.e0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(xqaVar);
        int i = this.s.J;
        xqaVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        xqaVar.c0 = i2 == 0;
        xqaVar.d0 = i2 == i - 1;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof xqa) {
                f((xqa) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S || super.verifyDrawable(drawable);
    }
}

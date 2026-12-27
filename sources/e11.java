// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class e11 extends d01 {
    public static final /* synthetic */ int Q1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public go G1;
    public boolean H1;
    public boolean I1;
    public b04 J1;
    public boolean K1;
    public boolean L1;
    public float M1;
    public int N1;
    public int O1;
    public int P1;
    public final Drawable k1;
    public final yt l1;
    public final oo9 m1;
    public final a11 n1;
    public boolean o1;
    public int p1;
    public final e q1;
    public final boolean r1;
    public final y01 s1;
    public float t1;
    public boolean u1;
    public float v1;
    public boolean w1;
    public boolean x1;
    public final RectF y1;
    public int z1;

    public e11(Context context, e eVar, d11 d11Var) {
        super(d11Var.b, d11Var.g, context, d11Var.a);
        b6b b6bVar;
        this.t1 = 0.4f;
        byte b = 1;
        this.u1 = true;
        this.v1 = 1.0f;
        this.w1 = false;
        this.y1 = new RectF();
        this.P1 = 1;
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = 0;
        this.C1 = 0;
        this.D1 = 0;
        this.E1 = true;
        this.F1 = false;
        this.H1 = false;
        this.N1 = -1;
        boolean z = d11Var.c;
        boolean z2 = d11Var.d;
        boolean z3 = d11Var.e;
        int i = d11Var.f;
        this.q1 = eVar;
        this.r1 = z;
        this.k1 = context.getDrawable(R.drawable.header_shadow).mutate();
        if (z2) {
            y01 y01Var = new y01(this, context, z3, z);
            this.s1 = y01Var;
            b6bVar = y01Var;
        } else {
            b6bVar = new z01(this, context, z3, z);
        }
        oo9 D0 = D0(context);
        this.m1 = D0;
        yt ytVar = new yt(b);
        this.l1 = ytVar;
        if (z3) {
            ytVar.k1(true);
        }
        D0.setLayoutManager(ytVar);
        y01 y01Var2 = this.s1;
        if (y01Var2 != null) {
            y01Var2.setBottomSheetContainerView(this.c);
            this.s1.setTargetListView(D0);
        }
        if (z) {
            D0.setHasFixedSize(true);
            D0.setAdapter(C0(D0));
            this.Q = b6bVar;
            b6bVar.addView(D0, tzg.c(-2.0f, -1));
        } else {
            D0.setAdapter(new c11(this, C0(D0), context));
            this.b = b6bVar;
            a11 a11Var = new a11(this, context, b6bVar);
            this.n1 = a11Var;
            qsd.h(ord.b5, this.K0, a11Var);
            qsd.l(a11Var, 5, ord.A6, this.K0);
            qsd.l(a11Var, 3, ord.t8, this.K0);
            a11Var.setBackButtonImage(R.drawable.ic_ab_back);
            qsd.l(a11Var, 1, ord.s8, this.K0);
            a11Var.setCastShadows(true);
            a11Var.setTitle(F0());
            a11Var.setActionBarMenuOnItemClick(new u8(this, (byte) 12));
            b6bVar.addView(D0);
            b6bVar.addView(a11Var, tzg.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            D0.l(new x(b6bVar, (byte) 10));
        }
        if (i == 2) {
            P0();
        }
        L0(b6bVar);
        R0();
    }

    public boolean A0(View view, float f, float f2) {
        return true;
    }

    public final void B0() {
        ud udVar = this.b0;
        if (udVar == null || this.b == null || this.t0 == null || !Q0() || this.r1) {
            return;
        }
        Rect bounds = this.t0.getBounds();
        if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
            udVar.d(((this.b.getMeasuredHeight() - bounds.top) - an.M(30.0f)) - ((int) this.b.getTranslationY()));
        } else {
            udVar.d(0);
        }
    }

    public no9 C0(oo9 oo9Var) {
        return new zc(this, (byte) 1);
    }

    public oo9 D0(Context context) {
        return new cw(this, context, this.K0, (byte) 2);
    }

    public int E0() {
        return an.M(56.0f);
    }

    public CharSequence F0() {
        return qo6.M0(2131753243, null);
    }

    public final boolean G0() {
        return gr2.h(ord.u0(ord.b5, this.K0)) > 0.699999988079071d;
    }

    public final void M0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.P1;
        Drawable drawable = this.k1;
        a11 a11Var = this.n1;
        if (i == 1) {
            boolean z = this.u1;
            float f = this.v1;
            if (z) {
                if (f != 1.0f) {
                    this.v1 = f + 0.10666667f;
                    frameLayout.invalidate();
                }
            } else if (f != 0.0f) {
                this.v1 = f - 0.10666667f;
                frameLayout.invalidate();
            }
            this.v1 = Utilities.i(this.v1, 1.0f, 0.0f);
            if (a11Var != null && a11Var.getVisibility() == 0 && a11Var.getAlpha() != 0.0f && this.v1 != 0.0f) {
                drawable.setBounds(this.v0, a11Var.getBottom(), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + a11Var.getBottom());
                drawable.setAlpha((int) (a11Var.getAlpha() * 255.0f * this.v1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.o1 = true;
        } else if (i == 2 && ((int) (this.v1 * 255.0f)) != 0 && this.u1) {
            drawable.setBounds(this.v0, a11Var.getBottom() + ((int) a11Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + a11Var.getBottom() + ((int) a11Var.getTranslationY()));
            drawable.setAlpha((int) (this.v1 * 255.0f));
            drawable.draw(canvas);
        }
        if (this.L1) {
            canvas.restore();
            this.L1 = false;
        }
    }

    public void N0(Canvas canvas, View view) {
        int i;
        this.L1 = false;
        if (this.r1) {
            return;
        }
        boolean z = this.I1;
        oo9 oo9Var = this.m1;
        if (z) {
            int height = oo9Var.getHeight();
            for (int i2 = 0; i2 < oo9Var.getChildCount(); i2++) {
                View childAt = oo9Var.getChildAt(i2);
                int U = RecyclerView.U(childAt);
                if (U != -1 && U != oo9Var.getAdapter().b() - 1) {
                    height = Math.min(height, childAt.getTop() + (this.H1 ? (int) childAt.getTranslationY() : 0));
                }
            }
            i = height - an.M(16.0f);
        } else {
            pp9 N = oo9Var.N(0);
            int i3 = -an.M(16.0f);
            if (N != null) {
                View view2 = N.a;
                i3 = view2.getBottom() - an.M(16.0f);
                if (this.H1) {
                    i = ((int) view2.getTranslationY()) + i3;
                }
            }
            i = i3;
        }
        int i4 = (i - ((this.A1 + this.B1) + this.C1)) + this.D1;
        if (this.w1 && this.x1) {
            i4 -= an.M(this.P1 == 2 ? 8.0f : 16.0f);
        }
        float f = i4;
        this.M1 = f;
        K0(f);
        int i5 = this.P1;
        float f2 = 1.0f;
        a11 a11Var = this.n1;
        if (i5 == 1) {
            float M = 1.0f - ((an.M(16.0f) + i4) / E0());
            if (M < 0.0f) {
                M = 0.0f;
            }
            an.Y3(a11Var, M != 0.0f, 1.0f, true, this.o1);
        } else if (i5 == 2) {
            float max = Math.max(((an.M(8.0f) + (i4 - this.D1)) + this.B1) - an.m, 0.0f);
            float f3 = this.G1.f(false, max == 0.0f ? 1.0f : 0.0f);
            if (f3 != 0.0f && f3 != 1.0f) {
                canvas.save();
                canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                this.L1 = true;
            }
            this.v1 = f3;
            f2 = an.V1(1.0f, 0.5f, f3);
            a11Var.e.setAlpha(f3);
            H0(f3);
            a11Var.e.setScaleX(f3);
            a11Var.e.setPivotY(r6.getMeasuredHeight() / 2.0f);
            a11Var.e.setScaleY(f3);
            i5b titleTextView = a11Var.getTitleTextView();
            titleTextView.setTranslationX(an.V1(an.M(21.0f) - titleTextView.getLeft(), 0.0f, f3) + 0.0f);
            if (this.K1) {
                titleTextView.setTranslationX(((a11Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
            }
            a11Var.setTranslationY(max);
            i4 -= an.Y1(f3, 0, an.M(13.0f) + (((this.z1 - this.A1) - this.B1) - this.C1));
            a11Var.getBackground().setBounds(0, an.Y1(f3, a11Var.getHeight(), 0), a11Var.getWidth(), a11Var.getHeight());
            boolean z2 = this.F1;
            if (f3 > 0.5f) {
                if (z2) {
                    this.F1 = false;
                    a11Var.setTag(1);
                }
            } else if (!z2) {
                this.F1 = true;
                a11Var.setTag(null);
            }
        }
        if (Q0()) {
            boolean z3 = this instanceof vq0;
            Drawable drawable = this.t0;
            if (z3) {
                drawable.setBounds(-an.M(6.0f), i4, an.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                drawable.setBounds(0, i4, view.getMeasuredWidth(), view.getMeasuredHeight());
            }
            B0();
            this.t0.draw(canvas);
            if (this.w1 && f2 > 0.0f) {
                int M2 = an.M(36.0f);
                int M3 = an.M(20.0f) + i4;
                float measuredWidth = (view.getMeasuredWidth() - M2) / 2.0f;
                float f4 = M3;
                float measuredWidth2 = (view.getMeasuredWidth() + M2) / 2.0f;
                float M4 = an.M(4.0f) + M3;
                RectF rectF = this.y1;
                rectF.set(measuredWidth, f4, measuredWidth2, M4);
                ord.q0.setColor(ord.u0(ord.rj, this.K0));
                ord.q0.setAlpha((int) (r15.getAlpha() * f2));
                canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
            }
        }
        I0(canvas, i4);
    }

    public final void O0() {
        oo9 oo9Var = this.m1;
        if (oo9Var == null || this.l1 == null || oo9Var.getChildCount() <= 0) {
            return;
        }
        View view = null;
        int i = -1;
        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i3 = 0; i3 < oo9Var.getChildCount(); i3++) {
            View childAt = oo9Var.getChildAt(i3);
            int U = RecyclerView.U(childAt);
            if (U >= 0 && childAt.getTop() < i2) {
                i2 = childAt.getTop();
                view = childAt;
                i = U;
            }
        }
        if (view != null) {
            this.N1 = i;
            this.O1 = this.b.getTop() + view.getTop();
            this.h1 = System.currentTimeMillis() + 80;
        }
    }

    public final void P0() {
        if (this.r1) {
            return;
        }
        this.P1 = 2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        this.A1 = currentActionBarHeight;
        this.z1 = currentActionBarHeight + an.m;
        this.B1 = an.M(16.0f);
        this.C1 = an.M(-20.0f);
        this.G1 = new go(this.b, 0L, 350L, d93.h);
        this.n1.e.setPivotX(0.0f);
        this.m1.setClipToPadding(true);
    }

    public boolean Q0() {
        return true;
    }

    public final void R0() {
        if (this.i1 != null) {
            LaunchActivity.N1.H(true, true, true);
            return;
        }
        a11 a11Var = this.n1;
        if (a11Var != null && a11Var.getTag() != null) {
            an.q3(this, G0());
            return;
        }
        e eVar = this.q1;
        if (eVar != null) {
            an.q3(this, eVar.isLightStatusBar());
        }
    }

    public void S0() {
        a11 a11Var = this.n1;
        if (a11Var != null) {
            a11Var.setTitle(F0());
        }
    }

    public final void T0() {
        a11 a11Var = this.n1;
        if (a11Var == null || TextUtils.equals(F0(), a11Var.getTitle())) {
            return;
        }
        a11Var.S(F0(), false, 350L, d93.h);
    }

    @Override // d01
    public void b0() {
        K0(this.M1);
        B0();
    }

    @Override // d01, si0
    public final boolean f() {
        a11 a11Var = this.n1;
        if (a11Var != null && a11Var.getTag() != null) {
            return G0();
        }
        e eVar = this.q1;
        return eVar != null ? eVar.isLightStatusBar() : G0();
    }

    @Override // d01
    public boolean z() {
        return false;
    }

    public final void z0() {
        oo9 oo9Var = this.m1;
        if (oo9Var == null || oo9Var.getLayoutManager() == null || this.N1 < 0) {
            return;
        }
        int top = (this.O1 - this.b.getTop()) - oo9Var.getPaddingTop();
        if (oo9Var.getLayoutManager() instanceof xh6) {
            ((xh6) oo9Var.getLayoutManager()).g1(this.N1, top);
        }
        this.N1 = -1;
    }

    public void H0(float f) {
    }

    public void K0(float f) {
    }

    public void L0(b6b b6bVar) {
    }

    public void I0(Canvas canvas, int i) {
    }

    public void J0(int i, int i2) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e11(e eVar, boolean z, boolean z2, krd krdVar) {
        this(r0, eVar, new d11(r1));
        Activity parentActivity = eVar.getParentActivity();
        d11 d11Var = new d11();
        d11Var.a = z;
        d11Var.c = false;
        d11Var.d = z2;
        d11Var.g = krdVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e11(Context context, e eVar, boolean z, boolean z2, krd krdVar) {
        this(context, eVar, new d11(r0));
        d11 d11Var = new d11();
        d11Var.a = z;
        d11Var.c = z2;
        d11Var.d = false;
        d11Var.g = krdVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e11(int i, krd krdVar, Context context, boolean z) {
        this(context, null, new d11(r0));
        d11 d11Var = new d11();
        d11Var.a = z;
        d11Var.c = false;
        d11Var.d = false;
        d11Var.f = i;
        d11Var.g = krdVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e11(Context context, e eVar, boolean z, boolean z2, int i, krd krdVar) {
        this(context, eVar, new d11(r0));
        d11 d11Var = new d11();
        d11Var.a = z;
        d11Var.c = false;
        d11Var.d = false;
        d11Var.e = z2;
        d11Var.f = i;
        d11Var.g = krdVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e11(int i, int i2, krd krdVar, Context context, boolean z) {
        this(context, null, new d11(r2));
        d11 d11Var = new d11();
        d11Var.a = z;
        d11Var.b = 2;
        d11Var.c = false;
        d11Var.d = false;
        d11Var.e = false;
        d11Var.f = i;
        d11Var.g = krdVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e11(e eVar, boolean z) {
        this(r0, eVar, new d11(r1));
        Activity parentActivity = eVar.getParentActivity();
        d11 d11Var = new d11();
        d11Var.a = false;
        d11Var.c = z;
        d11Var.g = eVar.getResourceProvider();
    }
}

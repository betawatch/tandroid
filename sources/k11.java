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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class k11 extends i01 {
    public static final /* synthetic */ int Q1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public io G1;
    public boolean H1;
    public boolean I1;
    public h04 J1;
    public boolean K1;
    public boolean L1;
    public float M1;
    public int N1;
    public int O1;
    public int P1;
    public final Drawable k1;
    public final au l1;
    public final uo9 m1;
    public final g11 n1;
    public boolean o1;
    public int p1;
    public final e q1;
    public final boolean r1;
    public final e11 s1;
    public float t1;
    public boolean u1;
    public float v1;
    public boolean w1;
    public boolean x1;
    public final RectF y1;
    public int z1;

    public k11(Context context, e eVar, j11 j11Var) {
        super(j11Var.b, j11Var.g, context, j11Var.a);
        i6b i6bVar;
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
        boolean z = j11Var.c;
        boolean z2 = j11Var.d;
        boolean z3 = j11Var.e;
        int i = j11Var.f;
        this.q1 = eVar;
        this.r1 = z;
        this.k1 = context.getDrawable(R.drawable.header_shadow).mutate();
        if (z2) {
            e11 e11Var = new e11(this, context, z3, z);
            this.s1 = e11Var;
            i6bVar = e11Var;
        } else {
            i6bVar = new f11(this, context, z3, z);
        }
        uo9 D0 = D0(context);
        this.m1 = D0;
        au auVar = new au(b);
        this.l1 = auVar;
        if (z3) {
            auVar.k1(true);
        }
        D0.setLayoutManager(auVar);
        e11 e11Var2 = this.s1;
        if (e11Var2 != null) {
            e11Var2.setBottomSheetContainerView(this.c);
            this.s1.setTargetListView(D0);
        }
        if (z) {
            D0.setHasFixedSize(true);
            D0.setAdapter(C0(D0));
            this.Q = i6bVar;
            i6bVar.addView(D0, mgf.c(-2.0f, -1));
        } else {
            D0.setAdapter(new i11(this, C0(D0), context));
            this.b = i6bVar;
            g11 g11Var = new g11(this, context, i6bVar);
            this.n1 = g11Var;
            n9c.h(l8c.b5, this.K0, g11Var);
            n9c.l(g11Var, 5, l8c.A6, this.K0);
            n9c.l(g11Var, 3, l8c.t8, this.K0);
            g11Var.setBackButtonImage(R.drawable.ic_ab_back);
            n9c.l(g11Var, 1, l8c.s8, this.K0);
            g11Var.setCastShadows(true);
            g11Var.setTitle(F0());
            g11Var.setActionBarMenuOnItemClick(new u8(this, (byte) 12));
            i6bVar.addView(D0);
            i6bVar.addView(g11Var, mgf.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            D0.l(new x(i6bVar, (byte) 10));
        }
        if (i == 2) {
            P0();
        }
        L0(i6bVar);
        R0();
    }

    @Override // i01
    public boolean A() {
        return false;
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
            udVar.d(((this.b.getMeasuredHeight() - bounds.top) - cn.M(30.0f)) - ((int) this.b.getTranslationY()));
        } else {
            udVar.d(0);
        }
    }

    public to9 C0(uo9 uo9Var) {
        return new j01(this, (byte) 0);
    }

    public uo9 D0(Context context) {
        return new ew(this, context, this.K0, (byte) 2);
    }

    public int E0() {
        return cn.M(56.0f);
    }

    public CharSequence F0() {
        return null;
    }

    public final boolean G0() {
        return or2.h(l8c.u0(l8c.b5, this.K0)) > 0.699999988079071d;
    }

    public final void M0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.P1;
        Drawable drawable = this.k1;
        g11 g11Var = this.n1;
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
            if (g11Var != null && g11Var.getVisibility() == 0 && g11Var.getAlpha() != 0.0f && this.v1 != 0.0f) {
                drawable.setBounds(this.v0, g11Var.getBottom(), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + g11Var.getBottom());
                drawable.setAlpha((int) (g11Var.getAlpha() * 255.0f * this.v1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.o1 = true;
        } else if (i == 2 && ((int) (this.v1 * 255.0f)) != 0 && this.u1) {
            drawable.setBounds(this.v0, g11Var.getBottom() + ((int) g11Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + g11Var.getBottom() + ((int) g11Var.getTranslationY()));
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
        uo9 uo9Var = this.m1;
        if (z) {
            int height = uo9Var.getHeight();
            for (int i2 = 0; i2 < uo9Var.getChildCount(); i2++) {
                View childAt = uo9Var.getChildAt(i2);
                int U = RecyclerView.U(childAt);
                if (U != -1 && U != uo9Var.getAdapter().b() - 1) {
                    height = Math.min(height, childAt.getTop() + (this.H1 ? (int) childAt.getTranslationY() : 0));
                }
            }
            i = height - cn.M(16.0f);
        } else {
            vp9 N = uo9Var.N(0);
            int i3 = -cn.M(16.0f);
            if (N != null) {
                View view2 = N.a;
                i3 = view2.getBottom() - cn.M(16.0f);
                if (this.H1) {
                    i = ((int) view2.getTranslationY()) + i3;
                }
            }
            i = i3;
        }
        int i4 = (i - ((this.A1 + this.B1) + this.C1)) + this.D1;
        if (this.w1 && this.x1) {
            i4 -= cn.M(this.P1 == 2 ? 8.0f : 16.0f);
        }
        float f = i4;
        this.M1 = f;
        K0(f);
        int i5 = this.P1;
        float f2 = 1.0f;
        g11 g11Var = this.n1;
        if (i5 == 1) {
            float M = 1.0f - ((cn.M(16.0f) + i4) / E0());
            if (M < 0.0f) {
                M = 0.0f;
            }
            cn.X3(g11Var, M != 0.0f, 1.0f, true, this.o1);
        } else if (i5 == 2) {
            float max = Math.max(((cn.M(8.0f) + (i4 - this.D1)) + this.B1) - cn.m, 0.0f);
            float f3 = this.G1.f(false, max == 0.0f ? 1.0f : 0.0f);
            if (f3 != 0.0f && f3 != 1.0f) {
                canvas.save();
                canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                this.L1 = true;
            }
            this.v1 = f3;
            f2 = cn.V1(1.0f, 0.5f, f3);
            g11Var.e.setAlpha(f3);
            H0(f3);
            g11Var.e.setScaleX(f3);
            g11Var.e.setPivotY(r6.getMeasuredHeight() / 2.0f);
            g11Var.e.setScaleY(f3);
            p5b titleTextView = g11Var.getTitleTextView();
            titleTextView.setTranslationX(cn.V1(cn.M(21.0f) - titleTextView.getLeft(), 0.0f, f3) + 0.0f);
            if (this.K1) {
                titleTextView.setTranslationX(((g11Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
            }
            g11Var.setTranslationY(max);
            i4 -= cn.Y1(f3, 0, cn.M(13.0f) + (((this.z1 - this.A1) - this.B1) - this.C1));
            g11Var.getBackground().setBounds(0, cn.Y1(f3, g11Var.getHeight(), 0), g11Var.getWidth(), g11Var.getHeight());
            boolean z2 = this.F1;
            if (f3 > 0.5f) {
                if (z2) {
                    this.F1 = false;
                    g11Var.setTag(1);
                }
            } else if (!z2) {
                this.F1 = true;
                g11Var.setTag(null);
            }
        }
        if (Q0()) {
            boolean z3 = this instanceof zq0;
            Drawable drawable = this.t0;
            if (z3) {
                drawable.setBounds(-cn.M(6.0f), i4, cn.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                drawable.setBounds(0, i4, view.getMeasuredWidth(), view.getMeasuredHeight());
            }
            B0();
            this.t0.draw(canvas);
            if (this.w1 && f2 > 0.0f) {
                int M2 = cn.M(36.0f);
                int M3 = cn.M(20.0f) + i4;
                float measuredWidth = (view.getMeasuredWidth() - M2) / 2.0f;
                float f4 = M3;
                float measuredWidth2 = (view.getMeasuredWidth() + M2) / 2.0f;
                float M4 = cn.M(4.0f) + M3;
                RectF rectF = this.y1;
                rectF.set(measuredWidth, f4, measuredWidth2, M4);
                l8c.q0.setColor(l8c.u0(l8c.rj, this.K0));
                l8c.q0.setAlpha((int) (r15.getAlpha() * f2));
                canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), l8c.q0);
            }
        }
        I0(canvas, i4);
    }

    public final void O0() {
        uo9 uo9Var = this.m1;
        if (uo9Var == null || this.l1 == null || uo9Var.getChildCount() <= 0) {
            return;
        }
        View view = null;
        int i = -1;
        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i3 = 0; i3 < uo9Var.getChildCount(); i3++) {
            View childAt = uo9Var.getChildAt(i3);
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
        this.z1 = currentActionBarHeight + cn.m;
        this.B1 = cn.M(16.0f);
        this.C1 = cn.M(-20.0f);
        this.G1 = new io(this.b, 0L, 350L, m93.h);
        this.n1.e.setPivotX(0.0f);
        this.m1.setClipToPadding(true);
    }

    public boolean Q0() {
        return true;
    }

    public final void R0() {
        if (this.i1 != null) {
            LaunchActivity.O1.H(true, true, true);
            return;
        }
        g11 g11Var = this.n1;
        if (g11Var != null && g11Var.getTag() != null) {
            cn.p3(this, G0());
            return;
        }
        e eVar = this.q1;
        if (eVar != null) {
            cn.p3(this, eVar.isLightStatusBar());
        }
    }

    public void S0() {
        g11 g11Var = this.n1;
        if (g11Var != null) {
            g11Var.setTitle(F0());
        }
    }

    public final void T0() {
        g11 g11Var = this.n1;
        if (g11Var == null || TextUtils.equals(F0(), g11Var.getTitle())) {
            return;
        }
        g11Var.R(F0(), false, 350L, m93.h);
    }

    @Override // i01
    public void b0() {
        K0(this.M1);
        B0();
    }

    @Override // i01, vi0
    public final boolean f() {
        g11 g11Var = this.n1;
        if (g11Var != null && g11Var.getTag() != null) {
            return G0();
        }
        e eVar = this.q1;
        return eVar != null ? eVar.isLightStatusBar() : G0();
    }

    public final void z0() {
        uo9 uo9Var = this.m1;
        if (uo9Var == null || uo9Var.getLayoutManager() == null || this.N1 < 0) {
            return;
        }
        int top = (this.O1 - this.b.getTop()) - uo9Var.getPaddingTop();
        if (uo9Var.getLayoutManager() instanceof di6) {
            ((di6) uo9Var.getLayoutManager()).g1(this.N1, top);
        }
        this.N1 = -1;
    }

    public void H0(float f) {
    }

    public void K0(float f) {
    }

    public void L0(i6b i6bVar) {
    }

    public void I0(Canvas canvas, int i) {
    }

    public void J0(int i, int i2) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k11(e eVar, boolean z, boolean z2, h8c h8cVar) {
        this(r0, eVar, new j11(r1));
        Activity parentActivity = eVar.getParentActivity();
        j11 j11Var = new j11();
        j11Var.a = z;
        j11Var.c = false;
        j11Var.d = z2;
        j11Var.g = h8cVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k11(Context context, e eVar, boolean z, boolean z2, h8c h8cVar) {
        this(context, eVar, new j11(r0));
        j11 j11Var = new j11();
        j11Var.a = z;
        j11Var.c = z2;
        j11Var.d = false;
        j11Var.g = h8cVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k11(int i, h8c h8cVar, Context context, boolean z) {
        this(context, null, new j11(r0));
        j11 j11Var = new j11();
        j11Var.a = z;
        j11Var.c = false;
        j11Var.d = false;
        j11Var.f = i;
        j11Var.g = h8cVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k11(Context context, e eVar, boolean z, boolean z2, int i, h8c h8cVar) {
        this(context, eVar, new j11(r0));
        j11 j11Var = new j11();
        j11Var.a = z;
        j11Var.c = false;
        j11Var.d = false;
        j11Var.e = z2;
        j11Var.f = i;
        j11Var.g = h8cVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k11(int i, int i2, h8c h8cVar, Context context, boolean z) {
        this(context, null, new j11(r2));
        j11 j11Var = new j11();
        j11Var.a = z;
        j11Var.b = 2;
        j11Var.c = false;
        j11Var.d = false;
        j11Var.e = false;
        j11Var.f = i;
        j11Var.g = h8cVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k11(e eVar, boolean z) {
        this(r0, eVar, new j11(r1));
        Activity parentActivity = eVar.getParentActivity();
        j11 j11Var = new j11();
        j11Var.a = false;
        j11Var.c = z;
        j11Var.g = eVar.getResourceProvider();
    }
}

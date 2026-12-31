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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class sz0 extends sy0 {
    public static final /* synthetic */ int Q1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public un G1;
    public boolean H1;
    public boolean I1;
    public lv3 J1;
    public boolean K1;
    public boolean L1;
    public float M1;
    public int N1;
    public int O1;
    public int P1;
    public final Drawable k1;
    public final nt l1;
    public final rb9 m1;
    public final pz0 n1;
    public boolean o1;
    public int p1;
    public final e q1;
    public final boolean r1;
    public final nz0 s1;
    public float t1;
    public boolean u1;
    public float v1;
    public boolean w1;
    public boolean x1;
    public final RectF y1;
    public int z1;

    public sz0(Context context, e eVar, rz0 rz0Var) {
        super(rz0Var.b, rz0Var.g, context, rz0Var.a);
        cqa cqaVar;
        this.t1 = 0.4f;
        byte b = 1;
        this.u1 = true;
        this.v1 = 1.0f;
        byte b2 = 0;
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
        boolean z = rz0Var.c;
        boolean z2 = rz0Var.d;
        boolean z3 = rz0Var.e;
        int i = rz0Var.f;
        this.q1 = eVar;
        this.r1 = z;
        this.k1 = context.getDrawable(R.drawable.header_shadow).mutate();
        if (z2) {
            nz0 nz0Var = new nz0(this, context, z3, z);
            this.s1 = nz0Var;
            cqaVar = nz0Var;
        } else {
            cqaVar = new oz0(this, context, z3, z);
        }
        rb9 C0 = C0(context);
        this.m1 = C0;
        nt ntVar = new nt(b);
        this.l1 = ntVar;
        if (z3) {
            ntVar.k1(true);
        }
        C0.setLayoutManager(ntVar);
        nz0 nz0Var2 = this.s1;
        if (nz0Var2 != null) {
            nz0Var2.setBottomSheetContainerView(this.c);
            this.s1.setTargetListView(C0);
        }
        if (z) {
            C0.setHasFixedSize(true);
            C0.setAdapter(B0(C0));
            this.Q = cqaVar;
            cqaVar.addView(C0, g2i.c(-2.0f, -1));
        } else {
            C0.setAdapter(new rq0(this, B0(C0), context));
            this.b = cqaVar;
            pz0 pz0Var = new pz0(this, context, cqaVar, b2);
            this.n1 = pz0Var;
            bwe.h(ave.b5, this.K0, pz0Var);
            bwe.l(pz0Var, 5, ave.A6, this.K0);
            bwe.l(pz0Var, 3, ave.t8, this.K0);
            pz0Var.setBackButtonImage(R.drawable.ic_ab_back);
            bwe.l(pz0Var, 1, ave.s8, this.K0);
            pz0Var.setCastShadows(true);
            pz0Var.setTitle(E0());
            pz0Var.setActionBarMenuOnItemClick(new u8(this, (byte) 12));
            cqaVar.addView(C0);
            cqaVar.addView(pz0Var, g2i.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            C0.l(new x(cqaVar, (byte) 10));
        }
        if (i == 2) {
            P0();
        }
        L0(cqaVar);
        R0();
    }

    public final void A0() {
        sd sdVar = this.b0;
        if (sdVar == null || this.b == null || this.t0 == null || !Q0() || this.r1) {
            return;
        }
        Rect bounds = this.t0.getBounds();
        if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
            sdVar.d(((this.b.getMeasuredHeight() - bounds.top) - pm.M(30.0f)) - ((int) this.b.getTranslationY()));
        } else {
            sdVar.d(0);
        }
    }

    public qb9 B0(rb9 rb9Var) {
        return new xc(this, (byte) 12);
    }

    public rb9 C0(Context context) {
        return new pv(this, context, this.K0, (byte) 2);
    }

    public int D0() {
        return pm.M(56.0f);
    }

    public CharSequence E0() {
        return rf6.M0(2131743644, null);
    }

    public final boolean F0() {
        return en2.h(ave.u0(ave.b5, this.K0)) > 0.699999988079071d;
    }

    public final void M0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.P1;
        Drawable drawable = this.k1;
        pz0 pz0Var = this.n1;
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
            if (pz0Var != null && pz0Var.getVisibility() == 0 && pz0Var.getAlpha() != 0.0f && this.v1 != 0.0f) {
                drawable.setBounds(this.v0, pz0Var.getBottom(), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + pz0Var.getBottom());
                drawable.setAlpha((int) (pz0Var.getAlpha() * 255.0f * this.v1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.o1 = true;
        } else if (i == 2 && ((int) (this.v1 * 255.0f)) != 0 && this.u1) {
            drawable.setBounds(this.v0, pz0Var.getBottom() + ((int) pz0Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + pz0Var.getBottom() + ((int) pz0Var.getTranslationY()));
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
        rb9 rb9Var = this.m1;
        if (z) {
            int height = rb9Var.getHeight();
            for (int i2 = 0; i2 < rb9Var.getChildCount(); i2++) {
                View childAt = rb9Var.getChildAt(i2);
                int U = RecyclerView.U(childAt);
                if (U != -1 && U != rb9Var.getAdapter().b() - 1) {
                    height = Math.min(height, childAt.getTop() + (this.H1 ? (int) childAt.getTranslationY() : 0));
                }
            }
            i = height - pm.M(16.0f);
        } else {
            rc9 N = rb9Var.N(0);
            int i3 = -pm.M(16.0f);
            if (N != null) {
                View view2 = N.a;
                i3 = view2.getBottom() - pm.M(16.0f);
                if (this.H1) {
                    i = ((int) view2.getTranslationY()) + i3;
                }
            }
            i = i3;
        }
        int i4 = (i - ((this.A1 + this.B1) + this.C1)) + this.D1;
        if (this.w1 && this.x1) {
            i4 -= pm.M(this.P1 == 2 ? 8.0f : 16.0f);
        }
        float f = i4;
        this.M1 = f;
        K0(f);
        int i5 = this.P1;
        float f2 = 1.0f;
        pz0 pz0Var = this.n1;
        if (i5 == 1) {
            float M = 1.0f - ((pm.M(16.0f) + i4) / D0());
            if (M < 0.0f) {
                M = 0.0f;
            }
            pm.Y3(pz0Var, M != 0.0f, 1.0f, true, this.o1);
        } else if (i5 == 2) {
            float max = Math.max(((pm.M(8.0f) + (i4 - this.D1)) + this.B1) - pm.m, 0.0f);
            float f3 = this.G1.f(false, max == 0.0f ? 1.0f : 0.0f);
            if (f3 != 0.0f && f3 != 1.0f) {
                canvas.save();
                canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                this.L1 = true;
            }
            this.v1 = f3;
            f2 = pm.V1(1.0f, 0.5f, f3);
            pz0Var.e.setAlpha(f3);
            H0(f3);
            pz0Var.e.setScaleX(f3);
            pz0Var.e.setPivotY(r6.getMeasuredHeight() / 2.0f);
            pz0Var.e.setScaleY(f3);
            kpa titleTextView = pz0Var.getTitleTextView();
            titleTextView.setTranslationX(pm.V1(pm.M(21.0f) - titleTextView.getLeft(), 0.0f, f3) + 0.0f);
            if (this.K1) {
                titleTextView.setTranslationX(((pz0Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
            }
            pz0Var.setTranslationY(max);
            i4 -= pm.Y1(f3, 0, pm.M(13.0f) + (((this.z1 - this.A1) - this.B1) - this.C1));
            pz0Var.getBackground().setBounds(0, pm.Y1(f3, pz0Var.getHeight(), 0), pz0Var.getWidth(), pz0Var.getHeight());
            boolean z2 = this.F1;
            if (f3 > 0.5f) {
                if (z2) {
                    this.F1 = false;
                    pz0Var.setTag(1);
                }
            } else if (!z2) {
                this.F1 = true;
                pz0Var.setTag(null);
            }
        }
        if (Q0()) {
            boolean z3 = this instanceof rp0;
            Drawable drawable = this.t0;
            if (z3) {
                drawable.setBounds(-pm.M(6.0f), i4, pm.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                drawable.setBounds(0, i4, view.getMeasuredWidth(), view.getMeasuredHeight());
            }
            A0();
            this.t0.draw(canvas);
            if (this.w1 && f2 > 0.0f) {
                int M2 = pm.M(36.0f);
                int M3 = pm.M(20.0f) + i4;
                float measuredWidth = (view.getMeasuredWidth() - M2) / 2.0f;
                float f4 = M3;
                float measuredWidth2 = (view.getMeasuredWidth() + M2) / 2.0f;
                float M4 = pm.M(4.0f) + M3;
                RectF rectF = this.y1;
                rectF.set(measuredWidth, f4, measuredWidth2, M4);
                ave.q0.setColor(ave.u0(ave.rj, this.K0));
                ave.q0.setAlpha((int) (r15.getAlpha() * f2));
                canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
            }
        }
        I0(canvas, i4);
    }

    public final void O0() {
        rb9 rb9Var = this.m1;
        if (rb9Var == null || this.l1 == null || rb9Var.getChildCount() <= 0) {
            return;
        }
        View view = null;
        int i = -1;
        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i3 = 0; i3 < rb9Var.getChildCount(); i3++) {
            View childAt = rb9Var.getChildAt(i3);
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
        this.z1 = currentActionBarHeight + pm.m;
        this.B1 = pm.M(16.0f);
        this.C1 = pm.M(-20.0f);
        this.G1 = new un(this.b, 0L, 350L, t43.h);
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
        pz0 pz0Var = this.n1;
        if (pz0Var != null && pz0Var.getTag() != null) {
            pm.q3(this, F0());
            return;
        }
        e eVar = this.q1;
        if (eVar != null) {
            pm.q3(this, eVar.isLightStatusBar());
        }
    }

    public void S0() {
        pz0 pz0Var = this.n1;
        if (pz0Var != null) {
            pz0Var.setTitle(E0());
        }
    }

    public final void T0() {
        pz0 pz0Var = this.n1;
        if (pz0Var == null || TextUtils.equals(E0(), pz0Var.getTitle())) {
            return;
        }
        pz0Var.S(E0(), false, 350L, t43.h);
    }

    @Override // sy0
    public void b0() {
        K0(this.M1);
        A0();
    }

    @Override // sy0, th0
    public final boolean f() {
        pz0 pz0Var = this.n1;
        if (pz0Var != null && pz0Var.getTag() != null) {
            return F0();
        }
        e eVar = this.q1;
        return eVar != null ? eVar.isLightStatusBar() : F0();
    }

    public final void y0() {
        rb9 rb9Var = this.m1;
        if (rb9Var == null || rb9Var.getLayoutManager() == null || this.N1 < 0) {
            return;
        }
        int top = (this.O1 - this.b.getTop()) - rb9Var.getPaddingTop();
        if (rb9Var.getLayoutManager() instanceof l86) {
            ((l86) rb9Var.getLayoutManager()).g1(this.N1, top);
        }
        this.N1 = -1;
    }

    @Override // sy0
    public boolean z() {
        return false;
    }

    public boolean z0(View view, float f, float f2) {
        return true;
    }

    public void H0(float f) {
    }

    public void K0(float f) {
    }

    public void L0(cqa cqaVar) {
    }

    public void I0(Canvas canvas, int i) {
    }

    public void J0(int i, int i2) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sz0(e eVar, boolean z, boolean z2, wue wueVar) {
        this(r0, eVar, new rz0(r1));
        Activity parentActivity = eVar.getParentActivity();
        rz0 rz0Var = new rz0();
        rz0Var.a = z;
        rz0Var.c = false;
        rz0Var.d = z2;
        rz0Var.g = wueVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sz0(Context context, e eVar, boolean z, boolean z2, wue wueVar) {
        this(context, eVar, new rz0(r0));
        rz0 rz0Var = new rz0();
        rz0Var.a = z;
        rz0Var.c = z2;
        rz0Var.d = false;
        rz0Var.g = wueVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sz0(int i, wue wueVar, Context context, boolean z) {
        this(context, null, new rz0(r0));
        rz0 rz0Var = new rz0();
        rz0Var.a = z;
        rz0Var.c = false;
        rz0Var.d = false;
        rz0Var.f = i;
        rz0Var.g = wueVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sz0(Context context, e eVar, boolean z, boolean z2, int i, wue wueVar) {
        this(context, eVar, new rz0(r0));
        rz0 rz0Var = new rz0();
        rz0Var.a = z;
        rz0Var.c = false;
        rz0Var.d = false;
        rz0Var.e = z2;
        rz0Var.f = i;
        rz0Var.g = wueVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sz0(int i, int i2, wue wueVar, Context context, boolean z) {
        this(context, null, new rz0(r2));
        rz0 rz0Var = new rz0();
        rz0Var.a = z;
        rz0Var.b = 2;
        rz0Var.c = false;
        rz0Var.d = false;
        rz0Var.e = false;
        rz0Var.f = i;
        rz0Var.g = wueVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sz0(e eVar, boolean z) {
        this(r0, eVar, new rz0(r1));
        Activity parentActivity = eVar.getParentActivity();
        rz0 rz0Var = new rz0();
        rz0Var.a = false;
        rz0Var.c = z;
        rz0Var.g = eVar.getResourceProvider();
    }
}

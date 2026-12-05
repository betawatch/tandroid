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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class mz0 extends ly0 {
    public static final /* synthetic */ int N1 = 0;
    public int A1;
    public boolean B1;
    public boolean C1;
    public um D1;
    public boolean E1;
    public boolean F1;
    public pv3 G1;
    public boolean H1;
    public boolean I1;
    public float J1;
    public int K1;
    public int L1;
    public int M1;
    public final Drawable h1;
    public final ms i1;
    public final td9 j1;
    public final iz0 k1;
    public boolean l1;
    public int m1;
    public final e n1;
    public final boolean o1;
    public final gz0 p1;
    public float q1;
    public boolean r1;
    public float s1;
    public boolean t1;
    public boolean u1;
    public final RectF v1;
    public int w1;
    public int x1;
    public int y1;
    public int z1;

    public mz0(Context context, e eVar, lz0 lz0Var) {
        super(lz0Var.b, lz0Var.g, context, lz0Var.a);
        bua buaVar;
        this.q1 = 0.4f;
        byte b = 1;
        this.r1 = true;
        this.s1 = 1.0f;
        this.t1 = false;
        this.v1 = new RectF();
        this.M1 = 1;
        this.w1 = 0;
        this.x1 = 0;
        this.y1 = 0;
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = true;
        this.C1 = false;
        this.E1 = false;
        this.K1 = -1;
        boolean z = lz0Var.c;
        boolean z2 = lz0Var.d;
        boolean z3 = lz0Var.e;
        int i = lz0Var.f;
        this.n1 = eVar;
        this.o1 = z;
        this.h1 = context.getDrawable(R.drawable.header_shadow).mutate();
        if (z2) {
            gz0 gz0Var = new gz0(this, context, z3, z);
            this.p1 = gz0Var;
            buaVar = gz0Var;
        } else {
            buaVar = new hz0(this, context, z3, z);
        }
        td9 C0 = C0(context);
        this.j1 = C0;
        ms msVar = new ms(b);
        this.i1 = msVar;
        if (z3) {
            msVar.k1(true);
        }
        C0.setLayoutManager(msVar);
        gz0 gz0Var2 = this.p1;
        if (gz0Var2 != null) {
            gz0Var2.setBottomSheetContainerView(this.c);
            this.p1.setTargetListView(C0);
        }
        if (z) {
            C0.setHasFixedSize(true);
            C0.setAdapter(B0(C0));
            this.N = buaVar;
            buaVar.addView(C0, j0f.c(-2.0f, -1));
        } else {
            C0.setAdapter(new kz0(this, B0(C0), context));
            this.b = buaVar;
            iz0 iz0Var = new iz0(this, context, buaVar);
            this.k1 = iz0Var;
            jwb.h(lvb.h5, this.H0, iz0Var);
            jwb.l(iz0Var, 5, lvb.G6, this.H0);
            jwb.l(iz0Var, 3, lvb.z8, this.H0);
            iz0Var.setBackButtonImage(R.drawable.ic_ab_back);
            jwb.l(iz0Var, 1, lvb.y8, this.H0);
            iz0Var.setCastShadows(true);
            iz0Var.setTitle(E0());
            iz0Var.setActionBarMenuOnItemClick(new s8(this, (byte) 11));
            buaVar.addView(C0);
            buaVar.addView(iz0Var, j0f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            C0.j(new y(buaVar, (byte) 9));
        }
        if (i == 2) {
            O0();
        }
        K0(buaVar);
        Q0();
    }

    public final void A0() {
        pc pcVar = this.Y;
        if (pcVar == null || this.b == null || this.q0 == null || !P0() || this.o1) {
            return;
        }
        Rect bounds = this.q0.getBounds();
        if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
            pcVar.c(((this.b.getMeasuredHeight() - bounds.top) - pl.M(30.0f)) - ((int) this.b.getTranslationY()));
        } else {
            pcVar.c(0);
        }
    }

    public sd9 B0(td9 td9Var) {
        return new my0(this, (byte) 6);
    }

    public td9 C0(Context context) {
        return new su(this, context, this.H0, (byte) 2);
    }

    public int D0() {
        return pl.M(56.0f);
    }

    public CharSequence E0() {
        return ag6.M0(2131743825, null);
    }

    public final boolean F0() {
        return mo2.h(lvb.v0(lvb.h5, this.H0)) > 0.699999988079071d;
    }

    public final void L0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.M1;
        Drawable drawable = this.h1;
        iz0 iz0Var = this.k1;
        if (i == 1) {
            boolean z = this.r1;
            float f = this.s1;
            if (z) {
                if (f != 1.0f) {
                    this.s1 = f + 0.10666667f;
                    frameLayout.invalidate();
                }
            } else if (f != 0.0f) {
                this.s1 = f - 0.10666667f;
                frameLayout.invalidate();
            }
            this.s1 = Utilities.i(this.s1, 1.0f, 0.0f);
            if (iz0Var != null && iz0Var.getVisibility() == 0 && iz0Var.getAlpha() != 0.0f && this.s1 != 0.0f) {
                drawable.setBounds(this.s0, iz0Var.getBottom(), frameLayout.getMeasuredWidth() - this.s0, drawable.getIntrinsicHeight() + iz0Var.getBottom());
                drawable.setAlpha((int) (iz0Var.getAlpha() * 255.0f * this.s1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.l1 = true;
        } else if (i == 2 && ((int) (this.s1 * 255.0f)) != 0 && this.r1) {
            drawable.setBounds(this.s0, iz0Var.getBottom() + ((int) iz0Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.s0, drawable.getIntrinsicHeight() + iz0Var.getBottom() + ((int) iz0Var.getTranslationY()));
            drawable.setAlpha((int) (this.s1 * 255.0f));
            drawable.draw(canvas);
        }
        if (this.I1) {
            canvas.restore();
            this.I1 = false;
        }
    }

    public void M0(Canvas canvas, View view) {
        int i;
        this.I1 = false;
        if (this.o1) {
            return;
        }
        boolean z = this.F1;
        td9 td9Var = this.j1;
        if (z) {
            int height = td9Var.getHeight();
            for (int i2 = 0; i2 < td9Var.getChildCount(); i2++) {
                View childAt = td9Var.getChildAt(i2);
                int S = RecyclerView.S(childAt);
                if (S != -1 && S != td9Var.getAdapter().b() - 1) {
                    height = Math.min(height, childAt.getTop() + (this.E1 ? (int) childAt.getTranslationY() : 0));
                }
            }
            i = height - pl.M(16.0f);
        } else {
            ue9 L = td9Var.L(0);
            int i3 = -pl.M(16.0f);
            if (L != null) {
                View view2 = L.a;
                i3 = view2.getBottom() - pl.M(16.0f);
                if (this.E1) {
                    i = ((int) view2.getTranslationY()) + i3;
                }
            }
            i = i3;
        }
        int i4 = (i - ((this.x1 + this.y1) + this.z1)) + this.A1;
        if (this.t1 && this.u1) {
            i4 -= pl.M(this.M1 == 2 ? 8.0f : 16.0f);
        }
        float f = i4;
        this.J1 = f;
        J0(f);
        int i5 = this.M1;
        float f2 = 1.0f;
        iz0 iz0Var = this.k1;
        if (i5 == 1) {
            float M = 1.0f - ((pl.M(16.0f) + i4) / D0());
            if (M < 0.0f) {
                M = 0.0f;
            }
            pl.V3(iz0Var, M != 0.0f, 1.0f, true, this.l1);
        } else if (i5 == 2) {
            float max = Math.max(((pl.M(8.0f) + (i4 - this.A1)) + this.y1) - pl.m, 0.0f);
            float e = this.D1.e(false, max == 0.0f ? 1.0f : 0.0f);
            if (e != 0.0f && e != 1.0f) {
                canvas.save();
                canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                this.I1 = true;
            }
            this.s1 = e;
            f2 = pl.T1(1.0f, 0.5f, e);
            iz0Var.e.setAlpha(e);
            G0(e);
            iz0Var.e.setScaleX(e);
            iz0Var.e.setPivotY(r6.getMeasuredHeight() / 2.0f);
            iz0Var.e.setScaleY(e);
            gta titleTextView = iz0Var.getTitleTextView();
            titleTextView.setTranslationX(pl.T1(pl.M(21.0f) - titleTextView.getLeft(), 0.0f, e) + 0.0f);
            if (this.H1) {
                titleTextView.setTranslationX(((iz0Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
            }
            iz0Var.setTranslationY(max);
            i4 -= pl.W1(e, 0, pl.M(13.0f) + (((this.w1 - this.x1) - this.y1) - this.z1));
            iz0Var.getBackground().setBounds(0, pl.W1(e, iz0Var.getHeight(), 0), iz0Var.getWidth(), iz0Var.getHeight());
            boolean z2 = this.C1;
            if (e > 0.5f) {
                if (z2) {
                    this.C1 = false;
                    iz0Var.setTag(1);
                }
            } else if (!z2) {
                this.C1 = true;
                iz0Var.setTag(null);
            }
        }
        if (P0()) {
            boolean z3 = this instanceof yo0;
            Drawable drawable = this.q0;
            if (z3) {
                drawable.setBounds(-pl.M(6.0f), i4, pl.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                drawable.setBounds(0, i4, view.getMeasuredWidth(), view.getMeasuredHeight());
            }
            A0();
            this.q0.draw(canvas);
            if (this.t1 && f2 > 0.0f) {
                int M2 = pl.M(36.0f);
                int M3 = pl.M(20.0f) + i4;
                float measuredWidth = (view.getMeasuredWidth() - M2) / 2.0f;
                float f3 = M3;
                float measuredWidth2 = (view.getMeasuredWidth() + M2) / 2.0f;
                float M4 = pl.M(4.0f) + M3;
                RectF rectF = this.v1;
                rectF.set(measuredWidth, f3, measuredWidth2, M4);
                lvb.s0.setColor(lvb.v0(lvb.zj, this.H0));
                lvb.s0.setAlpha((int) (r15.getAlpha() * f2));
                canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
            }
        }
        H0(canvas, i4);
    }

    public final void N0() {
        td9 td9Var = this.j1;
        if (td9Var == null || this.i1 == null || td9Var.getChildCount() <= 0) {
            return;
        }
        View view = null;
        int i = -1;
        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i3 = 0; i3 < td9Var.getChildCount(); i3++) {
            View childAt = td9Var.getChildAt(i3);
            int S = RecyclerView.S(childAt);
            if (S >= 0 && childAt.getTop() < i2) {
                i2 = childAt.getTop();
                view = childAt;
                i = S;
            }
        }
        if (view != null) {
            this.K1 = i;
            this.L1 = this.b.getTop() + view.getTop();
            this.e1 = System.currentTimeMillis() + 80;
        }
    }

    public final void O0() {
        if (this.o1) {
            return;
        }
        this.M1 = 2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        this.x1 = currentActionBarHeight;
        this.w1 = currentActionBarHeight + pl.m;
        this.y1 = pl.M(16.0f);
        this.z1 = pl.M(-20.0f);
        this.D1 = new um(this.b, 0L, 350L, j63.h);
        this.k1.e.setPivotX(0.0f);
        this.j1.setClipToPadding(true);
    }

    public boolean P0() {
        return true;
    }

    public final void Q0() {
        if (this.f1 != null) {
            LaunchActivity.H1.H(true, true, true);
            return;
        }
        iz0 iz0Var = this.k1;
        if (iz0Var != null && iz0Var.getTag() != null) {
            pl.n3(this, F0());
            return;
        }
        e eVar = this.n1;
        if (eVar != null) {
            pl.n3(this, eVar.isLightStatusBar());
        }
    }

    public void R0() {
        iz0 iz0Var = this.k1;
        if (iz0Var != null) {
            iz0Var.setTitle(E0());
        }
    }

    public final void S0() {
        iz0 iz0Var = this.k1;
        if (iz0Var == null || TextUtils.equals(E0(), iz0Var.getTitle())) {
            return;
        }
        iz0Var.R(E0(), false, 350L, j63.h);
    }

    @Override // ly0
    public void b0() {
        J0(this.J1);
        A0();
    }

    @Override // ly0, yg0
    public final boolean f() {
        iz0 iz0Var = this.k1;
        if (iz0Var != null && iz0Var.getTag() != null) {
            return F0();
        }
        e eVar = this.n1;
        return eVar != null ? eVar.isLightStatusBar() : F0();
    }

    public final void y0() {
        td9 td9Var = this.j1;
        if (td9Var == null || td9Var.getLayoutManager() == null || this.K1 < 0) {
            return;
        }
        int top = (this.L1 - this.b.getTop()) - td9Var.getPaddingTop();
        if (td9Var.getLayoutManager() instanceof g96) {
            ((g96) td9Var.getLayoutManager()).g1(this.K1, top);
        }
        this.K1 = -1;
    }

    @Override // ly0
    public boolean z() {
        return false;
    }

    public boolean z0(View view, float f, float f2) {
        return true;
    }

    public void G0(float f) {
    }

    public void J0(float f) {
    }

    public void K0(bua buaVar) {
    }

    public void H0(Canvas canvas, int i) {
    }

    public void I0(int i, int i2) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mz0(e eVar, boolean z, boolean z2, hvb hvbVar) {
        this(r0, eVar, new lz0(r1));
        Activity parentActivity = eVar.getParentActivity();
        lz0 lz0Var = new lz0();
        lz0Var.a = z;
        lz0Var.c = false;
        lz0Var.d = z2;
        lz0Var.g = hvbVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mz0(Context context, e eVar, boolean z, boolean z2, hvb hvbVar) {
        this(context, eVar, new lz0(r0));
        lz0 lz0Var = new lz0();
        lz0Var.a = z;
        lz0Var.c = z2;
        lz0Var.d = false;
        lz0Var.g = hvbVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mz0(int i, hvb hvbVar, Context context, boolean z) {
        this(context, (e) null, new lz0(r0));
        lz0 lz0Var = new lz0();
        lz0Var.a = z;
        lz0Var.c = false;
        lz0Var.d = false;
        lz0Var.f = i;
        lz0Var.g = hvbVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mz0(Context context, e eVar, boolean z, boolean z2, int i, hvb hvbVar) {
        this(context, eVar, new lz0(r0));
        lz0 lz0Var = new lz0();
        lz0Var.a = z;
        lz0Var.c = false;
        lz0Var.d = false;
        lz0Var.e = z2;
        lz0Var.f = i;
        lz0Var.g = hvbVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mz0(hvb hvbVar, Context context, boolean z) {
        this(context, (e) null, new lz0(r0));
        lz0 lz0Var = new lz0();
        lz0Var.a = z;
        lz0Var.b = 2;
        lz0Var.c = false;
        lz0Var.d = false;
        lz0Var.e = false;
        lz0Var.f = 2;
        lz0Var.g = hvbVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mz0(e eVar, boolean z) {
        this(r0, eVar, new lz0(r1));
        Activity parentActivity = eVar.getParentActivity();
        lz0 lz0Var = new lz0();
        lz0Var.a = false;
        lz0Var.c = z;
        lz0Var.g = eVar.getResourceProvider();
    }
}

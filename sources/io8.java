// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class io8 extends nx0 implements hq7 {
    public static final /* synthetic */ int I1 = 0;
    public int A1;
    public int B1;
    public float C1;
    public final gp8 D1;
    public int E1;
    public int F1;
    public int G1;
    public x10 H1;
    public final e l1;
    public final zn8 m1;
    public final ArrayList n1;
    public float o1;
    public float p1;
    public boolean q1;
    public final eo8 r1;
    public final st s1;
    public int t1;
    public final FrameLayout u1;
    public boolean v1;
    public final dkb w1;
    public final byte x1;
    public final boolean y1;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public io8(e eVar, Context context, int i, boolean z, int i2, boolean z2, gp8 gp8Var, trb trbVar) {
        super(1, trbVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.n1 = arrayList;
        this.E1 = lq7.d4;
        this.l1 = eVar;
        this.D1 = gp8Var;
        L(xrb.h5);
        this.x1 = i2;
        this.y1 = z2;
        this.w1 = ekb.h(hl.w2(null, R.raw.star_loader));
        i46 i46Var = new i46((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.p0(i, arrayList, false);
            PremiumPreviewFragment.p0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.q0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new fp8(40, R.drawable.gift, xd6.M0(2131750794, null), xd6.M0(2131750793, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.n1.size()) {
                i3 = 0;
                break;
            } else if (((fp8) this.n1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            fp8 fp8Var = (fp8) this.n1.get(i3);
            this.n1.clear();
            this.n1.add(fp8Var);
            i3 = 0;
        }
        fp8 fp8Var2 = (fp8) this.n1.get(i3);
        this.v0 = false;
        this.w0 = false;
        this.T0 = false;
        lo8 lo8Var = new lo8(xrb.Rk, xrb.Sk, xrb.Tk, -1, null);
        lo8Var.o = 1.1f;
        lo8Var.p = 1.5f;
        lo8Var.q = -0.2f;
        lo8Var.m = true;
        st stVar = new st(this, getContext(), lo8Var, (byte) 22);
        this.s1 = stVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.u1 = frameLayout;
        frameLayout.setContentDescription(xd6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = hl.M(12.0f);
        int o = fn2.o(-1, 40);
        int o2 = fn2.o(-1, 100);
        imageView.setBackground(xrb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, rwe.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ao8
            public final /* synthetic */ io8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                io8 io8Var = this.b;
                switch (b2) {
                    case 0:
                        io8Var.dismiss();
                        break;
                    default:
                        io8Var.dismiss();
                        break;
                }
            }
        });
        i46Var.addView(stVar, rwe.t(-1, -2, 1, 0, 16, 0, 0));
        eo8 eo8Var = new eo8(this, getContext());
        this.r1 = eo8Var;
        eo8Var.setOverScrollMode(2);
        eo8Var.setOffscreenPageLimit(0);
        eo8Var.setAdapter(new id5(this, (byte) 2));
        this.A1 = i3;
        eo8Var.setCurrentItem(i3);
        i46Var.addView(eo8Var, rwe.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        i46Var.addView(frameLayout, rwe.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        zw0 zw0Var = new zw0(getContext(), eo8Var, this.n1.size());
        eo8Var.b(new fo8(this, zw0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(i46Var);
        linearLayout.setOrientation(1);
        int i4 = xrb.V8;
        int i5 = xrb.P9;
        zw0Var.n = i4;
        zw0Var.r = i5;
        if (!z2) {
            linearLayout.addView(zw0Var, rwe.t(this.n1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        zn8 zn8Var = new zn8(trbVar, getContext(), true);
        this.m1 = zn8Var;
        zn8Var.w.setOnClickListener(new q73(this, eVar, z2, fp8Var2, (byte) 5));
        zn8Var.h.setOnClickListener(new View.OnClickListener(this) { // from class: ao8
            public final /* synthetic */ io8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                io8 io8Var = this.b;
                switch (b22) {
                    case 0:
                        io8Var.dismiss();
                        break;
                    default:
                        io8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(zn8Var, rwe.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        vsb.h(xrb.h5, trbVar, frameLayout2);
        linearLayout.addView(frameLayout2, rwe.r(-1, 68, 80));
        if (i2 == 40) {
            zn8Var.c(sya.l2(xd6.M0(2131743535, null)), true, false);
        } else if (wec.h(i).p()) {
            zn8Var.c(xd6.M0(2131747550, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.O = scrollView;
        qu6.d0(i).q1();
        F0();
        this.U0 = (byte) 83;
        go8 go8Var = new go8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = go8Var;
        int i6 = this.u0;
        go8Var.setPadding(i6, this.t0 - 1, i6, 0);
    }

    @Override // nx0
    public final boolean D() {
        int i = 0;
        while (true) {
            eo8 eo8Var = this.r1;
            if (i >= eo8Var.getChildCount()) {
                return true;
            }
            ho8 ho8Var = (ho8) eo8Var.getChildAt(i);
            if (ho8Var.a == this.A1) {
                if (ho8Var.f instanceof lg0) {
                    return !((lg0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void E0() {
        eo8 eo8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            eo8Var = this.r1;
            if (i3 >= eo8Var.getChildCount()) {
                break;
            }
            ho8 ho8Var = (ho8) eo8Var.getChildAt(i3);
            int i4 = ho8Var.a;
            ViewGroup viewGroup = ho8Var.f;
            if (i4 == this.A1 && (viewGroup instanceof lg0) && ((m2 = ((lg0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (ho8Var.a == this.B1 && (viewGroup instanceof lg0) && ((m = ((lg0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.F1;
        if (i >= 0) {
            float f = 1.0f - this.C1;
            i5 = Math.min(i5, (int) se4.A(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.C1;
            i5 = Math.min(i5, (int) se4.A(1.0f, f2, this.F1, i2 * f2));
        }
        float f3 = 1.0f - this.p1;
        FrameLayout frameLayout = this.u1;
        frameLayout.setAlpha(f3);
        if (this.o1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z = this.q1;
        st stVar = this.s1;
        stVar.setTranslationX((z ? stVar.getMeasuredWidth() : -stVar.getMeasuredWidth()) * this.p1);
        if (i5 != this.G1) {
            this.G1 = i5;
            for (int i6 = 0; i6 < eo8Var.getChildCount(); i6++) {
                if (!((ho8) eo8Var.getChildAt(i6)).h) {
                    eo8Var.getChildAt(i6).setTranslationY(this.G1);
                }
            }
            stVar.setTranslationY(this.G1);
            frameLayout.setTranslationY(this.G1);
            this.b.invalidate();
            hl.U3(this.H1, this.G1 < hl.M(this.x1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public final void F0() {
        boolean z = this.z1;
        zn8 zn8Var = this.m1;
        if (z) {
            zn8Var.f.setText(xd6.M0(2131754938, null));
            return;
        }
        if (!this.y1) {
            zn8Var.f.setText(PremiumPreviewFragment.r0(this.a, this.D1));
            return;
        }
        byte b = this.x1;
        if (b == 4) {
            zn8Var.f.setText(xd6.M0(2131743506, null));
            zn8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            zn8Var.f.setText(xd6.M0(2131754938, null));
        } else {
            zn8Var.f.setText(xd6.M0(2131743507, null));
            zn8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public final void G0() {
        this.z1 = true;
        zn8 zn8Var = this.m1;
        zn8Var.r = false;
        zn8Var.d(true);
        F0();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.m5 || i == lq7.j5) {
            F0();
            return;
        }
        if (i == lq7.i5) {
            boolean p = wec.h(this.a).p();
            zn8 zn8Var = this.m1;
            if (p) {
                zn8Var.c(xd6.M0(2131747550, null), false, true);
            } else {
                zn8Var.r = false;
                zn8Var.d(true);
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        lq7.e().n(this, lq7.m5);
        lq7.f(this.a).n(this, lq7.j5);
        lq7.f(this.a).n(this, lq7.i5);
        lq7.e().k(lq7.k1, 16);
    }

    @Override // nx0
    public final boolean k0() {
        eo8 eo8Var = this.r1;
        if (eo8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((ho8) eo8Var.getChildAt(0)).f;
            if (viewGroup instanceof wn8) {
                wn8 wn8Var = (wn8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                wn8Var.setOffset(r0.getMeasuredWidth());
                this.v1 = true;
                ofFloat.addUpdateListener(new ce0(wn8Var, (byte) 11));
                ofFloat.addListener(new fh8((Object) this, (Object) wn8Var, (byte) 1));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(v43.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // nx0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        lq7.e().b(this, lq7.m5);
        lq7.f(this.a).b(this, lq7.j5);
        lq7.f(this.a).b(this, lq7.i5);
        x10 x10Var = new x10((byte) 5, getContext(), this);
        this.H1 = x10Var;
        vsb.h(xrb.h5, this.J0, x10Var);
        vsb.l(this.H1, 5, xrb.G6, this.J0);
        vsb.l(this.H1, 3, xrb.z8, this.J0);
        x10 x10Var2 = this.H1;
        int i = xrb.y8;
        vsb.l(x10Var2, 1, i, this.J0);
        vsb.b(this.H1, i, this.J0, true);
        this.H1.setCastShadows(true);
        this.H1.setExtraHeight(hl.M(2.0f));
        this.H1.setBackButtonImage(R.drawable.ic_ab_back);
        this.H1.setActionBarMenuOnItemClick(new co5(this, (byte) 27));
        this.b.addView(this.H1, rwe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.H1.getLayoutParams()).topMargin = (-this.t0) - hl.M(2.0f);
        hl.U3(this.H1, false, 1.0f, true, false);
        int i2 = this.A1;
        ArrayList arrayList = this.n1;
        if (((fp8) arrayList.get(i2)).a == 14) {
            this.H1.setTitle(xd6.M0(2131743452, null));
            this.H1.requestLayout();
            return;
        }
        if (((fp8) arrayList.get(this.A1)).a == 28) {
            this.H1.setTitle(xd6.M0(2131743897, null));
            this.H1.requestLayout();
            return;
        }
        byte b = ((fp8) arrayList.get(this.A1)).a;
        x10 x10Var3 = this.H1;
        if (b == 40) {
            x10Var3.setTitle(xd6.M0(2131750794, null));
            this.H1.requestLayout();
        } else {
            x10Var3.setTitle(xd6.M0(2131751306, null));
            this.H1.requestLayout();
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        lq7.e().k(lq7.j1, 16);
    }

    public io8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public io8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public io8(e eVar, Context context, int i, boolean z, int i2, boolean z2, gp8 gp8Var) {
        this(eVar, context, i, z, i2, z2, gp8Var, r0);
        trb trbVar;
        if (eVar == null) {
            trbVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().H0) {
            trbVar = eVar.getLastStoryViewer().E;
        } else {
            trbVar = eVar.getResourceProvider();
        }
    }

    public io8(int i, trb trbVar, Context context) {
        this(null, context, wec.t0, false, i, true, null, trbVar);
    }
}

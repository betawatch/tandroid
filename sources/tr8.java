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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tr8 extends qy0 implements ut7 {
    public static final /* synthetic */ int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public a30 D1;
    public final e h1;
    public final kr8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final pr8 n1;
    public final ku o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final xnb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final qs8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public tr8(e eVar, Context context, int i, boolean z, int i2, boolean z2, qs8 qs8Var, nvb nvbVar) {
        super(1, nvbVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = yt7.d4;
        this.h1 = eVar;
        this.z1 = qs8Var;
        H(svb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = ynb.h(ul.x2(null, R.raw.star_loader));
        p66 p66Var = new p66((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.r0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new ps8(40, R.drawable.gift, fg6.M0(2131750795, null), fg6.M0(2131750794, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.j1.size()) {
                i3 = 0;
                break;
            } else if (((ps8) this.j1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            ps8 ps8Var = (ps8) this.j1.get(i3);
            this.j1.clear();
            this.j1.add(ps8Var);
            i3 = 0;
        }
        ps8 ps8Var2 = (ps8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        wr8 wr8Var = new wr8(svb.Pk, svb.Qk, svb.Rk, -1, null);
        wr8Var.o = 1.1f;
        wr8Var.p = 1.5f;
        wr8Var.q = -0.2f;
        wr8Var.m = true;
        ku kuVar = new ku(this, getContext(), wr8Var, (byte) 22);
        this.o1 = kuVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(fg6.M0(2131751999, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = ul.M(12.0f);
        int o = qo2.o(-1, 40);
        int o2 = qo2.o(-1, 100);
        imageView.setBackground(svb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, n0f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: lr8
            public final /* synthetic */ tr8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                tr8 tr8Var = this.b;
                switch (b2) {
                    case 0:
                        tr8Var.dismiss();
                        break;
                    default:
                        tr8Var.dismiss();
                        break;
                }
            }
        });
        p66Var.addView(kuVar, n0f.t(-1, -2, 1, 0, 16, 0, 0));
        pr8 pr8Var = new pr8(this, getContext());
        this.n1 = pr8Var;
        pr8Var.setOverScrollMode(2);
        pr8Var.setOffscreenPageLimit(0);
        pr8Var.setAdapter(new pf5(this, (byte) 2));
        this.w1 = i3;
        pr8Var.setCurrentItem(i3);
        p66Var.addView(pr8Var, n0f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        p66Var.addView(frameLayout, n0f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        cy0 cy0Var = new cy0(getContext(), pr8Var, this.j1.size());
        pr8Var.b(new qr8(this, cy0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(p66Var);
        linearLayout.setOrientation(1);
        int i4 = svb.V8;
        int i5 = svb.P9;
        cy0Var.n = i4;
        cy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(cy0Var, n0f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        kr8 kr8Var = new kr8(nvbVar, getContext(), true);
        this.i1 = kr8Var;
        kr8Var.w.setOnClickListener(new i93(this, eVar, z2, ps8Var2, (byte) 6));
        kr8Var.h.setOnClickListener(new View.OnClickListener(this) { // from class: lr8
            public final /* synthetic */ tr8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                tr8 tr8Var = this.b;
                switch (b22) {
                    case 0:
                        tr8Var.dismiss();
                        break;
                    default:
                        tr8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(kr8Var, n0f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        qwb.h(svb.h5, nvbVar, frameLayout2);
        linearLayout.addView(frameLayout2, n0f.r(-1, 68, 80));
        if (i2 == 40) {
            kr8Var.c(m2b.f2(fg6.M0(2131743485, null)), true, false);
        } else if (uic.h(i).p()) {
            kr8Var.c(fg6.M0(2131747506, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        yw6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        rr8 rr8Var = new rr8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = rr8Var;
        int i6 = this.s0;
        rr8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override // qy0
    public final boolean A() {
        int i = 0;
        while (true) {
            pr8 pr8Var = this.n1;
            if (i >= pr8Var.getChildCount()) {
                return true;
            }
            sr8 sr8Var = (sr8) pr8Var.getChildAt(i);
            if (sr8Var.a == this.w1) {
                if (sr8Var.f instanceof oh0) {
                    return !((oh0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        kr8 kr8Var = this.i1;
        kr8Var.r = false;
        kr8Var.d(true);
        z0();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.o5 || i == yt7.l5) {
            z0();
            return;
        }
        if (i == yt7.k5) {
            boolean p = uic.h(this.a).p();
            kr8 kr8Var = this.i1;
            if (p) {
                kr8Var.c(fg6.M0(2131747506, null), false, true);
            } else {
                kr8Var.r = false;
                kr8Var.d(true);
            }
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        yt7.e().n(this, yt7.o5);
        yt7.f(this.a).n(this, yt7.l5);
        yt7.f(this.a).n(this, yt7.k5);
        yt7.e().k(yt7.m1, 16);
    }

    @Override // qy0
    public final boolean f0() {
        pr8 pr8Var = this.n1;
        if (pr8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((sr8) pr8Var.getChildAt(0)).f;
            if (viewGroup instanceof hr8) {
                hr8 hr8Var = (hr8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                hr8Var.setOffset(r0.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new ff0(hr8Var, (byte) 11));
                ofFloat.addListener(new li8((Object) this, (Object) hr8Var, (byte) 2));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(n63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // qy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yt7.e().b(this, yt7.o5);
        yt7.f(this.a).b(this, yt7.l5);
        yt7.f(this.a).b(this, yt7.k5);
        a30 a30Var = new a30((byte) 4, getContext(), this);
        this.D1 = a30Var;
        qwb.h(svb.h5, this.H0, a30Var);
        qwb.l(this.D1, 5, svb.G6, this.H0);
        qwb.l(this.D1, 3, svb.z8, this.H0);
        a30 a30Var2 = this.D1;
        int i = svb.y8;
        qwb.l(a30Var2, 1, i, this.H0);
        qwb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(ul.M(2.0f));
        this.D1.setBackButtonImage(R.drawable.ic_ab_back);
        this.D1.setActionBarMenuOnItemClick(new mw5(this, (byte) 26));
        this.b.addView(this.D1, n0f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - ul.M(2.0f);
        ul.V3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((ps8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(fg6.M0(2131743402, null));
            this.D1.requestLayout();
            return;
        }
        if (((ps8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(fg6.M0(2131743847, null));
            this.D1.requestLayout();
            return;
        }
        byte b = ((ps8) arrayList.get(this.w1)).a;
        a30 a30Var3 = this.D1;
        if (b == 40) {
            a30Var3.setTitle(fg6.M0(2131750795, null));
            this.D1.requestLayout();
        } else {
            a30Var3.setTitle(fg6.M0(2131751307, null));
            this.D1.requestLayout();
        }
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        yt7.e().k(yt7.l1, 16);
    }

    public final void y0() {
        pr8 pr8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            pr8Var = this.n1;
            if (i3 >= pr8Var.getChildCount()) {
                break;
            }
            sr8 sr8Var = (sr8) pr8Var.getChildAt(i3);
            int i4 = sr8Var.a;
            ViewGroup viewGroup = sr8Var.f;
            if (i4 == this.w1 && (viewGroup instanceof oh0) && ((m2 = ((oh0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (sr8Var.a == this.x1 && (viewGroup instanceof oh0) && ((m = ((oh0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.B1;
        if (i >= 0) {
            float f = 1.0f - this.y1;
            i5 = Math.min(i5, (int) xg4.A(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.y1;
            i5 = Math.min(i5, (int) xg4.A(1.0f, f2, this.B1, i2 * f2));
        }
        float f3 = 1.0f - this.l1;
        FrameLayout frameLayout = this.q1;
        frameLayout.setAlpha(f3);
        if (this.k1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z = this.m1;
        ku kuVar = this.o1;
        kuVar.setTranslationX((z ? kuVar.getMeasuredWidth() : -kuVar.getMeasuredWidth()) * this.l1);
        if (i5 != this.C1) {
            this.C1 = i5;
            for (int i6 = 0; i6 < pr8Var.getChildCount(); i6++) {
                if (!((sr8) pr8Var.getChildAt(i6)).h) {
                    pr8Var.getChildAt(i6).setTranslationY(this.C1);
                }
            }
            kuVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            ul.V3(this.D1, this.C1 < ul.M(this.t1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        kr8 kr8Var = this.i1;
        if (z) {
            kr8Var.f.setText(fg6.M0(2131754938, null));
            return;
        }
        if (!this.u1) {
            kr8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.z1));
            return;
        }
        byte b = this.t1;
        if (b == 4) {
            kr8Var.f.setText(fg6.M0(2131743456, null));
            kr8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            kr8Var.f.setText(fg6.M0(2131754938, null));
        } else {
            kr8Var.f.setText(fg6.M0(2131743457, null));
            kr8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public tr8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public tr8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tr8(e eVar, Context context, int i, boolean z, int i2, boolean z2, qs8 qs8Var) {
        this(eVar, context, i, z, i2, z2, qs8Var, r0);
        nvb nvbVar;
        if (eVar == null) {
            nvbVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().H0) {
            nvbVar = eVar.getLastStoryViewer().E;
        } else {
            nvbVar = eVar.getResourceProvider();
        }
    }

    public tr8(int i, nvb nvbVar, Context context) {
        this(null, context, uic.t0, false, i, true, null, nvbVar);
    }
}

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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class os8 extends vy0 implements nu7 {
    public static final /* synthetic */ int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public e30 D1;
    public final e h1;
    public final fs8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final ks8 n1;
    public final f6a o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final pob s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final lt8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public os8(e eVar, Context context, int i, boolean z, int i2, boolean z2, lt8 lt8Var, ewb ewbVar) {
        super(1, ewbVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = ru7.d4;
        this.h1 = eVar;
        this.z1 = lt8Var;
        H(jwb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = qob.h(am.y2(null, R.raw.star_loader));
        u76 u76Var = new u76((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.r0(i, arrayList, false);
            PremiumPreviewFragment.r0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.s0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new kt8(40, R.drawable.gift, jh6.M0(2131750796, null), jh6.M0(2131750795, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.j1.size()) {
                i3 = 0;
                break;
            } else if (((kt8) this.j1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            kt8 kt8Var = (kt8) this.j1.get(i3);
            this.j1.clear();
            this.j1.add(kt8Var);
            i3 = 0;
        }
        kt8 kt8Var2 = (kt8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        rs8 rs8Var = new rs8(jwb.Pk, jwb.Qk, jwb.Rk, -1, null);
        rs8Var.o = 1.1f;
        rs8Var.p = 1.5f;
        rs8Var.q = -0.2f;
        rs8Var.m = true;
        f6a f6aVar = new f6a(this, getContext(), rs8Var, (byte) 23);
        this.o1 = f6aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(jh6.M0(2131752000, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = am.M(12.0f);
        int o = vo2.o(-1, 40);
        int o2 = vo2.o(-1, 100);
        imageView.setBackground(jwb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, b1f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: gs8
            public final /* synthetic */ os8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                os8 os8Var = this.b;
                switch (b2) {
                    case 0:
                        os8Var.dismiss();
                        break;
                    default:
                        os8Var.dismiss();
                        break;
                }
            }
        });
        u76Var.addView(f6aVar, b1f.t(-1, -2, 1, 0, 16, 0, 0));
        ks8 ks8Var = new ks8(this, getContext());
        this.n1 = ks8Var;
        ks8Var.setOverScrollMode(2);
        ks8Var.setOffscreenPageLimit(0);
        ks8Var.setAdapter(new tg5(this, (byte) 2));
        this.w1 = i3;
        ks8Var.setCurrentItem(i3);
        u76Var.addView(ks8Var, b1f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        u76Var.addView(frameLayout, b1f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        hy0 hy0Var = new hy0(getContext(), ks8Var, this.j1.size());
        ks8Var.b(new ls8(this, hy0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(u76Var);
        linearLayout.setOrientation(1);
        int i4 = jwb.V8;
        int i5 = jwb.P9;
        hy0Var.n = i4;
        hy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(hy0Var, b1f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        fs8 fs8Var = new fs8(ewbVar, getContext(), true);
        this.i1 = fs8Var;
        fs8Var.w.setOnClickListener(new l93(this, eVar, z2, kt8Var2, (byte) 6));
        fs8Var.h.setOnClickListener(new View.OnClickListener(this) { // from class: gs8
            public final /* synthetic */ os8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                os8 os8Var = this.b;
                switch (b22) {
                    case 0:
                        os8Var.dismiss();
                        break;
                    default:
                        os8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(fs8Var, b1f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        hxb.h(jwb.h5, ewbVar, frameLayout2);
        linearLayout.addView(frameLayout2, b1f.r(-1, 68, 80));
        if (i2 == 40) {
            fs8Var.c(d3b.h2(jh6.M0(2131743462, null)), true, false);
        } else if (djc.h(i).p()) {
            fs8Var.c(jh6.M0(2131747489, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        rx6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        ms8 ms8Var = new ms8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = ms8Var;
        int i6 = this.s0;
        ms8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override // vy0
    public final boolean A() {
        int i = 0;
        while (true) {
            ks8 ks8Var = this.n1;
            if (i >= ks8Var.getChildCount()) {
                return true;
            }
            ns8 ns8Var = (ns8) ks8Var.getChildAt(i);
            if (ns8Var.a == this.w1) {
                if (ns8Var.f instanceof vh0) {
                    return !((vh0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        fs8 fs8Var = this.i1;
        fs8Var.r = false;
        fs8Var.d(true);
        z0();
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.o5 || i == ru7.l5) {
            z0();
            return;
        }
        if (i == ru7.k5) {
            boolean p = djc.h(this.a).p();
            fs8 fs8Var = this.i1;
            if (p) {
                fs8Var.c(jh6.M0(2131747489, null), false, true);
            } else {
                fs8Var.r = false;
                fs8Var.d(true);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        ru7.e().n(this, ru7.o5);
        ru7.f(this.a).n(this, ru7.l5);
        ru7.f(this.a).n(this, ru7.k5);
        ru7.e().k(ru7.m1, 16);
    }

    @Override // vy0
    public final boolean f0() {
        ks8 ks8Var = this.n1;
        if (ks8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((ns8) ks8Var.getChildAt(0)).f;
            if (viewGroup instanceof cs8) {
                cs8 cs8Var = (cs8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                cs8Var.setOffset(r0.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new kf0(cs8Var, (byte) 11));
                ofFloat.addListener(new hj8((Object) this, (Object) cs8Var, (byte) 2));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(r63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // vy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ru7.e().b(this, ru7.o5);
        ru7.f(this.a).b(this, ru7.l5);
        ru7.f(this.a).b(this, ru7.k5);
        e30 e30Var = new e30((byte) 4, getContext(), this);
        this.D1 = e30Var;
        hxb.h(jwb.h5, this.H0, e30Var);
        hxb.l(this.D1, 5, jwb.G6, this.H0);
        hxb.l(this.D1, 3, jwb.z8, this.H0);
        e30 e30Var2 = this.D1;
        int i = jwb.y8;
        hxb.l(e30Var2, 1, i, this.H0);
        hxb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(am.M(2.0f));
        this.D1.setBackButtonImage(R.drawable.ic_ab_back);
        this.D1.setActionBarMenuOnItemClick(new px5(this, (byte) 26));
        this.b.addView(this.D1, b1f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - am.M(2.0f);
        am.W3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((kt8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(jh6.M0(2131743379, null));
            this.D1.requestLayout();
            return;
        }
        if (((kt8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(jh6.M0(2131743824, null));
            this.D1.requestLayout();
            return;
        }
        byte b = ((kt8) arrayList.get(this.w1)).a;
        e30 e30Var3 = this.D1;
        if (b == 40) {
            e30Var3.setTitle(jh6.M0(2131750796, null));
            this.D1.requestLayout();
        } else {
            e30Var3.setTitle(jh6.M0(2131751308, null));
            this.D1.requestLayout();
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        ru7.e().k(ru7.l1, 16);
    }

    public final void y0() {
        ks8 ks8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            ks8Var = this.n1;
            if (i3 >= ks8Var.getChildCount()) {
                break;
            }
            ns8 ns8Var = (ns8) ks8Var.getChildAt(i3);
            int i4 = ns8Var.a;
            ViewGroup viewGroup = ns8Var.f;
            if (i4 == this.w1 && (viewGroup instanceof vh0) && ((m2 = ((vh0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (ns8Var.a == this.x1 && (viewGroup instanceof vh0) && ((m = ((vh0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.B1;
        if (i >= 0) {
            float f = 1.0f - this.y1;
            i5 = Math.min(i5, (int) ah4.A(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.y1;
            i5 = Math.min(i5, (int) ah4.A(1.0f, f2, this.B1, i2 * f2));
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
        f6a f6aVar = this.o1;
        f6aVar.setTranslationX((z ? f6aVar.getMeasuredWidth() : -f6aVar.getMeasuredWidth()) * this.l1);
        if (i5 != this.C1) {
            this.C1 = i5;
            for (int i6 = 0; i6 < ks8Var.getChildCount(); i6++) {
                if (!((ns8) ks8Var.getChildAt(i6)).h) {
                    ks8Var.getChildAt(i6).setTranslationY(this.C1);
                }
            }
            f6aVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            am.W3(this.D1, this.C1 < am.M(this.t1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        fs8 fs8Var = this.i1;
        if (z) {
            fs8Var.f.setText(jh6.M0(2131754938, null));
            return;
        }
        if (!this.u1) {
            fs8Var.f.setText(PremiumPreviewFragment.t0(this.a, this.z1));
            return;
        }
        byte b = this.t1;
        if (b == 4) {
            fs8Var.f.setText(jh6.M0(2131743433, null));
            fs8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            fs8Var.f.setText(jh6.M0(2131754938, null));
        } else {
            fs8Var.f.setText(jh6.M0(2131743434, null));
            fs8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public os8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public os8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public os8(e eVar, Context context, int i, boolean z, int i2, boolean z2, lt8 lt8Var) {
        this(eVar, context, i, z, i2, z2, lt8Var, r0);
        ewb ewbVar;
        if (eVar == null) {
            ewbVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().H0) {
            ewbVar = eVar.getLastStoryViewer().E;
        } else {
            ewbVar = eVar.getResourceProvider();
        }
    }

    public os8(int i, ewb ewbVar, Context context) {
        this(null, context, djc.t0, false, i, true, null, ewbVar);
    }
}

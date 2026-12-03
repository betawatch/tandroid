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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dq8 extends ly0 implements as7 {
    public static final /* synthetic */ int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public v20 D1;
    public final e h1;
    public final up8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final zp8 n1;
    public final fu o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final cmb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final ar8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public dq8(e eVar, Context context, int i, boolean z, int i2, boolean z2, ar8 ar8Var, stb stbVar) {
        super(1, stbVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = es7.d4;
        this.h1 = eVar;
        this.z1 = ar8Var;
        I(wtb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = dmb.h(pl.x2(null, R.raw.star_loader));
        b66 b66Var = new b66((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.r0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new zq8(40, R.drawable.gift, qf6.M0(2131750794, null), qf6.M0(2131750793, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.j1.size()) {
                i3 = 0;
                break;
            } else if (((zq8) this.j1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            zq8 zq8Var = (zq8) this.j1.get(i3);
            this.j1.clear();
            this.j1.add(zq8Var);
            i3 = 0;
        }
        zq8 zq8Var2 = (zq8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        gq8 gq8Var = new gq8(wtb.Rk, wtb.Sk, wtb.Tk, -1, null);
        gq8Var.o = 1.1f;
        gq8Var.p = 1.5f;
        gq8Var.q = -0.2f;
        gq8Var.m = true;
        fu fuVar = new fu(this, getContext(), gq8Var, (byte) 22);
        this.o1 = fuVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(qf6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = pl.M(12.0f);
        int o = mo2.o(-1, 40);
        int o2 = mo2.o(-1, 100);
        imageView.setBackground(wtb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, sye.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: vp8
            public final /* synthetic */ dq8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                dq8 dq8Var = this.b;
                switch (b2) {
                    case 0:
                        dq8Var.dismiss();
                        break;
                    default:
                        dq8Var.dismiss();
                        break;
                }
            }
        });
        b66Var.addView(fuVar, sye.t(-1, -2, 1, 0, 16, 0, 0));
        zp8 zp8Var = new zp8(this, getContext());
        this.n1 = zp8Var;
        zp8Var.setOverScrollMode(2);
        zp8Var.setOffscreenPageLimit(0);
        zp8Var.setAdapter(new cf5(this, (byte) 2));
        this.w1 = i3;
        zp8Var.setCurrentItem(i3);
        b66Var.addView(zp8Var, sye.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        b66Var.addView(frameLayout, sye.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        xx0 xx0Var = new xx0(getContext(), zp8Var, this.j1.size());
        zp8Var.b(new aq8(this, xx0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(b66Var);
        linearLayout.setOrientation(1);
        int i4 = wtb.V8;
        int i5 = wtb.P9;
        xx0Var.n = i4;
        xx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(xx0Var, sye.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        up8 up8Var = new up8(stbVar, getContext(), true);
        this.i1 = up8Var;
        up8Var.w.setOnClickListener(new e93(this, eVar, z2, zq8Var2, (byte) 5));
        up8Var.h.setOnClickListener(new View.OnClickListener(this) { // from class: vp8
            public final /* synthetic */ dq8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                dq8 dq8Var = this.b;
                switch (b22) {
                    case 0:
                        dq8Var.dismiss();
                        break;
                    default:
                        dq8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(up8Var, sye.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        uub.h(wtb.h5, stbVar, frameLayout2);
        linearLayout.addView(frameLayout2, sye.r(-1, 68, 80));
        if (i2 == 40) {
            up8Var.c(q0b.f2(qf6.M0(2131743527, null)), true, false);
        } else if (ygc.h(i).p()) {
            up8Var.c(qf6.M0(2131747545, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        iw6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        bq8 bq8Var = new bq8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = bq8Var;
        int i6 = this.s0;
        bq8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    public final void A0() {
        this.v1 = true;
        up8 up8Var = this.i1;
        up8Var.r = false;
        up8Var.d(true);
        z0();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.m5 || i == es7.j5) {
            z0();
            return;
        }
        if (i == es7.i5) {
            boolean p = ygc.h(this.a).p();
            up8 up8Var = this.i1;
            if (p) {
                up8Var.c(qf6.M0(2131747545, null), false, true);
            } else {
                up8Var.r = false;
                up8Var.d(true);
            }
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        es7.e().n(this, es7.m5);
        es7.f(this.a).n(this, es7.j5);
        es7.f(this.a).n(this, es7.i5);
        es7.e().k(es7.k1, 16);
    }

    @Override // ly0
    public final boolean f0() {
        zp8 zp8Var = this.n1;
        if (zp8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((cq8) zp8Var.getChildAt(0)).f;
            if (viewGroup instanceof rp8) {
                rp8 rp8Var = (rp8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                rp8Var.setOffset(r0.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new af0(rp8Var, (byte) 11));
                ofFloat.addListener(new aj8((Object) this, (Object) rp8Var, (byte) 1));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(k63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // ly0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        es7.e().b(this, es7.m5);
        es7.f(this.a).b(this, es7.j5);
        es7.f(this.a).b(this, es7.i5);
        v20 v20Var = new v20((byte) 4, getContext(), this);
        this.D1 = v20Var;
        uub.h(wtb.h5, this.H0, v20Var);
        uub.l(this.D1, 5, wtb.G6, this.H0);
        uub.l(this.D1, 3, wtb.z8, this.H0);
        v20 v20Var2 = this.D1;
        int i = wtb.y8;
        uub.l(v20Var2, 1, i, this.H0);
        uub.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(pl.M(2.0f));
        this.D1.setBackButtonImage(R.drawable.ic_ab_back);
        this.D1.setActionBarMenuOnItemClick(new zv5(this, (byte) 26));
        this.b.addView(this.D1, sye.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - pl.M(2.0f);
        pl.V3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((zq8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(qf6.M0(2131743444, null));
            this.D1.requestLayout();
            return;
        }
        if (((zq8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(qf6.M0(2131743889, null));
            this.D1.requestLayout();
            return;
        }
        byte b = ((zq8) arrayList.get(this.w1)).a;
        v20 v20Var3 = this.D1;
        if (b == 40) {
            v20Var3.setTitle(qf6.M0(2131750794, null));
            this.D1.requestLayout();
        } else {
            v20Var3.setTitle(qf6.M0(2131751306, null));
            this.D1.requestLayout();
        }
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        super.show();
        es7.e().k(es7.j1, 16);
    }

    public final void y0() {
        zp8 zp8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            zp8Var = this.n1;
            if (i3 >= zp8Var.getChildCount()) {
                break;
            }
            cq8 cq8Var = (cq8) zp8Var.getChildAt(i3);
            int i4 = cq8Var.a;
            ViewGroup viewGroup = cq8Var.f;
            if (i4 == this.w1 && (viewGroup instanceof kh0) && ((m2 = ((kh0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (cq8Var.a == this.x1 && (viewGroup instanceof kh0) && ((m = ((kh0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.B1;
        if (i >= 0) {
            float f = 1.0f - this.y1;
            i5 = Math.min(i5, (int) en4.z(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.y1;
            i5 = Math.min(i5, (int) en4.z(1.0f, f2, this.B1, i2 * f2));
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
        fu fuVar = this.o1;
        fuVar.setTranslationX((z ? fuVar.getMeasuredWidth() : -fuVar.getMeasuredWidth()) * this.l1);
        if (i5 != this.C1) {
            this.C1 = i5;
            for (int i6 = 0; i6 < zp8Var.getChildCount(); i6++) {
                if (!((cq8) zp8Var.getChildAt(i6)).h) {
                    zp8Var.getChildAt(i6).setTranslationY(this.C1);
                }
            }
            fuVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            pl.V3(this.D1, this.C1 < pl.M(this.t1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    @Override // ly0
    public final boolean z() {
        int i = 0;
        while (true) {
            zp8 zp8Var = this.n1;
            if (i >= zp8Var.getChildCount()) {
                return true;
            }
            cq8 cq8Var = (cq8) zp8Var.getChildAt(i);
            if (cq8Var.a == this.w1) {
                if (cq8Var.f instanceof kh0) {
                    return !((kh0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        boolean z = this.v1;
        up8 up8Var = this.i1;
        if (z) {
            up8Var.f.setText(qf6.M0(2131754938, null));
            return;
        }
        if (!this.u1) {
            up8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.z1));
            return;
        }
        byte b = this.t1;
        if (b == 4) {
            up8Var.f.setText(qf6.M0(2131743498, null));
            up8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            up8Var.f.setText(qf6.M0(2131754938, null));
        } else {
            up8Var.f.setText(qf6.M0(2131743499, null));
            up8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public dq8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public dq8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dq8(e eVar, Context context, int i, boolean z, int i2, boolean z2, ar8 ar8Var) {
        this(eVar, context, i, z, i2, z2, ar8Var, r0);
        stb stbVar;
        if (eVar == null) {
            stbVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().H0) {
            stbVar = eVar.getLastStoryViewer().E;
        } else {
            stbVar = eVar.getResourceProvider();
        }
    }

    public dq8(int i, stb stbVar, Context context) {
        this(null, context, ygc.t0, false, i, true, null, stbVar);
    }
}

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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dq8 extends ky0 implements as7 {
    public static final /* synthetic */ int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public u20 D1;
    public final e h1;
    public final up8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final zp8 n1;
    public final eu o1;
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
        I(xtb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = dmb.h(ol.w2(null, R.raw.star_loader));
        a66 a66Var = new a66((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.r0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new zq8(40, R.drawable.gift, pf6.M0(2131750794, null), pf6.M0(2131750793, null)));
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
        gq8 gq8Var = new gq8(xtb.Rk, xtb.Sk, xtb.Tk, -1, null);
        gq8Var.o = 1.1f;
        gq8Var.p = 1.5f;
        gq8Var.q = -0.2f;
        gq8Var.m = true;
        eu euVar = new eu(this, getContext(), gq8Var, (byte) 22);
        this.o1 = euVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(pf6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = ol.M(12.0f);
        int o = lo2.o(-1, 40);
        int o2 = lo2.o(-1, 100);
        imageView.setBackground(xtb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, tye.e(24, 24, 17));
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
        a66Var.addView(euVar, tye.t(-1, -2, 1, 0, 16, 0, 0));
        zp8 zp8Var = new zp8(this, getContext());
        this.n1 = zp8Var;
        zp8Var.setOverScrollMode(2);
        zp8Var.setOffscreenPageLimit(0);
        zp8Var.setAdapter(new bf5(this, (byte) 2));
        this.w1 = i3;
        zp8Var.setCurrentItem(i3);
        a66Var.addView(zp8Var, tye.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        a66Var.addView(frameLayout, tye.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        wx0 wx0Var = new wx0(getContext(), zp8Var, this.j1.size());
        zp8Var.b(new aq8(this, wx0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(a66Var);
        linearLayout.setOrientation(1);
        int i4 = xtb.V8;
        int i5 = xtb.P9;
        wx0Var.n = i4;
        wx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(wx0Var, tye.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        up8 up8Var = new up8(stbVar, getContext(), true);
        this.i1 = up8Var;
        up8Var.w.setOnClickListener(new d93(this, eVar, z2, zq8Var2, (byte) 5));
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
        frameLayout2.addView(up8Var, tye.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        vub.h(xtb.h5, stbVar, frameLayout2);
        linearLayout.addView(frameLayout2, tye.r(-1, 68, 80));
        if (i2 == 40) {
            up8Var.c(q0b.f2(pf6.M0(2131743529, null)), true, false);
        } else if (ygc.h(i).p()) {
            up8Var.c(pf6.M0(2131747545, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        hw6.d0(i).q1();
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
                up8Var.c(pf6.M0(2131747545, null), false, true);
            } else {
                up8Var.r = false;
                up8Var.d(true);
            }
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        es7.e().n(this, es7.m5);
        es7.f(this.a).n(this, es7.j5);
        es7.f(this.a).n(this, es7.i5);
        es7.e().k(es7.k1, 16);
    }

    @Override // ky0
    public final boolean f0() {
        zp8 zp8Var = this.n1;
        if (zp8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((cq8) zp8Var.getChildAt(0)).f;
            if (viewGroup instanceof rp8) {
                rp8 rp8Var = (rp8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                rp8Var.setOffset(r0.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new ze0(rp8Var, (byte) 11));
                ofFloat.addListener(new aj8((Object) this, (Object) rp8Var, (byte) 1));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // ky0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        es7.e().b(this, es7.m5);
        es7.f(this.a).b(this, es7.j5);
        es7.f(this.a).b(this, es7.i5);
        u20 u20Var = new u20((byte) 4, getContext(), this);
        this.D1 = u20Var;
        vub.h(xtb.h5, this.H0, u20Var);
        vub.l(this.D1, 5, xtb.G6, this.H0);
        vub.l(this.D1, 3, xtb.z8, this.H0);
        u20 u20Var2 = this.D1;
        int i = xtb.y8;
        vub.l(u20Var2, 1, i, this.H0);
        vub.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(ol.M(2.0f));
        this.D1.setBackButtonImage(R.drawable.ic_ab_back);
        this.D1.setActionBarMenuOnItemClick(new yv5(this, (byte) 26));
        this.b.addView(this.D1, tye.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - ol.M(2.0f);
        ol.U3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((zq8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(pf6.M0(2131743446, null));
            this.D1.requestLayout();
            return;
        }
        if (((zq8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(pf6.M0(2131743891, null));
            this.D1.requestLayout();
            return;
        }
        byte b = ((zq8) arrayList.get(this.w1)).a;
        u20 u20Var3 = this.D1;
        if (b == 40) {
            u20Var3.setTitle(pf6.M0(2131750794, null));
            this.D1.requestLayout();
        } else {
            u20Var3.setTitle(pf6.M0(2131751306, null));
            this.D1.requestLayout();
        }
    }

    @Override // ky0, android.app.Dialog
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
            if (i4 == this.w1 && (viewGroup instanceof jh0) && ((m2 = ((jh0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (cq8Var.a == this.x1 && (viewGroup instanceof jh0) && ((m = ((jh0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.B1;
        if (i >= 0) {
            float f = 1.0f - this.y1;
            i5 = Math.min(i5, (int) jg4.A(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.y1;
            i5 = Math.min(i5, (int) jg4.A(1.0f, f2, this.B1, i2 * f2));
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
        eu euVar = this.o1;
        euVar.setTranslationX((z ? euVar.getMeasuredWidth() : -euVar.getMeasuredWidth()) * this.l1);
        if (i5 != this.C1) {
            this.C1 = i5;
            for (int i6 = 0; i6 < zp8Var.getChildCount(); i6++) {
                if (!((cq8) zp8Var.getChildAt(i6)).h) {
                    zp8Var.getChildAt(i6).setTranslationY(this.C1);
                }
            }
            euVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            ol.U3(this.D1, this.C1 < ol.M(this.t1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    @Override // ky0
    public final boolean z() {
        int i = 0;
        while (true) {
            zp8 zp8Var = this.n1;
            if (i >= zp8Var.getChildCount()) {
                return true;
            }
            cq8 cq8Var = (cq8) zp8Var.getChildAt(i);
            if (cq8Var.a == this.w1) {
                if (cq8Var.f instanceof jh0) {
                    return !((jh0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        boolean z = this.v1;
        up8 up8Var = this.i1;
        if (z) {
            up8Var.f.setText(pf6.M0(2131754938, null));
            return;
        }
        if (!this.u1) {
            up8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.z1));
            return;
        }
        byte b = this.t1;
        if (b == 4) {
            up8Var.f.setText(pf6.M0(2131743500, null));
            up8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            up8Var.f.setText(pf6.M0(2131754938, null));
        } else {
            up8Var.f.setText(pf6.M0(2131743501, null));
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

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class st8 extends vy0 implements ov7 {
    public static final /* synthetic */ int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public e30 D1;
    public final e h1;
    public final jt8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final ot8 n1;
    public final n7a o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final lqb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final pu8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public st8(e eVar, Context context, int i, boolean z, int i2, boolean z2, pu8 pu8Var, ayb aybVar) {
        super(1, aybVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = sv7.d4;
        this.h1 = eVar;
        this.z1 = pu8Var;
        I(eyb.b5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = mqb.h(bm.y2(null, R.raw.star_loader));
        t86 t86Var = new t86((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.r0(i, arrayList, false);
            PremiumPreviewFragment.r0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.s0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new ou8(40, R.drawable.gift, ii6.M0(2131750796, null), ii6.M0(2131750795, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.j1.size()) {
                i3 = 0;
                break;
            } else if (((ou8) this.j1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            ou8 ou8Var = (ou8) this.j1.get(i3);
            this.j1.clear();
            this.j1.add(ou8Var);
            i3 = 0;
        }
        ou8 ou8Var2 = (ou8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        vt8 vt8Var = new vt8(eyb.Jk, eyb.Kk, eyb.Lk, -1, null);
        vt8Var.o = 1.1f;
        vt8Var.p = 1.5f;
        vt8Var.q = -0.2f;
        vt8Var.m = true;
        n7a n7aVar = new n7a(this, getContext(), vt8Var, (byte) 23);
        this.o1 = n7aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(ii6.M0(2131752000, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = bm.M(12.0f);
        int o = hp2.o(-1, 40);
        int o2 = hp2.o(-1, 100);
        imageView.setBackground(eyb.g0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, j3f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: kt8
            public final /* synthetic */ st8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                st8 st8Var = this.b;
                switch (b2) {
                    case 0:
                        st8Var.dismiss();
                        break;
                    default:
                        st8Var.dismiss();
                        break;
                }
            }
        });
        t86Var.addView(n7aVar, j3f.t(-1, -2, 1, 0, 16, 0, 0));
        ot8 ot8Var = new ot8(this, getContext());
        this.n1 = ot8Var;
        ot8Var.setOverScrollMode(2);
        ot8Var.setOffscreenPageLimit(0);
        ot8Var.setAdapter(new rh5(this, (byte) 2));
        this.w1 = i3;
        ot8Var.setCurrentItem(i3);
        t86Var.addView(ot8Var, j3f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        t86Var.addView(frameLayout, j3f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        hy0 hy0Var = new hy0(getContext(), ot8Var, this.j1.size());
        ot8Var.b(new pt8(this, hy0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(t86Var);
        linearLayout.setOrientation(1);
        int i4 = eyb.P8;
        int i5 = eyb.J9;
        hy0Var.n = i4;
        hy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(hy0Var, j3f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        jt8 jt8Var = new jt8(aybVar, getContext(), true);
        this.i1 = jt8Var;
        jt8Var.w.setOnClickListener(new z93(this, eVar, z2, ou8Var2, (byte) 6));
        jt8Var.h.setOnClickListener(new View.OnClickListener(this) { // from class: kt8
            public final /* synthetic */ st8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                st8 st8Var = this.b;
                switch (b22) {
                    case 0:
                        st8Var.dismiss();
                        break;
                    default:
                        st8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(jt8Var, j3f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        gzb.h(eyb.b5, aybVar, frameLayout2);
        linearLayout.addView(frameLayout2, j3f.r(-1, 68, 80));
        if (i2 == 40) {
            jt8Var.c(t4b.g2(ii6.M0(2131743446, null)), true, false);
        } else if (glc.h(i).p()) {
            jt8Var.c(ii6.M0(2131747473, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        qy6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        qt8 qt8Var = new qt8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = qt8Var;
        int i6 = this.s0;
        qt8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override // vy0
    public final boolean A() {
        int i = 0;
        while (true) {
            ot8 ot8Var = this.n1;
            if (i >= ot8Var.getChildCount()) {
                return true;
            }
            rt8 rt8Var = (rt8) ot8Var.getChildAt(i);
            if (rt8Var.a == this.w1) {
                if (rt8Var.f instanceof vh0) {
                    return !((vh0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        jt8 jt8Var = this.i1;
        jt8Var.r = false;
        jt8Var.d(true);
        z0();
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.o5 || i == sv7.l5) {
            z0();
            return;
        }
        if (i == sv7.k5) {
            boolean p = glc.h(this.a).p();
            jt8 jt8Var = this.i1;
            if (p) {
                jt8Var.c(ii6.M0(2131747473, null), false, true);
            } else {
                jt8Var.r = false;
                jt8Var.d(true);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        sv7.e().n(this, sv7.o5);
        sv7.f(this.a).n(this, sv7.l5);
        sv7.f(this.a).n(this, sv7.k5);
        sv7.e().k(sv7.m1, 16);
    }

    @Override // vy0
    public final boolean f0() {
        ot8 ot8Var = this.n1;
        if (ot8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((rt8) ot8Var.getChildAt(0)).f;
            if (viewGroup instanceof gt8) {
                gt8 gt8Var = (gt8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                gt8Var.setOffset(r0.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new lf0(gt8Var, (byte) 11));
                ofFloat.addListener(new a98((Object) this, (Object) gt8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // vy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        sv7.e().b(this, sv7.o5);
        sv7.f(this.a).b(this, sv7.l5);
        sv7.f(this.a).b(this, sv7.k5);
        e30 e30Var = new e30((byte) 4, getContext(), this);
        this.D1 = e30Var;
        gzb.h(eyb.b5, this.H0, e30Var);
        gzb.l(this.D1, 5, eyb.A6, this.H0);
        gzb.l(this.D1, 3, eyb.t8, this.H0);
        e30 e30Var2 = this.D1;
        int i = eyb.s8;
        gzb.l(e30Var2, 1, i, this.H0);
        gzb.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(bm.M(2.0f));
        this.D1.setBackButtonImage(R.drawable.ic_ab_back);
        this.D1.setActionBarMenuOnItemClick(new oy5(this, (byte) 26));
        this.b.addView(this.D1, j3f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - bm.M(2.0f);
        bm.W3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((ou8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(ii6.M0(2131743363, null));
            this.D1.requestLayout();
            return;
        }
        if (((ou8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(ii6.M0(2131743808, null));
            this.D1.requestLayout();
            return;
        }
        byte b = ((ou8) arrayList.get(this.w1)).a;
        e30 e30Var3 = this.D1;
        if (b == 40) {
            e30Var3.setTitle(ii6.M0(2131750796, null));
            this.D1.requestLayout();
        } else {
            e30Var3.setTitle(ii6.M0(2131751308, null));
            this.D1.requestLayout();
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        sv7.e().k(sv7.l1, 16);
    }

    public final void y0() {
        ot8 ot8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            ot8Var = this.n1;
            if (i3 >= ot8Var.getChildCount()) {
                break;
            }
            rt8 rt8Var = (rt8) ot8Var.getChildAt(i3);
            int i4 = rt8Var.a;
            ViewGroup viewGroup = rt8Var.f;
            if (i4 == this.w1 && (viewGroup instanceof vh0) && ((m2 = ((vh0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (rt8Var.a == this.x1 && (viewGroup instanceof vh0) && ((m = ((vh0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.B1;
        if (i >= 0) {
            float f = 1.0f - this.y1;
            i5 = Math.min(i5, (int) jo4.z(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.y1;
            i5 = Math.min(i5, (int) jo4.z(1.0f, f2, this.B1, i2 * f2));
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
        n7a n7aVar = this.o1;
        n7aVar.setTranslationX((z ? n7aVar.getMeasuredWidth() : -n7aVar.getMeasuredWidth()) * this.l1);
        if (i5 != this.C1) {
            this.C1 = i5;
            for (int i6 = 0; i6 < ot8Var.getChildCount(); i6++) {
                if (!((rt8) ot8Var.getChildAt(i6)).h) {
                    ot8Var.getChildAt(i6).setTranslationY(this.C1);
                }
            }
            n7aVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            bm.W3(this.D1, this.C1 < bm.M(this.t1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        jt8 jt8Var = this.i1;
        if (z) {
            jt8Var.f.setText(ii6.M0(2131754938, null));
            return;
        }
        if (!this.u1) {
            jt8Var.f.setText(PremiumPreviewFragment.t0(this.a, this.z1));
            return;
        }
        byte b = this.t1;
        if (b == 4) {
            jt8Var.f.setText(ii6.M0(2131743417, null));
            jt8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            jt8Var.f.setText(ii6.M0(2131754938, null));
        } else {
            jt8Var.f.setText(ii6.M0(2131743418, null));
            jt8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public st8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public st8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public st8(e eVar, Context context, int i, boolean z, int i2, boolean z2, pu8 pu8Var) {
        this(eVar, context, i, z, i2, z2, pu8Var, r0);
        ayb aybVar;
        if (eVar == null) {
            aybVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().H0) {
            aybVar = eVar.getLastStoryViewer().E;
        } else {
            aybVar = eVar.getResourceProvider();
        }
    }

    public st8(int i, ayb aybVar, Context context) {
        this(null, context, glc.t0, false, i, true, null, aybVar);
    }
}

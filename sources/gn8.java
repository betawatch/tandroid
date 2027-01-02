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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gn8 extends ny0 implements fq7 {
    public static final /* synthetic */ int H1 = 0;
    public int A1;
    public float B1;
    public final ao8 C1;
    public int D1;
    public int E1;
    public int F1;
    public s30 G1;
    public final e k1;
    public final xm8 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final cn8 q1;
    public final ey9 r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final aeb v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gn8(e eVar, Context context, int i, boolean z, int i2, boolean z2, ao8 ao8Var, ave aveVar) {
        super(1, aveVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = jq7.d4;
        this.k1 = eVar;
        this.C1 = ao8Var;
        G(eve.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = beb.h(pm.z2(null, R.raw.star_loader));
        ks5 ks5Var = new ks5((byte) 16, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.z0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new zn8(40, R.drawable.gift, md6.M0(2131750760, null), md6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.m1.size()) {
                i3 = 0;
                break;
            } else if (((zn8) this.m1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            zn8 zn8Var = (zn8) this.m1.get(i3);
            this.m1.clear();
            this.m1.add(zn8Var);
            i3 = 0;
        }
        zn8 zn8Var2 = (zn8) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        jn8 jn8Var = new jn8(eve.Jk, eve.Kk, eve.Lk, -1, null);
        jn8Var.o = 1.1f;
        jn8Var.p = 1.5f;
        jn8Var.q = -0.2f;
        jn8Var.m = true;
        ey9 ey9Var = new ey9(this, getContext(), jn8Var, (byte) 25);
        this.r1 = ey9Var;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(md6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = pm.M(12.0f);
        int p = im2.p(-1, 40);
        int p2 = im2.p(-1, 100);
        imageView.setBackground(eve.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, f2i.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ym8
            public final /* synthetic */ gn8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                gn8 gn8Var = this.b;
                switch (b2) {
                    case 0:
                        gn8Var.dismiss();
                        break;
                    default:
                        gn8Var.dismiss();
                        break;
                }
            }
        });
        ks5Var.addView(ey9Var, f2i.t(-1, -2, 1, 0, 16, 0, 0));
        cn8 cn8Var = new cn8(this, getContext());
        this.q1 = cn8Var;
        cn8Var.setOverScrollMode(2);
        cn8Var.setOffscreenPageLimit(0);
        cn8Var.setAdapter(new uw(this, (byte) 3));
        this.z1 = i3;
        cn8Var.setCurrentItem(i3);
        ks5Var.addView(cn8Var, f2i.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        ks5Var.addView(frameLayout, f2i.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        zx0 zx0Var = new zx0(getContext(), cn8Var, this.m1.size());
        cn8Var.b(new dn8(this, zx0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(ks5Var);
        linearLayout.setOrientation(1);
        int i4 = eve.P8;
        int i5 = eve.J9;
        zx0Var.n = i4;
        zx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(zx0Var, f2i.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        xm8 xm8Var = new xm8(aveVar, getContext(), true);
        this.l1 = xm8Var;
        xm8Var.y.setOnClickListener(new m63(this, eVar, z2, zn8Var2, (byte) 6));
        xm8Var.r.setOnClickListener(new View.OnClickListener(this) { // from class: ym8
            public final /* synthetic */ gn8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                gn8 gn8Var = this.b;
                switch (b22) {
                    case 0:
                        gn8Var.dismiss();
                        break;
                    default:
                        gn8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(xm8Var, f2i.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        fwe.h(eve.b5, aveVar, frameLayout2);
        linearLayout.addView(frameLayout2, f2i.r(-1, 68, 80));
        if (i2 == 40) {
            xm8Var.c(bta.l2(md6.M0(2131743239, null)), true, false);
        } else if (yhf.h(i).p()) {
            xm8Var.c(md6.M0(2131747363, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        ut6.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        en8 en8Var = new en8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = en8Var;
        int i6 = this.v0;
        en8Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    public final void A0() {
        boolean z = this.y1;
        xm8 xm8Var = this.l1;
        if (z) {
            xm8Var.n.setText(md6.M0(2131754938, null));
            return;
        }
        if (!this.x1) {
            xm8Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
            return;
        }
        byte b = this.w1;
        if (b == 4) {
            xm8Var.n.setText(md6.M0(2131743210, null));
            xm8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            xm8Var.n.setText(md6.M0(2131754938, null));
        } else {
            xm8Var.n.setText(md6.M0(2131743211, null));
            xm8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public final void B0() {
        this.y1 = true;
        xm8 xm8Var = this.l1;
        xm8Var.w = false;
        xm8Var.d(true);
        A0();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.s5 || i == jq7.p5) {
            A0();
            return;
        }
        if (i == jq7.o5) {
            boolean p = yhf.h(this.a).p();
            xm8 xm8Var = this.l1;
            if (p) {
                xm8Var.c(md6.M0(2131747363, null), false, true);
            } else {
                xm8Var.w = false;
                xm8Var.d(true);
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        jq7.e().n(this, jq7.s5);
        jq7.f(this.a).n(this, jq7.p5);
        jq7.f(this.a).n(this, jq7.o5);
        jq7.e().k(jq7.m1, 16);
    }

    @Override // ny0
    public final boolean g0() {
        cn8 cn8Var = this.q1;
        if (cn8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((fn8) cn8Var.getChildAt(0)).f;
            if (viewGroup instanceof tm8) {
                tm8 tm8Var = (tm8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                tm8Var.setOffset(r0.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new uf0(tm8Var, (byte) 10));
                ofFloat.addListener(new t38((Object) this, (Object) tm8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(q33.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // ny0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        jq7.e().b(this, jq7.s5);
        jq7.f(this.a).b(this, jq7.p5);
        jq7.f(this.a).b(this, jq7.o5);
        s30 s30Var = new s30((byte) 5, getContext(), this);
        this.G1 = s30Var;
        fwe.h(eve.b5, this.K0, s30Var);
        fwe.l(this.G1, 5, eve.A6, this.K0);
        fwe.l(this.G1, 3, eve.t8, this.K0);
        s30 s30Var2 = this.G1;
        int i = eve.s8;
        fwe.l(s30Var2, 1, i, this.K0);
        fwe.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(pm.M(2.0f));
        this.G1.setBackButtonImage(R.drawable.ic_ab_back);
        this.G1.setActionBarMenuOnItemClick(new yk8(this, (byte) 3));
        this.b.addView(this.G1, f2i.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - pm.M(2.0f);
        pm.Y3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((zn8) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(md6.M0(2131743156, null));
            this.G1.requestLayout();
            return;
        }
        if (((zn8) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(md6.M0(2131743603, null));
            this.G1.requestLayout();
            return;
        }
        byte b = ((zn8) arrayList.get(this.z1)).a;
        s30 s30Var3 = this.G1;
        if (b == 40) {
            s30Var3.setTitle(md6.M0(2131750760, null));
            this.G1.requestLayout();
        } else {
            s30Var3.setTitle(md6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        jq7.e().k(jq7.l1, 16);
    }

    @Override // ny0
    public final boolean z() {
        int i = 0;
        while (true) {
            cn8 cn8Var = this.q1;
            if (i >= cn8Var.getChildCount()) {
                return true;
            }
            fn8 fn8Var = (fn8) cn8Var.getChildAt(i);
            if (fn8Var.a == this.z1) {
                if (fn8Var.f instanceof ei0) {
                    return !((ei0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        cn8 cn8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            cn8Var = this.q1;
            if (i3 >= cn8Var.getChildCount()) {
                break;
            }
            fn8 fn8Var = (fn8) cn8Var.getChildAt(i3);
            int i4 = fn8Var.a;
            ViewGroup viewGroup = fn8Var.f;
            if (i4 == this.z1 && (viewGroup instanceof ei0) && ((m2 = ((ei0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (fn8Var.a == this.A1 && (viewGroup instanceof ei0) && ((m = ((ei0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.E1;
        if (i >= 0) {
            float f = 1.0f - this.B1;
            i5 = Math.min(i5, (int) vd4.A(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.B1;
            i5 = Math.min(i5, (int) vd4.A(1.0f, f2, this.E1, i2 * f2));
        }
        float f3 = 1.0f - this.o1;
        FrameLayout frameLayout = this.t1;
        frameLayout.setAlpha(f3);
        if (this.n1 == 1.0f) {
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        boolean z = this.p1;
        ey9 ey9Var = this.r1;
        ey9Var.setTranslationX((z ? ey9Var.getMeasuredWidth() : -ey9Var.getMeasuredWidth()) * this.o1);
        if (i5 != this.F1) {
            this.F1 = i5;
            for (int i6 = 0; i6 < cn8Var.getChildCount(); i6++) {
                if (!((fn8) cn8Var.getChildAt(i6)).h) {
                    cn8Var.getChildAt(i6).setTranslationY(this.F1);
                }
            }
            ey9Var.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            pm.Y3(this.G1, this.F1 < pm.M(this.w1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public gn8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public gn8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gn8(e eVar, Context context, int i, boolean z, int i2, boolean z2, ao8 ao8Var) {
        this(eVar, context, i, z, i2, z2, ao8Var, r0);
        ave aveVar;
        if (eVar == null) {
            aveVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().K0) {
            aveVar = eVar.getLastStoryViewer().H;
        } else {
            aveVar = eVar.getResourceProvider();
        }
    }

    public gn8(int i, ave aveVar, Context context) {
        this(null, context, yhf.w0, false, i, true, null, aveVar);
    }
}

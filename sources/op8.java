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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class op8 extends yx0 implements kr7 {
    public static final /* synthetic */ int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public h20 D1;
    public final e h1;
    public final fp8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final kp8 n1;
    public final rt o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final jlb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final lq8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public op8(e eVar, Context context, int i, boolean z, int i2, boolean z2, lq8 lq8Var, atb atbVar) {
        super(1, atbVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = or7.d4;
        this.h1 = eVar;
        this.z1 = lq8Var;
        I(etb.h5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = klb.h(gl.w2(null, R.raw.star_loader));
        f56 f56Var = new f56((byte) 13, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.q0(i, arrayList, false);
            PremiumPreviewFragment.q0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.r0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new kq8(40, R.drawable.gift, ue6.M0(2131750794, null), ue6.M0(2131750793, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.j1.size()) {
                i3 = 0;
                break;
            } else if (((kq8) this.j1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            kq8 kq8Var = (kq8) this.j1.get(i3);
            this.j1.clear();
            this.j1.add(kq8Var);
            i3 = 0;
        }
        kq8 kq8Var2 = (kq8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        rp8 rp8Var = new rp8(etb.Rk, etb.Sk, etb.Tk, -1, null);
        rp8Var.o = 1.1f;
        rp8Var.p = 1.5f;
        rp8Var.q = -0.2f;
        rp8Var.m = true;
        rt rtVar = new rt(this, getContext(), rp8Var, (byte) 22);
        this.o1 = rtVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(ue6.M0(2131751998, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = gl.M(12.0f);
        int o = yn2.o(-1, 40);
        int o2 = yn2.o(-1, 100);
        imageView.setBackground(etb.i0(M, M, M, M, o, o2, o2));
        frameLayout.addView(imageView, vxe.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: gp8
            public final /* synthetic */ op8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                op8 op8Var = this.b;
                switch (b2) {
                    case 0:
                        op8Var.dismiss();
                        break;
                    default:
                        op8Var.dismiss();
                        break;
                }
            }
        });
        f56Var.addView(rtVar, vxe.t(-1, -2, 1, 0, 16, 0, 0));
        kp8 kp8Var = new kp8(this, getContext());
        this.n1 = kp8Var;
        kp8Var.setOverScrollMode(2);
        kp8Var.setOffscreenPageLimit(0);
        kp8Var.setAdapter(new ge5(this, (byte) 2));
        this.w1 = i3;
        kp8Var.setCurrentItem(i3);
        f56Var.addView(kp8Var, vxe.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        f56Var.addView(frameLayout, vxe.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        kx0 kx0Var = new kx0(getContext(), kp8Var, this.j1.size());
        kp8Var.b(new lp8(this, kx0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(f56Var);
        linearLayout.setOrientation(1);
        int i4 = etb.V8;
        int i5 = etb.P9;
        kx0Var.n = i4;
        kx0Var.r = i5;
        if (!z2) {
            linearLayout.addView(kx0Var, vxe.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        fp8 fp8Var = new fp8(atbVar, getContext(), true);
        this.i1 = fp8Var;
        fp8Var.w.setOnClickListener(new k83(this, eVar, z2, kq8Var2, (byte) 5));
        fp8Var.h.setOnClickListener(new View.OnClickListener(this) { // from class: gp8
            public final /* synthetic */ op8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                op8 op8Var = this.b;
                switch (b22) {
                    case 0:
                        op8Var.dismiss();
                        break;
                    default:
                        op8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(fp8Var, vxe.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        cub.h(etb.h5, atbVar, frameLayout2);
        linearLayout.addView(frameLayout2, vxe.r(-1, 68, 80));
        if (i2 == 40) {
            fp8Var.c(xza.f2(ue6.M0(2131743530, null)), true, false);
        } else if (dgc.h(i).p()) {
            fp8Var.c(ue6.M0(2131747545, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        nv6.d0(i).q1();
        z0();
        this.S0 = (byte) 83;
        mp8 mp8Var = new mp8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = mp8Var;
        int i6 = this.s0;
        mp8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override // yx0
    public final boolean A() {
        int i = 0;
        while (true) {
            kp8 kp8Var = this.n1;
            if (i >= kp8Var.getChildCount()) {
                return true;
            }
            np8 np8Var = (np8) kp8Var.getChildAt(i);
            if (np8Var.a == this.w1) {
                if (np8Var.f instanceof wg0) {
                    return !((wg0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        this.v1 = true;
        fp8 fp8Var = this.i1;
        fp8Var.r = false;
        fp8Var.d(true);
        z0();
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.m5 || i == or7.j5) {
            z0();
            return;
        }
        if (i == or7.i5) {
            boolean p = dgc.h(this.a).p();
            fp8 fp8Var = this.i1;
            if (p) {
                fp8Var.c(ue6.M0(2131747545, null), false, true);
            } else {
                fp8Var.r = false;
                fp8Var.d(true);
            }
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        or7.e().n(this, or7.m5);
        or7.f(this.a).n(this, or7.j5);
        or7.f(this.a).n(this, or7.i5);
        or7.e().k(or7.k1, 16);
    }

    @Override // yx0
    public final boolean f0() {
        kp8 kp8Var = this.n1;
        if (kp8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((np8) kp8Var.getChildAt(0)).f;
            if (viewGroup instanceof cp8) {
                cp8 cp8Var = (cp8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                cp8Var.setOffset(r0.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new me0(cp8Var, (byte) 11));
                ofFloat.addListener(new ki8((Object) this, (Object) cp8Var, (byte) 1));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(q53.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // yx0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        or7.e().b(this, or7.m5);
        or7.f(this.a).b(this, or7.j5);
        or7.f(this.a).b(this, or7.i5);
        h20 h20Var = new h20((byte) 4, getContext(), this);
        this.D1 = h20Var;
        cub.h(etb.h5, this.H0, h20Var);
        cub.l(this.D1, 5, etb.G6, this.H0);
        cub.l(this.D1, 3, etb.z8, this.H0);
        h20 h20Var2 = this.D1;
        int i = etb.y8;
        cub.l(h20Var2, 1, i, this.H0);
        cub.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(gl.M(2.0f));
        this.D1.setBackButtonImage(R.drawable.ic_ab_back);
        this.D1.setActionBarMenuOnItemClick(new dv5(this, (byte) 26));
        this.b.addView(this.D1, vxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - gl.M(2.0f);
        gl.U3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((kq8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(ue6.M0(2131743447, null));
            this.D1.requestLayout();
            return;
        }
        if (((kq8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(ue6.M0(2131743892, null));
            this.D1.requestLayout();
            return;
        }
        byte b = ((kq8) arrayList.get(this.w1)).a;
        h20 h20Var3 = this.D1;
        if (b == 40) {
            h20Var3.setTitle(ue6.M0(2131750794, null));
            this.D1.requestLayout();
        } else {
            h20Var3.setTitle(ue6.M0(2131751306, null));
            this.D1.requestLayout();
        }
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        super.show();
        or7.e().k(or7.j1, 16);
    }

    public final void y0() {
        kp8 kp8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            kp8Var = this.n1;
            if (i3 >= kp8Var.getChildCount()) {
                break;
            }
            np8 np8Var = (np8) kp8Var.getChildAt(i3);
            int i4 = np8Var.a;
            ViewGroup viewGroup = np8Var.f;
            if (i4 == this.w1 && (viewGroup instanceof wg0) && ((m2 = ((wg0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (np8Var.a == this.x1 && (viewGroup instanceof wg0) && ((m = ((wg0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.B1;
        if (i >= 0) {
            float f = 1.0f - this.y1;
            i5 = Math.min(i5, (int) nf4.A(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.y1;
            i5 = Math.min(i5, (int) nf4.A(1.0f, f2, this.B1, i2 * f2));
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
        rt rtVar = this.o1;
        rtVar.setTranslationX((z ? rtVar.getMeasuredWidth() : -rtVar.getMeasuredWidth()) * this.l1);
        if (i5 != this.C1) {
            this.C1 = i5;
            for (int i6 = 0; i6 < kp8Var.getChildCount(); i6++) {
                if (!((np8) kp8Var.getChildAt(i6)).h) {
                    kp8Var.getChildAt(i6).setTranslationY(this.C1);
                }
            }
            rtVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            gl.U3(this.D1, this.C1 < gl.M(this.t1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public final void z0() {
        boolean z = this.v1;
        fp8 fp8Var = this.i1;
        if (z) {
            fp8Var.f.setText(ue6.M0(2131754938, null));
            return;
        }
        if (!this.u1) {
            fp8Var.f.setText(PremiumPreviewFragment.s0(this.a, this.z1));
            return;
        }
        byte b = this.t1;
        if (b == 4) {
            fp8Var.f.setText(ue6.M0(2131743501, null));
            fp8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            fp8Var.f.setText(ue6.M0(2131754938, null));
        } else {
            fp8Var.f.setText(ue6.M0(2131743502, null));
            fp8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public op8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public op8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public op8(e eVar, Context context, int i, boolean z, int i2, boolean z2, lq8 lq8Var) {
        this(eVar, context, i, z, i2, z2, lq8Var, r0);
        atb atbVar;
        if (eVar == null) {
            atbVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().H0) {
            atbVar = eVar.getLastStoryViewer().E;
        } else {
            atbVar = eVar.getResourceProvider();
        }
    }

    public op8(int i, atb atbVar, Context context) {
        this(null, context, dgc.t0, false, i, true, null, atbVar);
    }
}

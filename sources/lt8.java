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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lt8 extends dz0 implements uv7 {
    public static final /* synthetic */ int H1 = 0;
    public int A1;
    public float B1;
    public final hu8 C1;
    public int D1;
    public int E1;
    public int F1;
    public y30 G1;
    public final e k1;
    public final ct8 l1;
    public final ArrayList m1;
    public float n1;
    public float o1;
    public boolean p1;
    public final ht8 q1;
    public final u6a r1;
    public int s1;
    public final FrameLayout t1;
    public boolean u1;
    public final lob v1;
    public final byte w1;
    public final boolean x1;
    public boolean y1;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lt8(e eVar, Context context, int i, boolean z, int i2, boolean z2, hu8 hu8Var, wie wieVar) {
        super(1, wieVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        this.D1 = yv7.d4;
        this.k1 = eVar;
        this.C1 = hu8Var;
        F(aje.b5);
        this.w1 = i2;
        this.x1 = z2;
        this.v1 = mob.h(nm.z2(null, R.raw.star_loader));
        sx5 sx5Var = new sx5((byte) 16, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.y0(i, arrayList, false);
            PremiumPreviewFragment.y0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.z0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new gu8(40, R.drawable.gift, ki6.M0(2131750760, null), ki6.M0(2131750759, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.m1.size()) {
                i3 = 0;
                break;
            } else if (((gu8) this.m1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            gu8 gu8Var = (gu8) this.m1.get(i3);
            this.m1.clear();
            this.m1.add(gu8Var);
            i3 = 0;
        }
        gu8 gu8Var2 = (gu8) this.m1.get(i3);
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        ot8 ot8Var = new ot8(aje.Jk, aje.Kk, aje.Lk, -1, null);
        ot8Var.o = 1.1f;
        ot8Var.p = 1.5f;
        ot8Var.q = -0.2f;
        ot8Var.m = true;
        u6a u6aVar = new u6a(this, getContext(), ot8Var, (byte) 25);
        this.r1 = u6aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.t1 = frameLayout;
        frameLayout.setContentDescription(ki6.M0(2131751964, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = nm.M(12.0f);
        int p = ro2.p(-1, 40);
        int p2 = ro2.p(-1, 100);
        imageView.setBackground(aje.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, nqh.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: dt8
            public final /* synthetic */ lt8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                lt8 lt8Var = this.b;
                switch (b2) {
                    case 0:
                        lt8Var.dismiss();
                        break;
                    default:
                        lt8Var.dismiss();
                        break;
                }
            }
        });
        sx5Var.addView(u6aVar, nqh.t(-1, -2, 1, 0, 16, 0, 0));
        ht8 ht8Var = new ht8(this, getContext());
        this.q1 = ht8Var;
        ht8Var.setOverScrollMode(2);
        ht8Var.setOffscreenPageLimit(0);
        ht8Var.setAdapter(new ai5(this, (byte) 2));
        this.z1 = i3;
        ht8Var.setCurrentItem(i3);
        sx5Var.addView(ht8Var, nqh.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        sx5Var.addView(frameLayout, nqh.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        py0 py0Var = new py0(getContext(), ht8Var, this.m1.size());
        ht8Var.b(new it8(this, py0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(sx5Var);
        linearLayout.setOrientation(1);
        int i4 = aje.P8;
        int i5 = aje.J9;
        py0Var.n = i4;
        py0Var.r = i5;
        if (!z2) {
            linearLayout.addView(py0Var, nqh.t(this.m1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        ct8 ct8Var = new ct8(wieVar, getContext(), true);
        this.l1 = ct8Var;
        ct8Var.y.setOnClickListener(new e93(this, eVar, z2, gu8Var2, (byte) 6));
        ct8Var.r.setOnClickListener(new View.OnClickListener(this) { // from class: dt8
            public final /* synthetic */ lt8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                lt8 lt8Var = this.b;
                switch (b22) {
                    case 0:
                        lt8Var.dismiss();
                        break;
                    default:
                        lt8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(ct8Var, nqh.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        cke.h(aje.b5, wieVar, frameLayout2);
        linearLayout.addView(frameLayout2, nqh.r(-1, 68, 80));
        if (i2 == 40) {
            ct8Var.c(c3b.k2(ki6.M0(2131743337, null)), true, false);
        } else if (b6f.h(i).p()) {
            ct8Var.c(ki6.M0(2131747396, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.Q = scrollView;
        sy6.e0(i).r1();
        A0();
        this.V0 = (byte) 83;
        jt8 jt8Var = new jt8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = jt8Var;
        int i6 = this.v0;
        jt8Var.setPadding(i6, this.u0 - 1, i6, 0);
    }

    public final void A0() {
        boolean z = this.y1;
        ct8 ct8Var = this.l1;
        if (z) {
            ct8Var.n.setText(ki6.M0(2131754938, null));
            return;
        }
        if (!this.x1) {
            ct8Var.n.setText(PremiumPreviewFragment.A0(this.a, this.C1));
            return;
        }
        byte b = this.w1;
        if (b == 4) {
            ct8Var.n.setText(ki6.M0(2131743308, null));
            ct8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            ct8Var.n.setText(ki6.M0(2131754938, null));
        } else {
            ct8Var.n.setText(ki6.M0(2131743309, null));
            ct8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public final void B0() {
        this.y1 = true;
        ct8 ct8Var = this.l1;
        ct8Var.w = false;
        ct8Var.d(true);
        A0();
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.s5 || i == yv7.p5) {
            A0();
            return;
        }
        if (i == yv7.o5) {
            boolean p = b6f.h(this.a).p();
            ct8 ct8Var = this.l1;
            if (p) {
                ct8Var.c(ki6.M0(2131747396, null), false, true);
            } else {
                ct8Var.w = false;
                ct8Var.d(true);
            }
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        yv7.e().n(this, yv7.s5);
        yv7.f(this.a).n(this, yv7.p5);
        yv7.f(this.a).n(this, yv7.o5);
        yv7.e().k(yv7.m1, 16);
    }

    @Override // dz0
    public final boolean g0() {
        ht8 ht8Var = this.q1;
        if (ht8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((kt8) ht8Var.getChildAt(0)).f;
            if (viewGroup instanceof ys8) {
                ys8 ys8Var = (ys8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                ys8Var.setOffset(r0.getMeasuredWidth());
                this.u1 = true;
                ofFloat.addUpdateListener(new bg0(ys8Var, (byte) 10));
                ofFloat.addListener(new e98((Object) this, (Object) ys8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(h63.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // dz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yv7.e().b(this, yv7.s5);
        yv7.f(this.a).b(this, yv7.p5);
        yv7.f(this.a).b(this, yv7.o5);
        y30 y30Var = new y30((byte) 5, getContext(), this);
        this.G1 = y30Var;
        cke.h(aje.b5, this.K0, y30Var);
        cke.l(this.G1, 5, aje.A6, this.K0);
        cke.l(this.G1, 3, aje.t8, this.K0);
        y30 y30Var2 = this.G1;
        int i = aje.s8;
        cke.l(y30Var2, 1, i, this.K0);
        cke.b(this.G1, i, this.K0, true);
        this.G1.setCastShadows(true);
        this.G1.setExtraHeight(nm.M(2.0f));
        this.G1.setBackButtonImage(R.drawable.ic_ab_back);
        this.G1.setActionBarMenuOnItemClick(new fz5(this, (byte) 28));
        this.b.addView(this.G1, nqh.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.G1.getLayoutParams()).topMargin = (-this.u0) - nm.M(2.0f);
        nm.Y3(this.G1, false, 1.0f, true, false);
        int i2 = this.z1;
        ArrayList arrayList = this.m1;
        if (((gu8) arrayList.get(i2)).a == 14) {
            this.G1.setTitle(ki6.M0(2131743254, null));
            this.G1.requestLayout();
            return;
        }
        if (((gu8) arrayList.get(this.z1)).a == 28) {
            this.G1.setTitle(ki6.M0(2131743701, null));
            this.G1.requestLayout();
            return;
        }
        byte b = ((gu8) arrayList.get(this.z1)).a;
        y30 y30Var3 = this.G1;
        if (b == 40) {
            y30Var3.setTitle(ki6.M0(2131750760, null));
            this.G1.requestLayout();
        } else {
            y30Var3.setTitle(ki6.M0(2131751272, null));
            this.G1.requestLayout();
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        yv7.e().k(yv7.l1, 16);
    }

    @Override // dz0
    public final boolean z() {
        int i = 0;
        while (true) {
            ht8 ht8Var = this.q1;
            if (i >= ht8Var.getChildCount()) {
                return true;
            }
            kt8 kt8Var = (kt8) ht8Var.getChildAt(i);
            if (kt8Var.a == this.z1) {
                if (kt8Var.f instanceof li0) {
                    return !((li0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void z0() {
        ht8 ht8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            ht8Var = this.q1;
            if (i3 >= ht8Var.getChildCount()) {
                break;
            }
            kt8 kt8Var = (kt8) ht8Var.getChildAt(i3);
            int i4 = kt8Var.a;
            ViewGroup viewGroup = kt8Var.f;
            if (i4 == this.z1 && (viewGroup instanceof li0) && ((m2 = ((li0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (kt8Var.a == this.A1 && (viewGroup instanceof li0) && ((m = ((li0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.E1;
        if (i >= 0) {
            float f = 1.0f - this.B1;
            i5 = Math.min(i5, (int) rh4.z(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.B1;
            i5 = Math.min(i5, (int) rh4.z(1.0f, f2, this.E1, i2 * f2));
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
        u6a u6aVar = this.r1;
        u6aVar.setTranslationX((z ? u6aVar.getMeasuredWidth() : -u6aVar.getMeasuredWidth()) * this.o1);
        if (i5 != this.F1) {
            this.F1 = i5;
            for (int i6 = 0; i6 < ht8Var.getChildCount(); i6++) {
                if (!((kt8) ht8Var.getChildAt(i6)).h) {
                    ht8Var.getChildAt(i6).setTranslationY(this.F1);
                }
            }
            u6aVar.setTranslationY(this.F1);
            frameLayout.setTranslationY(this.F1);
            this.b.invalidate();
            nm.Y3(this.G1, this.F1 < nm.M(this.w1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public lt8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public lt8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lt8(e eVar, Context context, int i, boolean z, int i2, boolean z2, hu8 hu8Var) {
        this(eVar, context, i, z, i2, z2, hu8Var, r0);
        wie wieVar;
        if (eVar == null) {
            wieVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().K0) {
            wieVar = eVar.getLastStoryViewer().H;
        } else {
            wieVar = eVar.getResourceProvider();
        }
    }

    public lt8(int i, wie wieVar, Context context) {
        this(null, context, b6f.w0, false, i, true, null, wieVar);
    }
}

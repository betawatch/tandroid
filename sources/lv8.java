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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lv8 extends ry0 implements tw7 {
    public static final /* synthetic */ int E1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public e30 D1;
    public final e h1;
    public final cv8 i1;
    public final ArrayList j1;
    public float k1;
    public float l1;
    public boolean m1;
    public final hv8 n1;
    public final k9a o1;
    public int p1;
    public final FrameLayout q1;
    public boolean r1;
    public final tsb s1;
    public final byte t1;
    public final boolean u1;
    public boolean v1;
    public int w1;
    public int x1;
    public float y1;
    public final jw8 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lv8(e eVar, Context context, int i, boolean z, int i2, boolean z2, jw8 jw8Var, k0c k0cVar) {
        super(1, k0cVar, context, false);
        final byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        this.A1 = xw7.d4;
        this.h1 = eVar;
        this.z1 = jw8Var;
        H(p0c.b5);
        this.t1 = i2;
        this.u1 = z2;
        this.s1 = usb.h(bm.z2(null, R.raw.star_loader));
        bm6 bm6Var = new bm6((byte) 12, getContext(), this);
        if (z || i2 == 35) {
            PremiumPreviewFragment.r0(i, arrayList, false);
            PremiumPreviewFragment.r0(i, arrayList, true);
        } else {
            PremiumPreviewFragment.s0(i, arrayList);
        }
        if (i2 == 40) {
            arrayList.clear();
            arrayList.add(new iw8(40, R.drawable.gift, wi6.M0(2131750793, null), wi6.M0(2131750792, null)));
        }
        int i3 = 0;
        while (true) {
            if (i3 >= this.j1.size()) {
                i3 = 0;
                break;
            } else if (((iw8) this.j1.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (z2) {
            iw8 iw8Var = (iw8) this.j1.get(i3);
            this.j1.clear();
            this.j1.add(iw8Var);
            i3 = 0;
        }
        iw8 iw8Var2 = (iw8) this.j1.get(i3);
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        ov8 ov8Var = new ov8(p0c.Jk, p0c.Kk, p0c.Lk, -1, null);
        ov8Var.o = 1.1f;
        ov8Var.p = 1.5f;
        ov8Var.q = -0.2f;
        ov8Var.m = true;
        k9a k9aVar = new k9a(this, getContext(), ov8Var, (byte) 23);
        this.o1 = k9aVar;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.q1 = frameLayout;
        frameLayout.setContentDescription(wi6.M0(2131751997, null));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.msg_close);
        int M = bm.M(12.0f);
        int p = fp2.p(-1, 40);
        int p2 = fp2.p(-1, 100);
        imageView.setBackground(p0c.h0(M, M, M, M, p, p2, p2));
        frameLayout.addView(imageView, n6f.e(24, 24, 17));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: dv8
            public final /* synthetic */ lv8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                lv8 lv8Var = this.b;
                switch (b2) {
                    case 0:
                        lv8Var.dismiss();
                        break;
                    default:
                        lv8Var.dismiss();
                        break;
                }
            }
        });
        bm6Var.addView(k9aVar, n6f.t(-1, -2, 1, 0, 16, 0, 0));
        hv8 hv8Var = new hv8(this, getContext());
        this.n1 = hv8Var;
        hv8Var.setOverScrollMode(2);
        hv8Var.setOffscreenPageLimit(0);
        hv8Var.setAdapter(new ei5(this, (byte) 2));
        this.w1 = i3;
        hv8Var.setCurrentItem(i3);
        bm6Var.addView(hv8Var, n6f.d(-1, 100.0f, 0, 0.0f, 18.0f, 0.0f, 0.0f));
        bm6Var.addView(frameLayout, n6f.d(52, 52.0f, 53, 0.0f, 24.0f, 0.0f, 0.0f));
        dy0 dy0Var = new dy0(getContext(), hv8Var, this.j1.size());
        hv8Var.b(new iv8(this, dy0Var, b));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.addView(bm6Var);
        linearLayout.setOrientation(1);
        int i4 = p0c.P8;
        int i5 = p0c.J9;
        dy0Var.n = i4;
        dy0Var.r = i5;
        if (!z2) {
            linearLayout.addView(dy0Var, n6f.t(this.j1.size() * 11, 5, 1, 0, 0, 0, 10));
        }
        final byte b2 = 1;
        cv8 cv8Var = new cv8(k0cVar, getContext(), true);
        this.i1 = cv8Var;
        cv8Var.y.setOnClickListener(new u93(this, eVar, z2, iw8Var2, (byte) 6));
        cv8Var.r.setOnClickListener(new View.OnClickListener(this) { // from class: dv8
            public final /* synthetic */ lv8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                lv8 lv8Var = this.b;
                switch (b22) {
                    case 0:
                        lv8Var.dismiss();
                        break;
                    default:
                        lv8Var.dismiss();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(cv8Var, n6f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        r1c.h(p0c.b5, k0cVar, frameLayout2);
        linearLayout.addView(frameLayout2, n6f.r(-1, 68, 80));
        if (i2 == 40) {
            cv8Var.c(o6b.k2(wi6.M0(2131743365, null)), true, false);
        } else if (znc.h(i).p()) {
            cv8Var.c(wi6.M0(2131747424, null), false, false);
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.addView(linearLayout);
        this.N = scrollView;
        uz6.e0(i).r1();
        A0();
        this.S0 = (byte) 83;
        jv8 jv8Var = new jv8(this, getContext(), scrollView, getContext().getDrawable(R.drawable.header_shadow).mutate());
        this.b = jv8Var;
        int i6 = this.s0;
        jv8Var.setPadding(i6, this.r0 - 1, i6, 0);
    }

    @Override // ry0
    public final boolean A() {
        int i = 0;
        while (true) {
            hv8 hv8Var = this.n1;
            if (i >= hv8Var.getChildCount()) {
                return true;
            }
            kv8 kv8Var = (kv8) hv8Var.getChildAt(i);
            if (kv8Var.a == this.w1) {
                if (kv8Var.f instanceof vh0) {
                    return !((vh0) r1).b.canScrollVertically(-1);
                }
            }
            i++;
        }
    }

    public final void A0() {
        boolean z = this.v1;
        cv8 cv8Var = this.i1;
        if (z) {
            cv8Var.n.setText(wi6.M0(2131754938, null));
            return;
        }
        if (!this.u1) {
            cv8Var.n.setText(PremiumPreviewFragment.t0(this.a, this.z1));
            return;
        }
        byte b = this.t1;
        if (b == 4) {
            cv8Var.n.setText(wi6.M0(2131743336, null));
            cv8Var.setIcon(R.raw.unlock_icon);
        } else if (b != 10) {
            cv8Var.n.setText(wi6.M0(2131754938, null));
        } else {
            cv8Var.n.setText(wi6.M0(2131743337, null));
            cv8Var.setIcon(R.raw.unlock_icon);
        }
    }

    public final void B0() {
        this.v1 = true;
        cv8 cv8Var = this.i1;
        cv8Var.w = false;
        cv8Var.d(true);
        A0();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.r5 || i == xw7.o5) {
            A0();
            return;
        }
        if (i == xw7.n5) {
            boolean p = znc.h(this.a).p();
            cv8 cv8Var = this.i1;
            if (p) {
                cv8Var.c(wi6.M0(2131747424, null), false, true);
            } else {
                cv8Var.w = false;
                cv8Var.d(true);
            }
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        xw7.e().n(this, xw7.r5);
        xw7.f(this.a).n(this, xw7.o5);
        xw7.f(this.a).n(this, xw7.n5);
        xw7.e().k(xw7.m1, 16);
    }

    @Override // ry0
    public final boolean f0() {
        hv8 hv8Var = this.n1;
        if (hv8Var.getChildCount() > 0) {
            ViewGroup viewGroup = ((kv8) hv8Var.getChildAt(0)).f;
            if (viewGroup instanceof yu8) {
                yu8 yu8Var = (yu8) viewGroup;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r0.getMeasuredWidth(), 0.0f);
                yu8Var.setOffset(r0.getMeasuredWidth());
                this.r1 = true;
                ofFloat.addUpdateListener(new lf0(yu8Var, (byte) 10));
                ofFloat.addListener(new sa8((Object) this, (Object) yu8Var, (byte) 3));
                ofFloat.setDuration(500L);
                ofFloat.setStartDelay(100L);
                ofFloat.setInterpolator(a73.h);
                ofFloat.start();
            }
        }
        return false;
    }

    @Override // ry0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xw7.e().b(this, xw7.r5);
        xw7.f(this.a).b(this, xw7.o5);
        xw7.f(this.a).b(this, xw7.n5);
        e30 e30Var = new e30((byte) 4, getContext(), this);
        this.D1 = e30Var;
        r1c.h(p0c.b5, this.H0, e30Var);
        r1c.l(this.D1, 5, p0c.A6, this.H0);
        r1c.l(this.D1, 3, p0c.t8, this.H0);
        e30 e30Var2 = this.D1;
        int i = p0c.s8;
        r1c.l(e30Var2, 1, i, this.H0);
        r1c.b(this.D1, i, this.H0, true);
        this.D1.setCastShadows(true);
        this.D1.setExtraHeight(bm.M(2.0f));
        this.D1.setBackButtonImage(R.drawable.ic_ab_back);
        this.D1.setActionBarMenuOnItemClick(new bz5(this, (byte) 27));
        this.b.addView(this.D1, n6f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ((FrameLayout.LayoutParams) this.D1.getLayoutParams()).topMargin = (-this.r0) - bm.M(2.0f);
        bm.X3(this.D1, false, 1.0f, true, false);
        int i2 = this.w1;
        ArrayList arrayList = this.j1;
        if (((iw8) arrayList.get(i2)).a == 14) {
            this.D1.setTitle(wi6.M0(2131743282, null));
            this.D1.requestLayout();
            return;
        }
        if (((iw8) arrayList.get(this.w1)).a == 28) {
            this.D1.setTitle(wi6.M0(2131743729, null));
            this.D1.requestLayout();
            return;
        }
        byte b = ((iw8) arrayList.get(this.w1)).a;
        e30 e30Var3 = this.D1;
        if (b == 40) {
            e30Var3.setTitle(wi6.M0(2131750793, null));
            this.D1.requestLayout();
        } else {
            e30Var3.setTitle(wi6.M0(2131751305, null));
            this.D1.requestLayout();
        }
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        super.show();
        xw7.e().k(xw7.l1, 16);
    }

    public final void z0() {
        hv8 hv8Var;
        View m;
        View m2;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            hv8Var = this.n1;
            if (i3 >= hv8Var.getChildCount()) {
                break;
            }
            kv8 kv8Var = (kv8) hv8Var.getChildAt(i3);
            int i4 = kv8Var.a;
            ViewGroup viewGroup = kv8Var.f;
            if (i4 == this.w1 && (viewGroup instanceof vh0) && ((m2 = ((vh0) viewGroup).c.m(0)) == null || (i = m2.getTop()) < 0)) {
                i = 0;
            }
            if (kv8Var.a == this.x1 && (viewGroup instanceof vh0) && ((m = ((vh0) viewGroup).c.m(0)) == null || (i2 = m.getTop()) < 0)) {
                i2 = 0;
            }
            i3++;
        }
        int i5 = this.B1;
        if (i >= 0) {
            float f = 1.0f - this.y1;
            i5 = Math.min(i5, (int) ho4.z(1.0f, f, i5, i * f));
        }
        if (i2 >= 0) {
            float f2 = this.y1;
            i5 = Math.min(i5, (int) ho4.z(1.0f, f2, this.B1, i2 * f2));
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
        k9a k9aVar = this.o1;
        k9aVar.setTranslationX((z ? k9aVar.getMeasuredWidth() : -k9aVar.getMeasuredWidth()) * this.l1);
        if (i5 != this.C1) {
            this.C1 = i5;
            for (int i6 = 0; i6 < hv8Var.getChildCount(); i6++) {
                if (!((kv8) hv8Var.getChildAt(i6)).h) {
                    hv8Var.getChildAt(i6).setTranslationY(this.C1);
                }
            }
            k9aVar.setTranslationY(this.C1);
            frameLayout.setTranslationY(this.C1);
            this.b.invalidate();
            bm.X3(this.D1, this.C1 < bm.M(this.t1 == 40 ? 5.0f : 30.0f), 1.0f, true, true);
        }
    }

    public lv8(e eVar, int i, boolean z) {
        this(eVar, eVar.getContext(), eVar.getCurrentAccount(), false, i, z, null);
    }

    public lv8(e eVar, Context context, int i, int i2, boolean z) {
        this(eVar, context, i, false, i2, z, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lv8(e eVar, Context context, int i, boolean z, int i2, boolean z2, jw8 jw8Var) {
        this(eVar, context, i, z, i2, z2, jw8Var, r0);
        k0c k0cVar;
        if (eVar == null) {
            k0cVar = null;
        } else if (eVar.getLastStoryViewer() != null && !eVar.getLastStoryViewer().H0) {
            k0cVar = eVar.getLastStoryViewer().E;
        } else {
            k0cVar = eVar.getResourceProvider();
        }
    }

    public lv8(int i, k0c k0cVar, Context context) {
        this(null, context, znc.t0, false, i, true, null, k0cVar);
    }
}

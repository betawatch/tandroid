// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jz8 extends FrameLayout implements zr7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final a61 H;
    public boolean I;
    public final qla a;
    public final int b;
    public final rtb c;
    public boolean d;
    public s2b e;
    public final wa f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public jz8(qla qlaVar, int i, rtb rtbVar) {
        super(qlaVar.getContext());
        this.n = ol.q.y;
        Context context = qlaVar.getContext();
        this.a = qlaVar;
        this.b = i;
        this.c = rtbVar;
        wa waVar = new wa(context, i, new qn8(this, (byte) 5), new ez8(this), new ez8(this), rtbVar, qlaVar);
        this.f = waVar;
        waVar.g3.r = false;
        waVar.setSelectorType(9);
        waVar.setSelectorDrawableColor(0);
        waVar.setClipToPadding(false);
        waVar.setClipChildren(false);
        addView(waVar, sye.e(-1, -1, ds7.D1));
        g();
        waVar.j(new ck1(this, qlaVar, (byte) 8));
        fz8 fz8Var = new fz8(qlaVar);
        fz8Var.m = false;
        fz8Var.C = false;
        fz8Var.o(j63.h);
        fz8Var.n(350L);
        waVar.setItemAnimator(fz8Var);
        new hy5(new gz8(this, qlaVar)).h(waVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (qlaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.E = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.E, sye.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.F = textView;
            textView.setTextSize(1, 20.0f);
            this.F.setTypeface(ol.o());
            uub.X(this.F, wtb.G6, rtbVar);
            this.F.setText(of6.M0(2131750196, null));
            this.E.addView(this.F, sye.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.G = textView2;
            textView2.setTextSize(1, 14.0f);
            uub.X(this.G, wtb.y6, rtbVar);
            this.G.setText(of6.M0(2131750197, null));
            this.E.addView(this.G, sye.t(-2, -2, 1, 0, 10, 0, 0));
            a61 a61Var = new a61(rtbVar, getContext(), true);
            this.H = a61Var;
            a61Var.i(of6.M0(2131750198, null), false, true);
            this.E.addView(this.H, sye.t(ds7.d3, 44, 1, 0, 19, 0, 12));
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: bz8
                public final /* synthetic */ jz8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    jz8 jz8Var = this.b;
                    switch (b2) {
                        case 0:
                            s2b s2bVar = jz8Var.e;
                            if (s2bVar != null) {
                                if (!s2bVar.e || s2bVar.g != 783) {
                                    s2bVar.g = 783;
                                    s2bVar.e = true;
                                    s2bVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jz8Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, sye.d(-1, -1.0f, ds7.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            waVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.E;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(qlaVar.e.h() ? (byte) 0 : (byte) 8);
                return;
            }
            return;
        }
        this.y = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.E = null;
        this.r = new FrameLayout(getContext());
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        this.s = linearLayout3;
        linearLayout3.setOrientation(1);
        this.r.addView(this.s, sye.e(-2, -2, 17));
        af0 af0Var = new af0(getContext());
        af0Var.setImageDrawable(new k79(R.raw.utyan_empty, ol.M(120.0f), ol.M(120.0f)));
        this.s.addView(af0Var, sye.t(ds7.E1, ds7.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(ol.o());
        uub.X(this.w, wtb.G6, rtbVar);
        this.w.setText(of6.M0(2131746383, null));
        this.s.addView(this.w, sye.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = wtb.Fi;
        uub.X(textView5, i2, rtbVar);
        this.x.setText(of6.M0(2131746384, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: bz8
            public final /* synthetic */ jz8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                jz8 jz8Var = this.b;
                switch (b2) {
                    case 0:
                        s2b s2bVar = jz8Var.e;
                        if (s2bVar != null) {
                            if (!s2bVar.e || s2bVar.g != 783) {
                                s2bVar.g = 783;
                                s2bVar.e = true;
                                s2bVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        jz8Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(ol.M(10.0f), ol.M(4.0f), ol.M(10.0f), ol.M(4.0f));
        uub.R(this.x, wtb.Y(wtb.p1(0.1f, wtb.v0(i2, rtbVar)), 4, 4), null, uub.K(0.1f, i2), rtbVar);
        d5f.a(this.x);
        this.s.addView(this.x, sye.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, sye.e(-1, -1, ds7.D1));
        waVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        wa waVar;
        if (this.h != z) {
            this.h = z;
            qla qlaVar = this.a;
            qlaVar.q(qlaVar.g());
            int i = 0;
            while (true) {
                waVar = this.f;
                if (i >= waVar.getChildCount()) {
                    break;
                }
                View childAt = waVar.getChildAt(i);
                if (childAt instanceof a15) {
                    ((a15) childAt).e(z, true);
                }
                i++;
            }
            kfc kfcVar = waVar.g3;
            if (kfcVar != null) {
                kfcVar.T();
            }
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    ol.d3(new v96(profileActivity, (byte) 29));
                }
            }
        }
    }

    public final /* synthetic */ void b() {
        setReordering(true);
    }

    public final /* synthetic */ void c() {
        setReordering(true);
    }

    public final /* synthetic */ void d() {
        setReordering(true);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.H3 && objArr[1] == this.e) {
            f(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            wa waVar = this.f;
            if (waVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < waVar.getChildCount(); i3++) {
                    if (!(waVar.getChildAt(i3) instanceof kn4)) {
                    }
                }
                return;
            }
            this.e.a();
        }
    }

    public final void e() {
        if (this.h) {
            s2b s2bVar = this.e;
            if (s2bVar != null) {
                s2bVar.p();
            }
            setReordering(false);
        }
    }

    public final void f(boolean z) {
        kfc kfcVar;
        wa waVar = this.f;
        if (waVar == null || (kfcVar = waVar.g3) == null) {
            return;
        }
        boolean canScrollVertically = waVar.canScrollVertically(-1);
        kfcVar.O(z);
        if (canScrollVertically) {
            return;
        }
        waVar.z0(0);
    }

    public final void g() {
        qla qlaVar = this.a;
        setClipChildren(qlaVar.M == 0);
        wa waVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) waVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -qlaVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-qlaVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -qlaVar.N;
            waVar.setLayoutParams(marginLayoutParams);
        }
        waVar.setPadding(ol.M(9.0f), qlaVar.M + qlaVar.L, ol.M(9.0f), ol.M(86.0f) + qlaVar.N);
    }

    public float getTabsHeight() {
        wa waVar = this.f;
        float y = waVar.getY();
        for (int i = 0; i < waVar.getChildCount(); i++) {
            View childAt = waVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof a15) {
                if (S == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (S == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.b).b(this, ds7.H3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.b).n(this, ds7.H3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setVisibleHeight(this.n);
    }

    public void setHasTabs(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        wa waVar = this.f;
        boolean canScrollVertically = waVar.canScrollVertically(-1);
        waVar.g3.O(true);
        if (!canScrollVertically) {
            waVar.z0(0);
        }
        this.a.p();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(ol.y1(i, ol.M(150.0f), ol.M(220.0f)));
        float S1 = ol.S1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(S1);
            this.s.setScaleY(S1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.E.setScaleX(S1);
            this.E.setScaleY(S1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}

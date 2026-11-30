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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class px8 extends FrameLayout implements hq7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final d51 H;
    public boolean I;
    public final wja a;
    public final int b;
    public final trb c;
    public boolean d;
    public v0b e;
    public final wa f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public px8(wja wjaVar, int i, trb trbVar) {
        super(wjaVar.getContext());
        this.n = hl.q.y;
        Context context = wjaVar.getContext();
        this.a = wjaVar;
        this.b = i;
        this.c = trbVar;
        wa waVar = new wa(context, i, new wl8(this, (byte) 5), new kx8(this), new kx8(this), trbVar, wjaVar);
        this.f = waVar;
        waVar.g3.r = false;
        waVar.setSelectorType(9);
        waVar.setSelectorDrawableColor(0);
        waVar.setClipToPadding(false);
        waVar.setClipChildren(false);
        addView(waVar, rwe.e(-1, -1, lq7.D1));
        g();
        waVar.j(new dj1(this, wjaVar, (byte) 8));
        lx8 lx8Var = new lx8(wjaVar);
        lx8Var.m = false;
        lx8Var.C = false;
        lx8Var.o(v43.h);
        lx8Var.n(350L);
        waVar.setItemAnimator(lx8Var);
        new pw5(new mx8(this, wjaVar)).h(waVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (wjaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.E = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.E, rwe.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.F = textView;
            textView.setTextSize(1, 20.0f);
            this.F.setTypeface(hl.o());
            vsb.X(this.F, xrb.G6, trbVar);
            this.F.setText(xd6.M0(2131750196, null));
            this.E.addView(this.F, rwe.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.G = textView2;
            textView2.setTextSize(1, 14.0f);
            vsb.X(this.G, xrb.y6, trbVar);
            this.G.setText(xd6.M0(2131750197, null));
            this.E.addView(this.G, rwe.t(-2, -2, 1, 0, 10, 0, 0));
            d51 d51Var = new d51(trbVar, getContext(), true);
            this.H = d51Var;
            d51Var.i(xd6.M0(2131750198, null), false, true);
            this.E.addView(this.H, rwe.t(lq7.d3, 44, 1, 0, 19, 0, 12));
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: hx8
                public final /* synthetic */ px8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    px8 px8Var = this.b;
                    switch (b2) {
                        case 0:
                            v0b v0bVar = px8Var.e;
                            if (v0bVar != null) {
                                if (!v0bVar.e || v0bVar.g != 783) {
                                    v0bVar.g = 783;
                                    v0bVar.e = true;
                                    v0bVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            px8Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, rwe.d(-1, -1.0f, lq7.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            waVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.E;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(wjaVar.e.h() ? (byte) 0 : (byte) 8);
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
        this.r.addView(this.s, rwe.e(-2, -2, 17));
        de0 de0Var = new de0(getContext());
        de0Var.setImageDrawable(new p59(R.raw.utyan_empty, hl.M(120.0f), hl.M(120.0f)));
        this.s.addView(de0Var, rwe.t(lq7.E1, lq7.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(hl.o());
        vsb.X(this.w, xrb.G6, trbVar);
        this.w.setText(xd6.M0(2131746388, null));
        this.s.addView(this.w, rwe.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = xrb.Fi;
        vsb.X(textView5, i2, trbVar);
        this.x.setText(xd6.M0(2131746389, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: hx8
            public final /* synthetic */ px8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                px8 px8Var = this.b;
                switch (b2) {
                    case 0:
                        v0b v0bVar = px8Var.e;
                        if (v0bVar != null) {
                            if (!v0bVar.e || v0bVar.g != 783) {
                                v0bVar.g = 783;
                                v0bVar.e = true;
                                v0bVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        px8Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(hl.M(10.0f), hl.M(4.0f), hl.M(10.0f), hl.M(4.0f));
        vsb.R(this.x, xrb.Y(xrb.p1(0.1f, xrb.v0(i2, trbVar)), 4, 4), null, vsb.K(0.1f, i2), trbVar);
        c3f.a(this.x);
        this.s.addView(this.x, rwe.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, rwe.e(-1, -1, lq7.D1));
        waVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        wa waVar;
        if (this.h != z) {
            this.h = z;
            wja wjaVar = this.a;
            wjaVar.q(wjaVar.g());
            int i = 0;
            while (true) {
                waVar = this.f;
                if (i >= waVar.getChildCount()) {
                    break;
                }
                View childAt = waVar.getChildAt(i);
                if (childAt instanceof kz4) {
                    ((kz4) childAt).e(z, true);
                }
                i++;
            }
            jdc jdcVar = waVar.g3;
            if (jdcVar != null) {
                jdcVar.T();
            }
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    hl.d3(new f86(profileActivity, (byte) 29));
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

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.H3 && objArr[1] == this.e) {
            f(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            wa waVar = this.f;
            if (waVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < waVar.getChildCount(); i3++) {
                    if (!(waVar.getChildAt(i3) instanceof ul4)) {
                    }
                }
                return;
            }
            this.e.a();
        }
    }

    public final void e() {
        if (this.h) {
            v0b v0bVar = this.e;
            if (v0bVar != null) {
                v0bVar.p();
            }
            setReordering(false);
        }
    }

    public final void f(boolean z) {
        jdc jdcVar;
        wa waVar = this.f;
        if (waVar == null || (jdcVar = waVar.g3) == null) {
            return;
        }
        boolean canScrollVertically = waVar.canScrollVertically(-1);
        jdcVar.O(z);
        if (canScrollVertically) {
            return;
        }
        waVar.y0(0);
    }

    public final void g() {
        wja wjaVar = this.a;
        setClipChildren(wjaVar.M == 0);
        wa waVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) waVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -wjaVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-wjaVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -wjaVar.N;
            waVar.setLayoutParams(marginLayoutParams);
        }
        waVar.setPadding(hl.M(9.0f), wjaVar.M + wjaVar.L, hl.M(9.0f), hl.M(86.0f) + wjaVar.N);
    }

    public float getTabsHeight() {
        wa waVar = this.f;
        float y = waVar.getY();
        for (int i = 0; i < waVar.getChildCount(); i++) {
            View childAt = waVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof kz4) {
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
        lq7.f(this.b).b(this, lq7.H3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.b).n(this, lq7.H3);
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
            waVar.y0(0);
        }
        this.a.p();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(hl.y1(i, hl.M(150.0f), hl.M(220.0f)));
        float S1 = hl.S1(0.6f, 1.0f, l);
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

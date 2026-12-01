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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sy8 extends FrameLayout implements jr7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final o51 H;
    public boolean I;
    public final bla a;
    public final int b;
    public final ysb c;
    public boolean d;
    public z1b e;
    public final va f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public sy8(bla blaVar, int i, ysb ysbVar) {
        super(blaVar.getContext());
        this.n = gl.q.y;
        Context context = blaVar.getContext();
        this.a = blaVar;
        this.b = i;
        this.c = ysbVar;
        va vaVar = new va(context, i, new bn8(this, (byte) 5), new ny8(this), new ny8(this), ysbVar, blaVar);
        this.f = vaVar;
        vaVar.g3.r = false;
        vaVar.setSelectorType(9);
        vaVar.setSelectorDrawableColor(0);
        vaVar.setClipToPadding(false);
        vaVar.setClipChildren(false);
        addView(vaVar, uxe.e(-1, -1, nr7.D1));
        g();
        vaVar.j(new pj1(this, blaVar, (byte) 8));
        oy8 oy8Var = new oy8(blaVar);
        oy8Var.m = false;
        oy8Var.C = false;
        oy8Var.o(q53.h);
        oy8Var.n(350L);
        vaVar.setItemAnimator(oy8Var);
        new ox5(new py8(this, blaVar)).h(vaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        final byte b = 1;
        if (blaVar.d != this.e) {
            this.r = null;
            this.w = null;
            this.x = null;
            this.s = null;
            this.y = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.E = linearLayout;
            linearLayout.setOrientation(1);
            this.y.addView(this.E, uxe.e(-2, -2, 17));
            TextView textView = new TextView(getContext());
            this.F = textView;
            textView.setTextSize(1, 20.0f);
            this.F.setTypeface(gl.o());
            aub.X(this.F, ctb.G6, ysbVar);
            this.F.setText(ve6.M0(2131750196, null));
            this.E.addView(this.F, uxe.t(-2, -2, 1, 0, 0, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.G = textView2;
            textView2.setTextSize(1, 14.0f);
            aub.X(this.G, ctb.y6, ysbVar);
            this.G.setText(ve6.M0(2131750197, null));
            this.E.addView(this.G, uxe.t(-2, -2, 1, 0, 10, 0, 0));
            o51 o51Var = new o51(ysbVar, getContext(), true);
            this.H = o51Var;
            o51Var.i(ve6.M0(2131750198, null), false, true);
            this.E.addView(this.H, uxe.t(nr7.d3, 44, 1, 0, 19, 0, 12));
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: ky8
                public final /* synthetic */ sy8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    byte b2 = b;
                    sy8 sy8Var = this.b;
                    switch (b2) {
                        case 0:
                            z1b z1bVar = sy8Var.e;
                            if (z1bVar != null) {
                                if (!z1bVar.e || z1bVar.g != 783) {
                                    z1bVar.g = 783;
                                    z1bVar.e = true;
                                    z1bVar.k(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            sy8Var.a.a();
                            break;
                    }
                }
            });
            addView(this.y, uxe.d(-1, -1.0f, nr7.D1, 0.0f, -12.0f, 0.0f, 0.0f));
            vaVar.setEmptyView(this.y);
            LinearLayout linearLayout2 = this.E;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(blaVar.e.h() ? (byte) 0 : (byte) 8);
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
        this.r.addView(this.s, uxe.e(-2, -2, 17));
        ne0 ne0Var = new ne0(getContext());
        ne0Var.setImageDrawable(new r69(R.raw.utyan_empty, gl.M(120.0f), gl.M(120.0f)));
        this.s.addView(ne0Var, uxe.t(nr7.E1, nr7.E1, 1, 0, 0, 0, 0));
        TextView textView3 = new TextView(getContext());
        this.w = textView3;
        textView3.setTextSize(1, 17.0f);
        this.w.setTypeface(gl.o());
        aub.X(this.w, ctb.G6, ysbVar);
        this.w.setText(ve6.M0(2131746388, null));
        this.s.addView(this.w, uxe.t(-2, -2, 1, 0, 12, 0, 0));
        TextView textView4 = new TextView(getContext());
        this.x = textView4;
        textView4.setTextSize(1, 14.0f);
        TextView textView5 = this.x;
        int i2 = ctb.Fi;
        aub.X(textView5, i2, ysbVar);
        this.x.setText(ve6.M0(2131746389, null));
        this.x.setOnClickListener(new View.OnClickListener(this) { // from class: ky8
            public final /* synthetic */ sy8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = r2;
                sy8 sy8Var = this.b;
                switch (b2) {
                    case 0:
                        z1b z1bVar = sy8Var.e;
                        if (z1bVar != null) {
                            if (!z1bVar.e || z1bVar.g != 783) {
                                z1bVar.g = 783;
                                z1bVar.e = true;
                                z1bVar.k(true);
                                break;
                            }
                        }
                        break;
                    default:
                        sy8Var.a.a();
                        break;
                }
            }
        });
        this.x.setPadding(gl.M(10.0f), gl.M(4.0f), gl.M(10.0f), gl.M(4.0f));
        aub.R(this.x, ctb.Y(ctb.p1(0.1f, ctb.v0(i2, ysbVar)), 4, 4), null, aub.K(0.1f, i2), ysbVar);
        f4f.a(this.x);
        this.s.addView(this.x, uxe.t(-2, -2, 1, 0, 8, 0, 0));
        addView(this.r, uxe.e(-1, -1, nr7.D1));
        vaVar.setEmptyView(this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReordering(boolean z) {
        va vaVar;
        if (this.h != z) {
            this.h = z;
            bla blaVar = this.a;
            blaVar.q(blaVar.g());
            int i = 0;
            while (true) {
                vaVar = this.f;
                if (i >= vaVar.getChildCount()) {
                    break;
                }
                View childAt = vaVar.getChildAt(i);
                if (childAt instanceof h05) {
                    ((h05) childAt).e(z, true);
                }
                i++;
            }
            oec oecVar = vaVar.g3;
            if (oecVar != null) {
                oecVar.T();
            }
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    gl.d3(new c96(profileActivity, (byte) 29));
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

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.H3 && objArr[1] == this.e) {
            f(true);
            if (this.e == null || !isAttachedToWindow()) {
                return;
            }
            va vaVar = this.f;
            if (vaVar.canScrollVertically(1)) {
                for (int i3 = 0; i3 < vaVar.getChildCount(); i3++) {
                    if (!(vaVar.getChildAt(i3) instanceof sm4)) {
                    }
                }
                return;
            }
            this.e.a();
        }
    }

    public final void e() {
        if (this.h) {
            z1b z1bVar = this.e;
            if (z1bVar != null) {
                z1bVar.p();
            }
            setReordering(false);
        }
    }

    public final void f(boolean z) {
        oec oecVar;
        va vaVar = this.f;
        if (vaVar == null || (oecVar = vaVar.g3) == null) {
            return;
        }
        boolean canScrollVertically = vaVar.canScrollVertically(-1);
        oecVar.O(z);
        if (canScrollVertically) {
            return;
        }
        vaVar.z0(0);
    }

    public final void g() {
        bla blaVar = this.a;
        setClipChildren(blaVar.M == 0);
        va vaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -blaVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-blaVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -blaVar.N;
            vaVar.setLayoutParams(marginLayoutParams);
        }
        vaVar.setPadding(gl.M(9.0f), blaVar.M + blaVar.L, gl.M(9.0f), gl.M(86.0f) + blaVar.N);
    }

    public float getTabsHeight() {
        va vaVar = this.f;
        float y = vaVar.getY();
        for (int i = 0; i < vaVar.getChildCount(); i++) {
            View childAt = vaVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof h05) {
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
        nr7.f(this.b).b(this, nr7.H3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.b).n(this, nr7.H3);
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
        va vaVar = this.f;
        boolean canScrollVertically = vaVar.canScrollVertically(-1);
        vaVar.g3.O(true);
        if (!canScrollVertically) {
            vaVar.z0(0);
        }
        this.a.p();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(gl.y1(i, gl.M(150.0f), gl.M(220.0f)));
        float S1 = gl.S1(0.6f, 1.0f, l);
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

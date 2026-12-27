// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m46 extends e implements m28 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public l46 M;
    public long N;
    public boolean O;
    public lo6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final t04 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public ane d;
    public pz0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public qfa s;
    public qi9 w;
    public int x;
    public boolean y;

    public m46() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = aee.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new t04(this, (byte) 16);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = w50.e(context, R.drawable.telegram_logo);
        this.I = e;
        final byte b = 0;
        e.setBounds(0, an.M(8.666f), an.M(115.0f), an.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131747313, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        ti9 ti9Var = new ti9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(ti9Var, hyg.e(28, 28, 17));
        qfa qfaVar = new qfa(this, context, frameLayout, (byte) 20);
        this.s = qfaVar;
        scrollView.addView(qfaVar, hyg.x(-1, -2, 51));
        qi9 qi9Var = new qi9(R.raw.sun, an.M(28.0f), an.M(28.0f), true, null);
        this.w = qi9Var;
        qi9Var.h = true;
        qi9Var.d0 = true;
        qi9Var.j();
        this.w.L(fqd.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(fqd.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        ti9Var.setContentDescription(oo6.M0(fqd.B0().o() ? 2131754746 : 2131754745, null));
        ti9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new h46(this, ti9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, hyg.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, hyg.e(q28.d3, q28.f2, 17));
        textureView.setSurfaceTextureListener(new j46(this, b));
        ane aneVar = new ane(context);
        this.d = aneVar;
        aneVar.setAdapter(new in5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, hyg.c(-1.0f, -1));
        this.d.b(new ix(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        y4h.b(w8Var, 0.02f, 1.2f);
        this.n.setText(oo6.M0(2131744364, null));
        this.n.setGravity(17);
        this.n.setTypeface(an.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        this.s.addView(this.n, hyg.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: i46
            public final /* synthetic */ m46 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                m46 m46Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!m46Var.H) {
                            m46Var.H = true;
                            m46Var.presentFragment(new vu6(), true);
                            m46Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!m46Var.H && m46Var.P != null) {
                            m46Var.H = true;
                            df dfVar = new df(3, null, view.getContext());
                            dfVar.m0 = false;
                            dfVar.r(1000L);
                            q28.e().a(new fx0(m46Var, dfVar, b4), q28.G4);
                            oo6.D0().d(m46Var.P, true, false, m46Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        pz0 pz0Var = new pz0(context, this.d, 6);
        this.e = pz0Var;
        this.s.addView(pz0Var, hyg.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, hyg.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: i46
            public final /* synthetic */ m46 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                m46 m46Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!m46Var.H) {
                            m46Var.H = true;
                            m46Var.presentFragment(new vu6(), true);
                            m46Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!m46Var.H && m46Var.P != null) {
                            m46Var.H = true;
                            df dfVar = new df(3, null, view.getContext());
                            dfVar.m0 = false;
                            dfVar.r(1000L);
                            q28.e().a(new fx0(m46Var, dfVar, b4), q28.G4);
                            oo6.D0().d(m46Var.P, true, false, m46Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, hyg.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        q28.e().b(this, q28.H4);
        int i = this.c;
        q28.f(i).b(this, q28.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        oo6.D0().V0(i, true);
        h0();
        this.y = true;
        i0(false);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.H4 || i == q28.K2) {
            h0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o5h.a(new k30(this, (byte) 8), fqd.X5, fqd.k6, fqd.J9, fqd.K9, fqd.Bi, fqd.A6);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0() {
        String str;
        int i;
        lo6 lo6Var;
        int i2;
        lo6 lo6Var2;
        m46 m46Var;
        lo6 lo6Var3 = oo6.D0().B;
        int i3 = this.c;
        String str2 = wp7.w1(i3).y3;
        if ((str2 == null || (str2.equals("en") && oo6.D0().z.getLanguage() != null && !oo6.D0().z.getLanguage().equals("en"))) && (str2 = oo6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            lo6Var = lo6Var3;
            switch (str3) {
                case "he":
                    str = "iw";
                    break;
                case "id":
                    str = "in";
                    break;
                case "in":
                    str = "id";
                    break;
                case "iw":
                    str = "he";
                    break;
                case "ji":
                    str = "yi";
                    break;
                case "jv":
                    str = "jw";
                    break;
                case "jw":
                    str = "jv";
                    break;
                case "nb":
                    str = "no";
                    break;
                case "no":
                    str = "nb";
                    break;
                case "yi":
                    str = "ji";
                    break;
                case "fil":
                    str = "tl";
                    break;
            }
            lo6Var2 = null;
            lo6 lo6Var4 = null;
            for (i2 = 0; i2 < oo6.D0().J.size(); i2++) {
                lo6 lo6Var5 = (lo6) oo6.D0().J.get(i2);
                if (lo6Var5.c.equals("en")) {
                    lo6Var2 = lo6Var5;
                }
                if (lo6Var5.c.replace("_", "-").equals(str2) || lo6Var5.c.equals(str3) || lo6Var5.c.equals(str)) {
                    lo6Var4 = lo6Var5;
                }
                if (lo6Var2 != null && lo6Var4 != null) {
                    lo6 lo6Var6 = lo6Var4;
                    if (lo6Var2 == null || lo6Var6 == null || lo6Var2 == lo6Var6) {
                        return;
                    }
                    a2d a2dVar = new a2d();
                    a2dVar.lang_pack = "android";
                    if (lo6Var6 != lo6Var) {
                        a2dVar.lang_code = lo6Var6.c();
                        m46Var = this;
                        m46Var.P = lo6Var6;
                    } else {
                        m46Var = this;
                        a2dVar.lang_code = lo6Var2.c();
                        m46Var.P = lo6Var2;
                    }
                    a2dVar.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(a2dVar, new k34(m46Var, str2, (byte) 13), 8);
                    return;
                }
            }
            lo6 lo6Var62 = lo6Var4;
            if (lo6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        lo6Var = lo6Var3;
        i = i3;
        str = null;
        lo6Var2 = null;
        lo6 lo6Var42 = null;
        while (i2 < oo6.D0().J.size()) {
        }
        lo6 lo6Var622 = lo6Var42;
        if (lo6Var2 == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    public final void i0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = fqd.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(fqd.yi)});
        this.I.setColorFilter(fqd.q1(0.9f, getThemedColor(fqd.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = fqd.X5;
        view.setBackgroundColor(fqd.v0(null, i2, false));
        this.f.setTextColor(fqd.v0(null, fqd.k6, false));
        this.n.setTextColor(fqd.v0(null, fqd.Bi, false));
        w8 w8Var = this.n;
        int M = an.M(24.0f);
        int v0 = fqd.v0(null, fqd.zi, false);
        w8Var.setBackground(fqd.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = fqd.v0(null, i2, false);
        if (!z) {
            Intro.a(fqd.v0(null, i2, false));
            return;
        }
        l46 l46Var = this.M;
        if (l46Var != null) {
            l46Var.postRunnable(new kb5(this, (byte) 27));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = fqd.A6;
            textView.setTextColor(fqd.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(fqd.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fr2.h(fqd.v0(null, fqd.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!this.R) {
            return null;
        }
        AnimatorSet duration = new AnimatorSet().setDuration(50L);
        duration.playTogether(ValueAnimator.ofFloat(new float[0]));
        return duration;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        wp7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, oo6.M0(2131747311, null), oo6.M0(2131747309, null), oo6.M0(2131747305, null), oo6.M0(2131747307, null), oo6.M0(2131747303, null)};
        this.K = new String[]{oo6.M0(2131747314, null), oo6.M0(2131747312, null), oo6.M0(2131747310, null), oo6.M0(2131747306, null), oo6.M0(2131747308, null), oo6.M0(2131747304, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        an.r(this.T);
        q28.e().n(this, q28.H4);
        q28.f(this.c).n(this, q28.K2);
        wp7.g1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        an.P3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = oo6.a0;
            ane aneVar = this.d;
            if (z) {
                aneVar.setCurrentItem(6);
                this.x = 6;
            } else {
                aneVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        an.i2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        t04 t04Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = fqd.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(fqd.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = fqd.q1(0.9f, getThemedColor(fqd.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(fqd.v0(null, fqd.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(fqd.v0(null, fqd.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(fqd.v0(null, fqd.Bi, false));
                    fqd.G1(this.n.getBackground(), fqd.v0(null, fqd.zi, false), true);
                }
                int v0 = fqd.v0(null, i, false);
                qi9 qi9Var = this.w;
                if (qi9Var != null && v0 != this.X) {
                    this.X = v0;
                    qi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                pz0 pz0Var = this.e;
                if (pz0Var != null) {
                    pz0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(fqd.v0(null, fqd.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(fqd.v0(null, fqd.A6, false));
                        }
                    }
                }
                if (this.M == null || this.S == fqd.v0(null, fqd.X5, false)) {
                    return;
                }
                an.r(t04Var);
                an.i3(t04Var, 100L);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}

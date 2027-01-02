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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qt5 extends e implements fq7 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public pt5 M;
    public long N;
    public boolean O;
    public jd6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final zq3 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public drf d;
    public zx0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public ey9 s;
    public n39 w;
    public int x;
    public boolean y;

    public qt5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = yhf.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new zq3(this, (byte) 21);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = b50.e(context, R.drawable.telegram_logo);
        this.I = e;
        final byte b = 0;
        e.setBounds(0, pm.M(8.666f), pm.M(115.0f), pm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131747280, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        p39 p39Var = new p39(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(p39Var, f2i.e(28, 28, 17));
        ey9 ey9Var = new ey9(this, context, frameLayout, (byte) 22);
        this.s = ey9Var;
        scrollView.addView(ey9Var, f2i.x(-1, -2, 51));
        n39 n39Var = new n39(R.raw.sun, pm.M(28.0f), pm.M(28.0f), true, null);
        this.w = n39Var;
        n39Var.h = true;
        n39Var.d0 = true;
        n39Var.j();
        this.w.L(eve.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(eve.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        p39Var.setContentDescription(md6.M0(eve.B0().o() ? 2131754746 : 2131754745, null));
        p39Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new sf3(this, p39Var, (byte) 29));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, f2i.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, f2i.e(jq7.d3, jq7.f2, 17));
        textureView.setSurfaceTextureListener(new ot5(this, b));
        drf drfVar = new drf(context);
        this.d = drfVar;
        drfVar.setAdapter(new uw(this, (byte) 2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, f2i.c(-1.0f, -1));
        this.d.b(new sw(this, (byte) 3));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        bai.b(w8Var, 0.02f, 1.2f);
        this.n.setText(md6.M0(2131744319, null));
        this.n.setGravity(17);
        this.n.setTypeface(pm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        this.s.addView(this.n, f2i.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: nt5
            public final /* synthetic */ qt5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                qt5 qt5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!qt5Var.H) {
                            qt5Var.H = true;
                            qt5Var.presentFragment(new pj6(), true);
                            qt5Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!qt5Var.H && qt5Var.P != null) {
                            qt5Var.H = true;
                            bf bfVar = new bf(3, null, view.getContext());
                            bfVar.m0 = false;
                            bfVar.r(1000L);
                            jq7.e().a(new qv0(qt5Var, bfVar, b4), jq7.G4);
                            md6.D0().d(qt5Var.P, true, false, qt5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        zx0 zx0Var = new zx0(context, this.d, 6);
        this.e = zx0Var;
        this.s.addView(zx0Var, f2i.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, f2i.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: nt5
            public final /* synthetic */ qt5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                qt5 qt5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!qt5Var.H) {
                            qt5Var.H = true;
                            qt5Var.presentFragment(new pj6(), true);
                            qt5Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!qt5Var.H && qt5Var.P != null) {
                            qt5Var.H = true;
                            bf bfVar = new bf(3, null, view.getContext());
                            bfVar.m0 = false;
                            bfVar.r(1000L);
                            jq7.e().a(new qv0(qt5Var, bfVar, b4), jq7.G4);
                            md6.D0().d(qt5Var.P, true, false, qt5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, f2i.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        jq7.e().b(this, jq7.H4);
        int i = this.c;
        jq7.f(i).b(this, jq7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        md6.D0().V0(i, true);
        e0();
        this.y = true;
        g0(false);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.H4 || i == jq7.K2) {
            e0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0() {
        String str;
        int i;
        jd6 jd6Var;
        int i2;
        jd6 jd6Var2;
        qt5 qt5Var;
        jd6 jd6Var3 = md6.D0().B;
        int i3 = this.c;
        String str2 = rd7.w1(i3).y3;
        if ((str2 == null || (str2.equals("en") && md6.D0().z.getLanguage() != null && !md6.D0().z.getLanguage().equals("en"))) && (str2 = md6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            jd6Var = jd6Var3;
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
            jd6Var2 = null;
            jd6 jd6Var4 = null;
            for (i2 = 0; i2 < md6.D0().J.size(); i2++) {
                jd6 jd6Var5 = (jd6) md6.D0().J.get(i2);
                if (jd6Var5.c.equals("en")) {
                    jd6Var2 = jd6Var5;
                }
                if (jd6Var5.c.replace("_", "-").equals(str2) || jd6Var5.c.equals(str3) || jd6Var5.c.equals(str)) {
                    jd6Var4 = jd6Var5;
                }
                if (jd6Var2 != null && jd6Var4 != null) {
                    jd6 jd6Var6 = jd6Var4;
                    if (jd6Var2 == null || jd6Var6 == null || jd6Var2 == jd6Var6) {
                        return;
                    }
                    l7e l7eVar = new l7e();
                    l7eVar.lang_pack = "android";
                    if (jd6Var6 != jd6Var) {
                        l7eVar.lang_code = jd6Var6.c();
                        qt5Var = this;
                        qt5Var.P = jd6Var6;
                    } else {
                        qt5Var = this;
                        l7eVar.lang_code = jd6Var2.c();
                        qt5Var.P = jd6Var2;
                    }
                    l7eVar.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(l7eVar, new fx3(qt5Var, str2, (byte) 13), 8);
                    return;
                }
            }
            jd6 jd6Var62 = jd6Var4;
            if (jd6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        jd6Var = jd6Var3;
        i = i3;
        str = null;
        jd6Var2 = null;
        jd6 jd6Var42 = null;
        while (i2 < md6.D0().J.size()) {
        }
        jd6 jd6Var622 = jd6Var42;
        if (jd6Var2 == null) {
        }
    }

    public final void g0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = eve.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(eve.yi)});
        this.I.setColorFilter(eve.q1(0.9f, getThemedColor(eve.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = eve.X5;
        view.setBackgroundColor(eve.v0(null, i2, false));
        this.f.setTextColor(eve.v0(null, eve.k6, false));
        this.n.setTextColor(eve.v0(null, eve.Bi, false));
        w8 w8Var = this.n;
        int M = pm.M(24.0f);
        int v0 = eve.v0(null, eve.zi, false);
        w8Var.setBackground(eve.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(eve.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = eve.v0(null, i2, false);
        if (!z) {
            Intro.a(eve.v0(null, i2, false));
            return;
        }
        pt5 pt5Var = this.M;
        if (pt5Var != null) {
            pt5Var.postRunnable(new c55(this, (byte) 25));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = eve.A6;
            textView.setTextColor(eve.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(eve.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return dbi.a(new p20(this, (byte) 8), eve.X5, eve.k6, eve.J9, eve.K9, eve.Bi, eve.A6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return im2.h(eve.v0(null, eve.X5, true)) > 0.699999988079071d;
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
        rd7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, md6.M0(2131747278, null), md6.M0(2131747276, null), md6.M0(2131747272, null), md6.M0(2131747274, null), md6.M0(2131747270, null)};
        this.K = new String[]{md6.M0(2131747281, null), md6.M0(2131747279, null), md6.M0(2131747277, null), md6.M0(2131747273, null), md6.M0(2131747275, null), md6.M0(2131747271, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        pm.r(this.T);
        jq7.e().n(this, jq7.H4);
        jq7.f(this.c).n(this, jq7.K2);
        rd7.g1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        pm.P3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = md6.a0;
            drf drfVar = this.d;
            if (z) {
                drfVar.setCurrentItem(6);
                this.x = 6;
            } else {
                drfVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        pm.i2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        zq3 zq3Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = eve.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(eve.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = eve.q1(0.9f, getThemedColor(eve.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(eve.v0(null, eve.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(eve.v0(null, eve.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(eve.v0(null, eve.Bi, false));
                    eve.G1(this.n.getBackground(), eve.v0(null, eve.zi, false), true);
                }
                int v0 = eve.v0(null, i, false);
                n39 n39Var = this.w;
                if (n39Var != null && v0 != this.X) {
                    this.X = v0;
                    n39Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                zx0 zx0Var = this.e;
                if (zx0Var != null) {
                    zx0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(eve.v0(null, eve.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(eve.v0(null, eve.A6, false));
                        }
                    }
                }
                if (this.M == null || this.S == eve.v0(null, eve.X5, false)) {
                    return;
                }
                pm.r(zq3Var);
                pm.i3(zq3Var, 100L);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}

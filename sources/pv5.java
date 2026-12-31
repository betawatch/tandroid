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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pv5 extends e implements ss7 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public ov5 M;
    public long N;
    public boolean O;
    public of6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final bt3 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public erf d;
    public ey0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public o2a s;
    public a79 w;
    public int x;
    public boolean y;

    public pv5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = zhf.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new bt3(this, (byte) 19);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = c50.e(context, R.drawable.telegram_logo);
        this.I = e;
        final byte b = 0;
        e.setBounds(0, pm.M(8.666f), pm.M(115.0f), pm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131747280, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        d79 d79Var = new d79(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(d79Var, g2i.e(28, 28, 17));
        o2a o2aVar = new o2a(this, context, frameLayout, (byte) 22);
        this.s = o2aVar;
        scrollView.addView(o2aVar, g2i.x(-1, -2, 51));
        a79 a79Var = new a79(R.raw.sun, pm.M(28.0f), pm.M(28.0f), true, null);
        this.w = a79Var;
        a79Var.h = true;
        a79Var.d0 = true;
        a79Var.j();
        this.w.L(ave.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(ave.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        d79Var.setContentDescription(rf6.M0(ave.B0().o() ? 2131754746 : 2131754745, null));
        d79Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new ug3(this, d79Var, (byte) 29));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, g2i.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, g2i.e(ws7.d3, ws7.f2, 17));
        textureView.setSurfaceTextureListener(new nv5(this, b));
        erf erfVar = new erf(context);
        this.d = erfVar;
        erfVar.setAdapter(new uw(this, (byte) 2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, g2i.c(-1.0f, -1));
        this.d.b(new sw(this, (byte) 3));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        u8i.b(w8Var, 0.02f, 1.2f);
        this.n.setText(rf6.M0(2131744329, null));
        this.n.setGravity(17);
        this.n.setTypeface(pm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        this.s.addView(this.n, g2i.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: mv5
            public final /* synthetic */ pv5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pv5 pv5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!pv5Var.H) {
                            pv5Var.H = true;
                            pv5Var.presentFragment(new tl6(), true);
                            pv5Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!pv5Var.H && pv5Var.P != null) {
                            pv5Var.H = true;
                            bf bfVar = new bf(3, null, view.getContext());
                            bfVar.m0 = false;
                            bfVar.r(1000L);
                            ws7.e().a(new uv0(pv5Var, bfVar, b4), ws7.G4);
                            rf6.D0().d(pv5Var.P, true, false, pv5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        ey0 ey0Var = new ey0(context, this.d, 6);
        this.e = ey0Var;
        this.s.addView(ey0Var, g2i.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, g2i.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: mv5
            public final /* synthetic */ pv5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                pv5 pv5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!pv5Var.H) {
                            pv5Var.H = true;
                            pv5Var.presentFragment(new tl6(), true);
                            pv5Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!pv5Var.H && pv5Var.P != null) {
                            pv5Var.H = true;
                            bf bfVar = new bf(3, null, view.getContext());
                            bfVar.m0 = false;
                            bfVar.r(1000L);
                            ws7.e().a(new uv0(pv5Var, bfVar, b4), ws7.G4);
                            rf6.D0().d(pv5Var.P, true, false, pv5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, g2i.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ws7.e().b(this, ws7.H4);
        int i = this.c;
        ws7.f(i).b(this, ws7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        rf6.D0().V0(i, true);
        e0();
        this.y = true;
        f0(false);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.H4 || i == ws7.K2) {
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
        of6 of6Var;
        int i2;
        of6 of6Var2;
        pv5 pv5Var;
        of6 of6Var3 = rf6.D0().B;
        int i3 = this.c;
        String str2 = gg7.w1(i3).y3;
        if ((str2 == null || (str2.equals("en") && rf6.D0().z.getLanguage() != null && !rf6.D0().z.getLanguage().equals("en"))) && (str2 = rf6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            of6Var = of6Var3;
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
            of6Var2 = null;
            of6 of6Var4 = null;
            for (i2 = 0; i2 < rf6.D0().J.size(); i2++) {
                of6 of6Var5 = (of6) rf6.D0().J.get(i2);
                if (of6Var5.c.equals("en")) {
                    of6Var2 = of6Var5;
                }
                if (of6Var5.c.replace("_", "-").equals(str2) || of6Var5.c.equals(str3) || of6Var5.c.equals(str)) {
                    of6Var4 = of6Var5;
                }
                if (of6Var2 != null && of6Var4 != null) {
                    of6 of6Var6 = of6Var4;
                    if (of6Var2 == null || of6Var6 == null || of6Var2 == of6Var6) {
                        return;
                    }
                    g7e g7eVar = new g7e();
                    g7eVar.lang_pack = "android";
                    if (of6Var6 != of6Var) {
                        g7eVar.lang_code = of6Var6.c();
                        pv5Var = this;
                        pv5Var.P = of6Var6;
                    } else {
                        pv5Var = this;
                        g7eVar.lang_code = of6Var2.c();
                        pv5Var.P = of6Var2;
                    }
                    g7eVar.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(g7eVar, new sy3(pv5Var, str2, (byte) 13), 8);
                    return;
                }
            }
            of6 of6Var62 = of6Var4;
            if (of6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        of6Var = of6Var3;
        i = i3;
        str = null;
        of6Var2 = null;
        of6 of6Var42 = null;
        while (i2 < rf6.D0().J.size()) {
        }
        of6 of6Var622 = of6Var42;
        if (of6Var2 == null) {
        }
    }

    public final void f0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = ave.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(ave.yi)});
        this.I.setColorFilter(ave.q1(0.9f, getThemedColor(ave.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = ave.X5;
        view.setBackgroundColor(ave.v0(null, i2, false));
        this.f.setTextColor(ave.v0(null, ave.k6, false));
        this.n.setTextColor(ave.v0(null, ave.Bi, false));
        w8 w8Var = this.n;
        int M = pm.M(24.0f);
        int v0 = ave.v0(null, ave.zi, false);
        w8Var.setBackground(ave.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(ave.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = ave.v0(null, i2, false);
        if (!z) {
            Intro.a(ave.v0(null, i2, false));
            return;
        }
        ov5 ov5Var = this.M;
        if (ov5Var != null) {
            ov5Var.postRunnable(new u65(this, (byte) 26));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = ave.A6;
            textView.setTextColor(ave.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(ave.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 8), ave.X5, ave.k6, ave.J9, ave.K9, ave.Bi, ave.A6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return en2.h(ave.v0(null, ave.X5, true)) > 0.699999988079071d;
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
        gg7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, rf6.M0(2131747278, null), rf6.M0(2131747276, null), rf6.M0(2131747272, null), rf6.M0(2131747274, null), rf6.M0(2131747270, null)};
        this.K = new String[]{rf6.M0(2131747281, null), rf6.M0(2131747279, null), rf6.M0(2131747277, null), rf6.M0(2131747273, null), rf6.M0(2131747275, null), rf6.M0(2131747271, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        pm.r(this.T);
        ws7.e().n(this, ws7.H4);
        ws7.f(this.c).n(this, ws7.K2);
        gg7.g1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = rf6.a0;
            erf erfVar = this.d;
            if (z) {
                erfVar.setCurrentItem(6);
                this.x = 6;
            } else {
                erfVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        pm.i2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        bt3 bt3Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = ave.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(ave.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = ave.q1(0.9f, getThemedColor(ave.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(ave.v0(null, ave.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(ave.v0(null, ave.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(ave.v0(null, ave.Bi, false));
                    ave.G1(this.n.getBackground(), ave.v0(null, ave.zi, false), true);
                }
                int v0 = ave.v0(null, i, false);
                a79 a79Var = this.w;
                if (a79Var != null && v0 != this.X) {
                    this.X = v0;
                    a79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ey0 ey0Var = this.e;
                if (ey0Var != null) {
                    ey0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(ave.v0(null, ave.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(ave.v0(null, ave.A6, false));
                        }
                    }
                }
                if (this.M == null || this.S == ave.v0(null, ave.X5, false)) {
                    return;
                }
                pm.r(bt3Var);
                pm.i3(bt3Var, 100L);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}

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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bz5 extends e implements ax7 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public az5 M;
    public long N;
    public boolean O;
    public cj6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final ru3 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public ajf d;
    public py0 e;
    public TextView f;
    public GradientDrawable h;
    public u8 n;
    public FrameLayout r;
    public p8a s;
    public ic9 w;
    public int x;
    public boolean y;

    public bz5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = t9f.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new ru3(this, (byte) 19);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = h50.e(context, R.drawable.telegram_logo);
        this.I = e;
        final byte b = 0;
        e.setBounds(0, nm.M(8.666f), nm.M(115.0f), nm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131747280, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        lc9 lc9Var = new lc9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(lc9Var, euh.e(28, 28, 17));
        p8a p8aVar = new p8a(this, context, frameLayout, (byte) 22);
        this.s = p8aVar;
        scrollView.addView(p8aVar, euh.x(-1, -2, 51));
        ic9 ic9Var = new ic9(R.raw.sun, nm.M(28.0f), nm.M(28.0f), true, null);
        this.w = ic9Var;
        ic9Var.h = true;
        ic9Var.d0 = true;
        ic9Var.j();
        this.w.L(yle.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(yle.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        lc9Var.setContentDescription(fj6.M0(yle.B0().o() ? 2131754746 : 2131754745, null));
        lc9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new wy5(this, lc9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, euh.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, euh.e(ex7.d3, ex7.f2, 17));
        textureView.setSurfaceTextureListener(new zy5(this, b));
        ajf ajfVar = new ajf(context);
        this.d = ajfVar;
        ajfVar.setAdapter(new ci5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, euh.c(-1.0f, -1));
        this.d.b(new uw(this, (byte) 3));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        u8 u8Var = new u8(this, context);
        this.n = u8Var;
        u0i.b(u8Var, 0.02f, 1.2f);
        this.n.setText(fj6.M0(2131744331, null));
        this.n.setGravity(17);
        this.n.setTypeface(nm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        this.s.addView(this.n, euh.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: xy5
            public final /* synthetic */ bz5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                bz5 bz5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!bz5Var.H) {
                            bz5Var.H = true;
                            bz5Var.presentFragment(new kp6(), true);
                            bz5Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!bz5Var.H && bz5Var.P != null) {
                            bz5Var.H = true;
                            ze zeVar = new ze(3, null, view.getContext());
                            zeVar.m0 = false;
                            zeVar.r(1000L);
                            ex7.e().a(new fw0(bz5Var, zeVar, b4), ex7.G4);
                            fj6.D0().d(bz5Var.P, true, false, bz5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        py0 py0Var = new py0(context, this.d, 6);
        this.e = py0Var;
        this.s.addView(py0Var, euh.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, euh.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: xy5
            public final /* synthetic */ bz5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                bz5 bz5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!bz5Var.H) {
                            bz5Var.H = true;
                            bz5Var.presentFragment(new kp6(), true);
                            bz5Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!bz5Var.H && bz5Var.P != null) {
                            bz5Var.H = true;
                            ze zeVar = new ze(3, null, view.getContext());
                            zeVar.m0 = false;
                            zeVar.r(1000L);
                            ex7.e().a(new fw0(bz5Var, zeVar, b4), ex7.G4);
                            fj6.D0().d(bz5Var.P, true, false, bz5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, euh.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ex7.e().b(this, ex7.H4);
        int i = this.c;
        ex7.f(i).b(this, ex7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        fj6.D0().V0(i, true);
        h0();
        this.y = true;
        i0(false);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.H4 || i == ex7.K2) {
            h0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 8), yle.X5, yle.k6, yle.J9, yle.K9, yle.Bi, yle.A6);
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
        cj6 cj6Var;
        int i2;
        cj6 cj6Var2;
        bz5 bz5Var;
        cj6 cj6Var3 = fj6.D0().B;
        int i3 = this.c;
        String str2 = mk7.w1(i3).y3;
        if ((str2 == null || (str2.equals("en") && fj6.D0().z.getLanguage() != null && !fj6.D0().z.getLanguage().equals("en"))) && (str2 = fj6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            cj6Var = cj6Var3;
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
            cj6Var2 = null;
            cj6 cj6Var4 = null;
            for (i2 = 0; i2 < fj6.D0().J.size(); i2++) {
                cj6 cj6Var5 = (cj6) fj6.D0().J.get(i2);
                if (cj6Var5.c.equals("en")) {
                    cj6Var2 = cj6Var5;
                }
                if (cj6Var5.c.replace("_", "-").equals(str2) || cj6Var5.c.equals(str3) || cj6Var5.c.equals(str)) {
                    cj6Var4 = cj6Var5;
                }
                if (cj6Var2 != null && cj6Var4 != null) {
                    cj6 cj6Var6 = cj6Var4;
                    if (cj6Var2 == null || cj6Var6 == null || cj6Var2 == cj6Var6) {
                        return;
                    }
                    fyd fydVar = new fyd();
                    fydVar.lang_pack = "android";
                    if (cj6Var6 != cj6Var) {
                        fydVar.lang_code = cj6Var6.c();
                        bz5Var = this;
                        bz5Var.P = cj6Var6;
                    } else {
                        bz5Var = this;
                        fydVar.lang_code = cj6Var2.c();
                        bz5Var.P = cj6Var2;
                    }
                    fydVar.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(fydVar, new j04(bz5Var, str2, (byte) 13), 8);
                    return;
                }
            }
            cj6 cj6Var62 = cj6Var4;
            if (cj6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        cj6Var = cj6Var3;
        i = i3;
        str = null;
        cj6Var2 = null;
        cj6 cj6Var42 = null;
        while (i2 < fj6.D0().J.size()) {
        }
        cj6 cj6Var622 = cj6Var42;
        if (cj6Var2 == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    public final void i0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = yle.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(yle.yi)});
        this.I.setColorFilter(yle.q1(0.9f, getThemedColor(yle.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = yle.X5;
        view.setBackgroundColor(yle.v0(null, i2, false));
        this.f.setTextColor(yle.v0(null, yle.k6, false));
        this.n.setTextColor(yle.v0(null, yle.Bi, false));
        u8 u8Var = this.n;
        int M = nm.M(24.0f);
        int v0 = yle.v0(null, yle.zi, false);
        u8Var.setBackground(yle.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(yle.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = yle.v0(null, i2, false);
        if (!z) {
            Intro.a(yle.v0(null, i2, false));
            return;
        }
        az5 az5Var = this.M;
        if (az5Var != null) {
            az5Var.postRunnable(new s45(this, (byte) 29));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = yle.A6;
            textView.setTextColor(yle.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(yle.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return so2.h(yle.v0(null, yle.X5, true)) > 0.699999988079071d;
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
        mk7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, fj6.M0(2131747278, null), fj6.M0(2131747276, null), fj6.M0(2131747272, null), fj6.M0(2131747274, null), fj6.M0(2131747270, null)};
        this.K = new String[]{fj6.M0(2131747281, null), fj6.M0(2131747279, null), fj6.M0(2131747277, null), fj6.M0(2131747273, null), fj6.M0(2131747275, null), fj6.M0(2131747271, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        nm.r(this.T);
        ex7.e().n(this, ex7.H4);
        ex7.f(this.c).n(this, ex7.K2);
        mk7.g1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nm.P3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = fj6.a0;
            ajf ajfVar = this.d;
            if (z) {
                ajfVar.setCurrentItem(6);
                this.x = 6;
            } else {
                ajfVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        nm.i2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ru3 ru3Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = yle.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(yle.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = yle.q1(0.9f, getThemedColor(yle.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(yle.v0(null, yle.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(yle.v0(null, yle.k6, false));
                }
                u8 u8Var = this.n;
                if (u8Var != null) {
                    u8Var.setTextColor(yle.v0(null, yle.Bi, false));
                    yle.G1(this.n.getBackground(), yle.v0(null, yle.zi, false), true);
                }
                int v0 = yle.v0(null, i, false);
                ic9 ic9Var = this.w;
                if (ic9Var != null && v0 != this.X) {
                    this.X = v0;
                    ic9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                py0 py0Var = this.e;
                if (py0Var != null) {
                    py0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(yle.v0(null, yle.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(yle.v0(null, yle.A6, false));
                        }
                    }
                }
                if (this.M == null || this.S == yle.v0(null, yle.X5, false)) {
                    return;
                }
                nm.r(ru3Var);
                nm.i3(ru3Var, 100L);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}

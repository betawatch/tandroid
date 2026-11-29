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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tt5 extends e implements kp7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public st5 J;
    public long K;
    public boolean L;
    public ld6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final e14 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public hlc d;
    public yx0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public su s;
    public q49 w;
    public int x;
    public boolean y;

    public tt5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = aec.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new e14(this, (byte) 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z() {
        String str;
        int i;
        ld6 ld6Var;
        int i2;
        ld6 ld6Var2;
        tt5 tt5Var;
        ld6 ld6Var3 = nd6.D0().B;
        int i3 = this.c;
        String str2 = ye7.t1(i3).t3;
        if ((str2 == null || (str2.equals("en") && nd6.D0().z.getLanguage() != null && !nd6.D0().z.getLanguage().equals("en"))) && (str2 = nd6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            ld6Var = ld6Var3;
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
            ld6Var2 = null;
            ld6 ld6Var4 = null;
            for (i2 = 0; i2 < nd6.D0().J.size(); i2++) {
                ld6 ld6Var5 = (ld6) nd6.D0().J.get(i2);
                if (ld6Var5.c.equals("en")) {
                    ld6Var2 = ld6Var5;
                }
                if (ld6Var5.c.replace("_", "-").equals(str2) || ld6Var5.c.equals(str3) || ld6Var5.c.equals(str)) {
                    ld6Var4 = ld6Var5;
                }
                if (ld6Var2 != null && ld6Var4 != null) {
                    ld6 ld6Var6 = ld6Var4;
                    if (ld6Var2 == null || ld6Var6 == null || ld6Var2 == ld6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (ld6Var6 != ld6Var) {
                        tL_langpack_getStrings.lang_code = ld6Var6.c();
                        tt5Var = this;
                        tt5Var.M = ld6Var6;
                    } else {
                        tt5Var = this;
                        tL_langpack_getStrings.lang_code = ld6Var2.c();
                        tt5Var.M = ld6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new sx3(tt5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            ld6 ld6Var62 = ld6Var4;
            if (ld6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        ld6Var = ld6Var3;
        i = i3;
        str = null;
        ld6Var2 = null;
        ld6 ld6Var42 = null;
        while (i2 < nd6.D0().J.size()) {
        }
        ld6 ld6Var622 = ld6Var42;
        if (ld6Var2 == null) {
        }
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = brb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(brb.Gi)});
        this.F.setColorFilter(brb.p1(0.9f, getThemedColor(brb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = brb.d6;
        view.setBackgroundColor(brb.w0(null, i2, false));
        this.f.setTextColor(brb.w0(null, brb.q6, false));
        this.n.setTextColor(brb.w0(null, brb.Ji, false));
        t8 t8Var = this.n;
        int L = hm.L(24.0f);
        int w0 = brb.w0(null, brb.Hi, false);
        t8Var.setBackground(brb.i0(L, L, L, L, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(brb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = brb.w0(null, i2, false);
        if (!z) {
            Intro.a(brb.w0(null, i2, false));
            return;
        }
        st5 st5Var = this.J;
        if (st5Var != null) {
            st5Var.postRunnable(new na5(this, (byte) 18));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = brb.G6;
            textView.setTextColor(brb.w0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(brb.w0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = b10.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, hm.L(8.666f), hm.L(115.0f), hm.L(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131747443, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        t49 t49Var = new t49(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(t49Var, dve.e(28, 28, 17));
        su suVar = new su(this, context, frameLayout, (byte) 19);
        this.s = suVar;
        scrollView.addView(suVar, dve.x(-1, -2, 51));
        q49 q49Var = new q49(R.raw.sun, hm.L(28.0f), hm.L(28.0f), true, null);
        this.w = q49Var;
        q49Var.h = true;
        q49Var.a0 = true;
        q49Var.j();
        this.w.K(brb.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.I(brb.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        t49Var.setContentDescription(nd6.M0(brb.B0().o() ? 2131754746 : 2131754745, null));
        t49Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new sf3(this, t49Var, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, dve.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, dve.e(op7.d3, op7.f2, 17));
        textureView.setSurfaceTextureListener(new rt5(this, b));
        hlc hlcVar = new hlc(context);
        this.d = hlcVar;
        hlcVar.setAdapter(new ad5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, dve.c(-1.0f, -1));
        this.d.b(new lw(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        s1f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(nd6.M0(2131744536, null));
        this.n.setGravity(17);
        this.n.setTypeface(hm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        this.s.addView(this.n, dve.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: qt5
            public final /* synthetic */ tt5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                tt5 tt5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!tt5Var.E) {
                            tt5Var.E = true;
                            tt5Var.presentFragment(new rj6(), true);
                            tt5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!tt5Var.E && tt5Var.M != null) {
                            tt5Var.E = true;
                            ie ieVar = new ie(3, null, view.getContext());
                            ieVar.j0 = false;
                            ieVar.q(1000L);
                            op7.e().a(new ov0(tt5Var, ieVar, b4), op7.A4);
                            nd6.D0().d(tt5Var.M, true, false, tt5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        yx0 yx0Var = new yx0(context, this.d, 6);
        this.e = yx0Var;
        this.s.addView(yx0Var, dve.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, dve.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: qt5
            public final /* synthetic */ tt5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                tt5 tt5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!tt5Var.E) {
                            tt5Var.E = true;
                            tt5Var.presentFragment(new rj6(), true);
                            tt5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!tt5Var.E && tt5Var.M != null) {
                            tt5Var.E = true;
                            ie ieVar = new ie(3, null, view.getContext());
                            ieVar.j0 = false;
                            ieVar.q(1000L);
                            op7.e().a(new ov0(tt5Var, ieVar, b4), op7.A4);
                            nd6.D0().d(tt5Var.M, true, false, tt5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, dve.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        op7.e().b(this, op7.B4);
        int i = this.c;
        op7.f(i).b(this, op7.I2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        nd6.D0().V0(i, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.B4 || i == op7.I2) {
            Z();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return j2f.a(new t10(this, (byte) 8), brb.d6, brb.q6, brb.P9, brb.Q9, brb.Ji, brb.G6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return co2.h(brb.w0(null, brb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!this.O) {
            return null;
        }
        AnimatorSet duration = new AnimatorSet().setDuration(50L);
        duration.playTogether(ValueAnimator.ofFloat(new float[0]));
        return duration;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ye7.f1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, nd6.M0(2131747441, null), nd6.M0(2131747439, null), nd6.M0(2131747435, null), nd6.M0(2131747437, null), nd6.M0(2131747433, null)};
        this.H = new String[]{nd6.M0(2131747444, null), nd6.M0(2131747442, null), nd6.M0(2131747440, null), nd6.M0(2131747436, null), nd6.M0(2131747438, null), nd6.M0(2131747434, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        hm.r(this.Q);
        op7.e().n(this, op7.B4);
        op7.f(this.c).n(this, op7.I2);
        ye7.f1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hm.K3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = nd6.a0;
            hlc hlcVar = this.d;
            if (z) {
                hlcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                hlcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        hm.e2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        e14 e14Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = brb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(brb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = brb.p1(0.9f, getThemedColor(brb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(brb.w0(null, brb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(brb.w0(null, brb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(brb.w0(null, brb.Ji, false));
                    brb.F1(this.n.getBackground(), brb.w0(null, brb.Hi, false), true);
                }
                int w0 = brb.w0(null, i, false);
                q49 q49Var = this.w;
                if (q49Var != null && w0 != this.U) {
                    this.U = w0;
                    q49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                yx0 yx0Var = this.e;
                if (yx0Var != null) {
                    yx0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(brb.w0(null, brb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(brb.w0(null, brb.G6, false));
                        }
                    }
                }
                if (this.J == null || this.P == brb.w0(null, brb.d6, false)) {
                    return;
                }
                hm.r(e14Var);
                hm.d3(e14Var, 100L);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}

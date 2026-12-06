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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hw5 extends e implements ut7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public gw5 J;
    public long K;
    public boolean L;
    public cg6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final lw3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public cqc d;
    public cy0 e;
    public TextView f;
    public GradientDrawable h;
    public v8 n;
    public FrameLayout r;
    public ku s;
    public d99 w;
    public int x;
    public boolean y;

    public hw5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = uic.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new lw3(this, (byte) 16);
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
        cg6 cg6Var;
        int i2;
        cg6 cg6Var2;
        hw5 hw5Var;
        cg6 cg6Var3 = fg6.D0().B;
        int i3 = this.c;
        String str2 = qh7.s1(i3).v3;
        if ((str2 == null || (str2.equals("en") && fg6.D0().z.getLanguage() != null && !fg6.D0().z.getLanguage().equals("en"))) && (str2 = fg6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            cg6Var = cg6Var3;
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
            cg6Var2 = null;
            cg6 cg6Var4 = null;
            for (i2 = 0; i2 < fg6.D0().J.size(); i2++) {
                cg6 cg6Var5 = (cg6) fg6.D0().J.get(i2);
                if (cg6Var5.c.equals("en")) {
                    cg6Var2 = cg6Var5;
                }
                if (cg6Var5.c.replace("_", "-").equals(str2) || cg6Var5.c.equals(str3) || cg6Var5.c.equals(str)) {
                    cg6Var4 = cg6Var5;
                }
                if (cg6Var2 != null && cg6Var4 != null) {
                    cg6 cg6Var6 = cg6Var4;
                    if (cg6Var2 == null || cg6Var6 == null || cg6Var2 == cg6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (cg6Var6 != cg6Var) {
                        tL_langpack_getStrings.lang_code = cg6Var6.c();
                        hw5Var = this;
                        hw5Var.M = cg6Var6;
                    } else {
                        hw5Var = this;
                        tL_langpack_getStrings.lang_code = cg6Var2.c();
                        hw5Var.M = cg6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new vy3(hw5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            cg6 cg6Var62 = cg6Var4;
            if (cg6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        cg6Var = cg6Var3;
        i = i3;
        str = null;
        cg6Var2 = null;
        cg6 cg6Var42 = null;
        while (i2 < fg6.D0().J.size()) {
        }
        cg6 cg6Var622 = cg6Var42;
        if (cg6Var2 == null) {
        }
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = svb.Di;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(svb.Ei)});
        this.F.setColorFilter(svb.r1(0.9f, getThemedColor(svb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = svb.d6;
        view.setBackgroundColor(svb.x0(null, i2, false));
        this.f.setTextColor(svb.x0(null, svb.q6, false));
        this.n.setTextColor(svb.x0(null, svb.Hi, false));
        v8 v8Var = this.n;
        int M = ul.M(24.0f);
        int x0 = svb.x0(null, svb.Fi, false);
        v8Var.setBackground(svb.i0(M, M, M, M, 0, x0, x0));
        this.w.setColorFilter(new PorterDuffColorFilter(svb.x0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = svb.x0(null, i2, false);
        if (!z) {
            Intro.a(svb.x0(null, i2, false));
            return;
        }
        gw5 gw5Var = this.J;
        if (gw5Var != null) {
            gw5Var.postRunnable(new dd5(this, (byte) 18));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = svb.G6;
            textView.setTextColor(svb.x0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(svb.x0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = f10.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, ul.M(8.666f), ul.M(115.0f), ul.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131747423, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        g99 g99Var = new g99(context);
        FrameLayout frameLayout = new FrameLayout(context);
        byte b3 = 28;
        frameLayout.addView(g99Var, n0f.e(28, 28, 17));
        ku kuVar = new ku(this, context, frameLayout, (byte) 19);
        this.s = kuVar;
        scrollView.addView(kuVar, n0f.x(-1, -2, 51));
        d99 d99Var = new d99(R.raw.sun, ul.M(28.0f), ul.M(28.0f), true, null);
        this.w = d99Var;
        d99Var.h = true;
        d99Var.a0 = true;
        d99Var.j();
        this.w.L(svb.C0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(svb.C0().o() ? this.w.e[0] - 1 : 0, false, false);
        g99Var.setContentDescription(fg6.M0(svb.C0().o() ? 2131754746 : 2131754745, null));
        g99Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new og3(this, g99Var, b3));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, n0f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, n0f.e(yt7.d3, yt7.f2, 17));
        textureView.setSurfaceTextureListener(new fw5(this, b));
        cqc cqcVar = new cqc(context);
        this.d = cqcVar;
        cqcVar.setAdapter(new pf5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, n0f.c(-1.0f, -1));
        this.d.b(new dw(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        v8 v8Var = new v8(this, context);
        this.n = v8Var;
        b7f.b(v8Var, 0.02f, 1.2f);
        this.n.setText(fg6.M0(2131744510, null));
        this.n.setGravity(17);
        this.n.setTypeface(ul.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        this.s.addView(this.n, n0f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: ew5
            public final /* synthetic */ hw5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                hw5 hw5Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        if (!hw5Var.E) {
                            hw5Var.E = true;
                            hw5Var.presentFragment(new im6(), true);
                            hw5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!hw5Var.E && hw5Var.M != null) {
                            hw5Var.E = true;
                            wd wdVar = new wd(3, null, view.getContext());
                            wdVar.j0 = false;
                            wdVar.t(1000L);
                            yt7.e().a(new sv0(hw5Var, wdVar, b5), yt7.C4);
                            fg6.D0().d(hw5Var.M, true, false, hw5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        cy0 cy0Var = new cy0(context, this.d, 6);
        this.e = cy0Var;
        this.s.addView(cy0Var, n0f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, n0f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: ew5
            public final /* synthetic */ hw5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                hw5 hw5Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        if (!hw5Var.E) {
                            hw5Var.E = true;
                            hw5Var.presentFragment(new im6(), true);
                            hw5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!hw5Var.E && hw5Var.M != null) {
                            hw5Var.E = true;
                            wd wdVar = new wd(3, null, view.getContext());
                            wdVar.j0 = false;
                            wdVar.t(1000L);
                            yt7.e().a(new sv0(hw5Var, wdVar, b5), yt7.C4);
                            fg6.D0().d(hw5Var.M, true, false, hw5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, n0f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        yt7.e().b(this, yt7.D4);
        int i = this.c;
        yt7.f(i).b(this, yt7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        fg6.D0().V0(i, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.D4 || i == yt7.K2) {
            Z();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return r7f.a(new x10(this, (byte) 8), svb.d6, svb.q6, svb.P9, svb.Q9, svb.Hi, svb.G6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return qo2.h(svb.x0(null, svb.d6, true)) > 0.699999988079071d;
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
        qh7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, fg6.M0(2131747421, null), fg6.M0(2131747419, null), fg6.M0(2131747415, null), fg6.M0(2131747417, null), fg6.M0(2131747413, null)};
        this.H = new String[]{fg6.M0(2131747424, null), fg6.M0(2131747422, null), fg6.M0(2131747420, null), fg6.M0(2131747416, null), fg6.M0(2131747418, null), fg6.M0(2131747414, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        ul.r(this.Q);
        yt7.e().n(this, yt7.D4);
        yt7.f(this.c).n(this, yt7.K2);
        qh7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ul.M3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = fg6.a0;
            cqc cqcVar = this.d;
            if (z) {
                cqcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                cqcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        ul.g2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        lw3 lw3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = svb.Di;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(svb.Ei);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int r1 = svb.r1(0.9f, getThemedColor(svb.A8));
                Drawable drawable = this.F;
                if (drawable != null && r1 != this.T) {
                    this.T = r1;
                    drawable.setColorFilter(r1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(svb.x0(null, svb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(svb.x0(null, svb.q6, false));
                }
                v8 v8Var = this.n;
                if (v8Var != null) {
                    v8Var.setTextColor(svb.x0(null, svb.Hi, false));
                    svb.H1(this.n.getBackground(), svb.x0(null, svb.Fi, false), true);
                }
                int x0 = svb.x0(null, i, false);
                d99 d99Var = this.w;
                if (d99Var != null && x0 != this.U) {
                    this.U = x0;
                    d99Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
                }
                cy0 cy0Var = this.e;
                if (cy0Var != null) {
                    cy0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(svb.x0(null, svb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(svb.x0(null, svb.G6, false));
                        }
                    }
                }
                if (this.J == null || this.P == svb.x0(null, svb.d6, false)) {
                    return;
                }
                ul.r(lw3Var);
                ul.f3(lw3Var, 100L);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}

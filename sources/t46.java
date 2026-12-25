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
import org.telegram.tlgen.TLMethod_langpack_getStrings;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t46 extends e implements r28 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public s46 M;
    public long N;
    public boolean O;
    public ro6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final x04 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public y3d d;
    public tz0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public xfa s;
    public vi9 w;
    public int x;
    public boolean y;

    public t46() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = yuc.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new x04(this, (byte) 16);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = y50.e(context, R.drawable.telegram_logo);
        this.I = e;
        final byte b = 0;
        e.setBounds(0, cn.M(8.666f), cn.M(115.0f), cn.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131747313, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        yi9 yi9Var = new yi9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(yi9Var, eff.e(28, 28, 17));
        xfa xfaVar = new xfa(this, context, frameLayout, (byte) 20);
        this.s = xfaVar;
        scrollView.addView(xfaVar, eff.x(-1, -2, 51));
        vi9 vi9Var = new vi9(R.raw.sun, cn.M(28.0f), cn.M(28.0f), true, null);
        this.w = vi9Var;
        vi9Var.h = true;
        vi9Var.d0 = true;
        vi9Var.j();
        this.w.L(d7c.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(d7c.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        yi9Var.setContentDescription(uo6.M0(d7c.B0().o() ? 2131754746 : 2131754745, null));
        yi9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new o46(this, yi9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, eff.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, eff.e(v28.d3, v28.f2, 17));
        textureView.setSurfaceTextureListener(new r46(this, b));
        y3d y3dVar = new y3d(context);
        this.d = y3dVar;
        y3dVar.setAdapter(new pn5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, eff.c(-1.0f, -1));
        this.d.b(new kx(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        slf.b(w8Var, 0.02f, 1.2f);
        this.n.setText(uo6.M0(2131744364, null));
        this.n.setGravity(17);
        this.n.setTypeface(cn.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        this.s.addView(this.n, eff.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: p46
            public final /* synthetic */ t46 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                t46 t46Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!t46Var.H) {
                            t46Var.H = true;
                            t46Var.presentFragment(new bv6(), true);
                            t46Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!t46Var.H && t46Var.P != null) {
                            t46Var.H = true;
                            ef efVar = new ef(3, null, view.getContext());
                            efVar.m0 = false;
                            efVar.r(1000L);
                            v28.e().a(new jx0(t46Var, efVar, b4), v28.G4);
                            uo6.D0().d(t46Var.P, true, false, t46Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        tz0 tz0Var = new tz0(context, this.d, 6);
        this.e = tz0Var;
        this.s.addView(tz0Var, eff.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, eff.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: p46
            public final /* synthetic */ t46 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                t46 t46Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!t46Var.H) {
                            t46Var.H = true;
                            t46Var.presentFragment(new bv6(), true);
                            t46Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!t46Var.H && t46Var.P != null) {
                            t46Var.H = true;
                            ef efVar = new ef(3, null, view.getContext());
                            efVar.m0 = false;
                            efVar.r(1000L);
                            v28.e().a(new jx0(t46Var, efVar, b4), v28.G4);
                            uo6.D0().d(t46Var.P, true, false, t46Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, eff.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        v28.e().b(this, v28.H4);
        int i = this.c;
        v28.f(i).b(this, v28.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        uo6.D0().V0(i, true);
        g0();
        this.y = true;
        h0(false);
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.H4 || i == v28.K2) {
            g0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0() {
        String str;
        int i;
        ro6 ro6Var;
        int i2;
        ro6 ro6Var2;
        t46 t46Var;
        ro6 ro6Var3 = uo6.D0().B;
        int i3 = this.c;
        String str2 = cq7.w1(i3).y3;
        if ((str2 == null || (str2.equals("en") && uo6.D0().z.getLanguage() != null && !uo6.D0().z.getLanguage().equals("en"))) && (str2 = uo6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            ro6Var = ro6Var3;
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
            ro6Var2 = null;
            ro6 ro6Var4 = null;
            for (i2 = 0; i2 < uo6.D0().J.size(); i2++) {
                ro6 ro6Var5 = (ro6) uo6.D0().J.get(i2);
                if (ro6Var5.c.equals("en")) {
                    ro6Var2 = ro6Var5;
                }
                if (ro6Var5.c.replace("_", "-").equals(str2) || ro6Var5.c.equals(str3) || ro6Var5.c.equals(str)) {
                    ro6Var4 = ro6Var5;
                }
                if (ro6Var2 != null && ro6Var4 != null) {
                    ro6 ro6Var6 = ro6Var4;
                    if (ro6Var2 == null || ro6Var6 == null || ro6Var2 == ro6Var6) {
                        return;
                    }
                    TLMethod_langpack_getStrings tLMethod_langpack_getStrings = new TLMethod_langpack_getStrings();
                    tLMethod_langpack_getStrings.lang_pack = "android";
                    if (ro6Var6 != ro6Var) {
                        tLMethod_langpack_getStrings.lang_code = ro6Var6.c();
                        t46Var = this;
                        t46Var.P = ro6Var6;
                    } else {
                        t46Var = this;
                        tLMethod_langpack_getStrings.lang_code = ro6Var2.c();
                        t46Var.P = ro6Var2;
                    }
                    tLMethod_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_langpack_getStrings, new o34(t46Var, str2, (byte) 13), 8);
                    return;
                }
            }
            ro6 ro6Var62 = ro6Var4;
            if (ro6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        ro6Var = ro6Var3;
        i = i3;
        str = null;
        ro6Var2 = null;
        ro6 ro6Var42 = null;
        while (i2 < uo6.D0().J.size()) {
        }
        ro6 ro6Var622 = ro6Var42;
        if (ro6Var2 == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return jmf.a(new m30(this, (byte) 8), d7c.X5, d7c.k6, d7c.J9, d7c.K9, d7c.Bi, d7c.A6);
    }

    public final void h0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = d7c.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(d7c.yi)});
        this.I.setColorFilter(d7c.q1(0.9f, getThemedColor(d7c.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = d7c.X5;
        view.setBackgroundColor(d7c.v0(null, i2, false));
        this.f.setTextColor(d7c.v0(null, d7c.k6, false));
        this.n.setTextColor(d7c.v0(null, d7c.Bi, false));
        w8 w8Var = this.n;
        int M = cn.M(24.0f);
        int v0 = d7c.v0(null, d7c.zi, false);
        w8Var.setBackground(d7c.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = d7c.v0(null, i2, false);
        if (!z) {
            Intro.a(d7c.v0(null, i2, false));
            return;
        }
        s46 s46Var = this.M;
        if (s46Var != null) {
            s46Var.postRunnable(new w85(this, (byte) 29));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = d7c.A6;
            textView.setTextColor(d7c.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(d7c.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mr2.h(d7c.v0(null, d7c.X5, true)) > 0.699999988079071d;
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
        cq7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, uo6.M0(2131747311, null), uo6.M0(2131747309, null), uo6.M0(2131747305, null), uo6.M0(2131747307, null), uo6.M0(2131747303, null)};
        this.K = new String[]{uo6.M0(2131747314, null), uo6.M0(2131747312, null), uo6.M0(2131747310, null), uo6.M0(2131747306, null), uo6.M0(2131747308, null), uo6.M0(2131747304, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        cn.r(this.T);
        v28.e().n(this, v28.H4);
        v28.f(this.c).n(this, v28.K2);
        cq7.g1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cn.O3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = uo6.a0;
            y3d y3dVar = this.d;
            if (z) {
                y3dVar.setCurrentItem(6);
                this.x = 6;
            } else {
                y3dVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        cn.i2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        x04 x04Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = d7c.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(d7c.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = d7c.q1(0.9f, getThemedColor(d7c.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(d7c.v0(null, d7c.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(d7c.v0(null, d7c.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(d7c.v0(null, d7c.Bi, false));
                    d7c.G1(this.n.getBackground(), d7c.v0(null, d7c.zi, false), true);
                }
                int v0 = d7c.v0(null, i, false);
                vi9 vi9Var = this.w;
                if (vi9Var != null && v0 != this.X) {
                    this.X = v0;
                    vi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                tz0 tz0Var = this.e;
                if (tz0Var != null) {
                    tz0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(d7c.v0(null, d7c.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(d7c.v0(null, d7c.A6, false));
                        }
                    }
                }
                if (this.M == null || this.S == d7c.v0(null, d7c.X5, false)) {
                    return;
                }
                cn.r(x04Var);
                cn.h3(x04Var, 100L);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}

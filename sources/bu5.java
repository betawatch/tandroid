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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bu5 extends e implements hq7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public au5 J;
    public long K;
    public boolean L;
    public ud6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final l04 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public emc d;
    public zw0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public st s;
    public p59 w;
    public int x;
    public boolean y;

    public bu5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = wec.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new l04(this, (byte) 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y() {
        String str;
        int i;
        ud6 ud6Var;
        int i2;
        ud6 ud6Var2;
        bu5 bu5Var;
        ud6 ud6Var3 = xd6.D0().B;
        int i3 = this.c;
        String str2 = ef7.s1(i3).t3;
        if ((str2 == null || (str2.equals("en") && xd6.D0().z.getLanguage() != null && !xd6.D0().z.getLanguage().equals("en"))) && (str2 = xd6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            ud6Var = ud6Var3;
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
            ud6Var2 = null;
            ud6 ud6Var4 = null;
            for (i2 = 0; i2 < xd6.D0().J.size(); i2++) {
                ud6 ud6Var5 = (ud6) xd6.D0().J.get(i2);
                if (ud6Var5.c.equals("en")) {
                    ud6Var2 = ud6Var5;
                }
                if (ud6Var5.c.replace("_", "-").equals(str2) || ud6Var5.c.equals(str3) || ud6Var5.c.equals(str)) {
                    ud6Var4 = ud6Var5;
                }
                if (ud6Var2 != null && ud6Var4 != null) {
                    ud6 ud6Var6 = ud6Var4;
                    if (ud6Var2 == null || ud6Var6 == null || ud6Var2 == ud6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (ud6Var6 != ud6Var) {
                        tL_langpack_getStrings.lang_code = ud6Var6.c();
                        bu5Var = this;
                        bu5Var.M = ud6Var6;
                    } else {
                        bu5Var = this;
                        tL_langpack_getStrings.lang_code = ud6Var2.c();
                        bu5Var.M = ud6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new yw3(bu5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            ud6 ud6Var62 = ud6Var4;
            if (ud6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        ud6Var = ud6Var3;
        i = i3;
        str = null;
        ud6Var2 = null;
        ud6 ud6Var42 = null;
        while (i2 < xd6.D0().J.size()) {
        }
        ud6 ud6Var622 = ud6Var42;
        if (ud6Var2 == null) {
        }
    }

    public final void Z(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = xrb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(xrb.Gi)});
        this.F.setColorFilter(xrb.p1(0.9f, getThemedColor(xrb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = xrb.d6;
        view.setBackgroundColor(xrb.w0(null, i2, false));
        this.f.setTextColor(xrb.w0(null, xrb.q6, false));
        this.n.setTextColor(xrb.w0(null, xrb.Ji, false));
        t8 t8Var = this.n;
        int M = hl.M(24.0f);
        int w0 = xrb.w0(null, xrb.Hi, false);
        t8Var.setBackground(xrb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = xrb.w0(null, i2, false);
        if (!z) {
            Intro.a(xrb.w0(null, i2, false));
            return;
        }
        au5 au5Var = this.J;
        if (au5Var != null) {
            au5Var.postRunnable(new ub5(this, (byte) 15));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = xrb.G6;
            textView.setTextColor(xrb.w0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(xrb.w0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = b00.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, hl.M(8.666f), hl.M(115.0f), hl.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131747467, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        s59 s59Var = new s59(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(s59Var, rwe.e(28, 28, 17));
        st stVar = new st(this, context, frameLayout, (byte) 19);
        this.s = stVar;
        scrollView.addView(stVar, rwe.x(-1, -2, 51));
        p59 p59Var = new p59(R.raw.sun, hl.M(28.0f), hl.M(28.0f), true, null);
        this.w = p59Var;
        p59Var.h = true;
        p59Var.a0 = true;
        p59Var.j();
        this.w.K(xrb.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.I(xrb.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        s59Var.setContentDescription(xd6.M0(xrb.B0().o() ? 2131754746 : 2131754745, null));
        s59Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new ve3(this, s59Var, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, rwe.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, rwe.e(lq7.d3, lq7.f2, 17));
        textureView.setSurfaceTextureListener(new zt5(this, b));
        emc emcVar = new emc(context);
        this.d = emcVar;
        emcVar.setAdapter(new id5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, rwe.c(-1.0f, -1));
        this.d.b(new lv(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        c3f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(xd6.M0(2131744560, null));
        this.n.setGravity(17);
        this.n.setTypeface(hl.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
        this.s.addView(this.n, rwe.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: yt5
            public final /* synthetic */ bu5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                bu5 bu5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!bu5Var.E) {
                            bu5Var.E = true;
                            bu5Var.presentFragment(new ak6(), true);
                            bu5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!bu5Var.E && bu5Var.M != null) {
                            bu5Var.E = true;
                            id idVar = new id(3, null, view.getContext());
                            idVar.j0 = false;
                            idVar.q(1000L);
                            lq7.e().a(new ou0(bu5Var, idVar, b4), lq7.A4);
                            xd6.D0().d(bu5Var.M, true, false, bu5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        zw0 zw0Var = new zw0(context, this.d, 6);
        this.e = zw0Var;
        this.s.addView(zw0Var, rwe.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, rwe.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: yt5
            public final /* synthetic */ bu5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                bu5 bu5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!bu5Var.E) {
                            bu5Var.E = true;
                            bu5Var.presentFragment(new ak6(), true);
                            bu5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!bu5Var.E && bu5Var.M != null) {
                            bu5Var.E = true;
                            id idVar = new id(3, null, view.getContext());
                            idVar.j0 = false;
                            idVar.q(1000L);
                            lq7.e().a(new ou0(bu5Var, idVar, b4), lq7.A4);
                            xd6.D0().d(bu5Var.M, true, false, bu5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, rwe.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        lq7.e().b(this, lq7.B4);
        int i = this.c;
        lq7.f(i).b(this, lq7.I2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        xd6.D0().V0(i, true);
        Y();
        this.y = true;
        Z(false);
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.B4 || i == lq7.I2) {
            Y();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return s3f.a(new t00(this, (byte) 8), xrb.d6, xrb.q6, xrb.P9, xrb.Q9, xrb.Ji, xrb.G6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fn2.h(xrb.w0(null, xrb.d6, true)) > 0.699999988079071d;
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
        ef7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, xd6.M0(2131747465, null), xd6.M0(2131747463, null), xd6.M0(2131747459, null), xd6.M0(2131747461, null), xd6.M0(2131747457, null)};
        this.H = new String[]{xd6.M0(2131747468, null), xd6.M0(2131747466, null), xd6.M0(2131747464, null), xd6.M0(2131747460, null), xd6.M0(2131747462, null), xd6.M0(2131747458, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        hl.r(this.Q);
        lq7.e().n(this, lq7.B4);
        lq7.f(this.c).n(this, lq7.I2);
        ef7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hl.L3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = xd6.a0;
            emc emcVar = this.d;
            if (z) {
                emcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                emcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        hl.f2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        l04 l04Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = xrb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(xrb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = xrb.p1(0.9f, getThemedColor(xrb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(xrb.w0(null, xrb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(xrb.w0(null, xrb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(xrb.w0(null, xrb.Ji, false));
                    xrb.F1(this.n.getBackground(), xrb.w0(null, xrb.Hi, false), true);
                }
                int w0 = xrb.w0(null, i, false);
                p59 p59Var = this.w;
                if (p59Var != null && w0 != this.U) {
                    this.U = w0;
                    p59Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                zw0 zw0Var = this.e;
                if (zw0Var != null) {
                    zw0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(xrb.w0(null, xrb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(xrb.w0(null, xrb.G6, false));
                        }
                    }
                }
                if (this.J == null || this.P == xrb.w0(null, xrb.d6, false)) {
                    return;
                }
                hl.r(l04Var);
                hl.e3(l04Var, 100L);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}

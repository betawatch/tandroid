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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kx5 extends e implements nu7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public jx5 J;
    public long K;
    public boolean L;
    public gh6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final ow3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public mqc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public v8 n;
    public FrameLayout r;
    public f6a s;
    public z99 w;
    public int x;
    public boolean y;

    public kx5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = djc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new ow3(this, (byte) 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0() {
        String str;
        int i;
        gh6 gh6Var;
        int i2;
        gh6 gh6Var2;
        kx5 kx5Var;
        gh6 gh6Var3 = jh6.D0().B;
        int i3 = this.c;
        String str2 = li7.s1(i3).v3;
        if ((str2 == null || (str2.equals("en") && jh6.D0().z.getLanguage() != null && !jh6.D0().z.getLanguage().equals("en"))) && (str2 = jh6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            gh6Var = gh6Var3;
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
            gh6Var2 = null;
            gh6 gh6Var4 = null;
            for (i2 = 0; i2 < jh6.D0().J.size(); i2++) {
                gh6 gh6Var5 = (gh6) jh6.D0().J.get(i2);
                if (gh6Var5.c.equals("en")) {
                    gh6Var2 = gh6Var5;
                }
                if (gh6Var5.c.replace("_", "-").equals(str2) || gh6Var5.c.equals(str3) || gh6Var5.c.equals(str)) {
                    gh6Var4 = gh6Var5;
                }
                if (gh6Var2 != null && gh6Var4 != null) {
                    gh6 gh6Var6 = gh6Var4;
                    if (gh6Var2 == null || gh6Var6 == null || gh6Var2 == gh6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (gh6Var6 != gh6Var) {
                        tL_langpack_getStrings.lang_code = gh6Var6.c();
                        kx5Var = this;
                        kx5Var.M = gh6Var6;
                    } else {
                        kx5Var = this;
                        tL_langpack_getStrings.lang_code = gh6Var2.c();
                        kx5Var.M = gh6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new xy3(kx5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            gh6 gh6Var62 = gh6Var4;
            if (gh6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        gh6Var = gh6Var3;
        i = i3;
        str = null;
        gh6Var2 = null;
        gh6 gh6Var42 = null;
        while (i2 < jh6.D0().J.size()) {
        }
        gh6 gh6Var622 = gh6Var42;
        if (gh6Var2 == null) {
        }
    }

    public final void b0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = jwb.Di;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(jwb.Ei)});
        this.F.setColorFilter(jwb.r1(0.9f, getThemedColor(jwb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = jwb.d6;
        view.setBackgroundColor(jwb.x0(null, i2, false));
        this.f.setTextColor(jwb.x0(null, jwb.q6, false));
        this.n.setTextColor(jwb.x0(null, jwb.Hi, false));
        v8 v8Var = this.n;
        int M = am.M(24.0f);
        int x0 = jwb.x0(null, jwb.Fi, false);
        v8Var.setBackground(jwb.i0(M, M, M, M, 0, x0, x0));
        this.w.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = jwb.x0(null, i2, false);
        if (!z) {
            Intro.a(jwb.x0(null, i2, false));
            return;
        }
        jx5 jx5Var = this.J;
        if (jx5Var != null) {
            jx5Var.postRunnable(new cb5(this, (byte) 20));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = jwb.G6;
            textView.setTextColor(jwb.x0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(jwb.x0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = j10.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, am.M(8.666f), am.M(115.0f), am.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131747406, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        ca9 ca9Var = new ca9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(ca9Var, b1f.e(28, 28, 17));
        f6a f6aVar = new f6a(this, context, frameLayout, (byte) 20);
        this.s = f6aVar;
        scrollView.addView(f6aVar, b1f.x(-1, -2, 51));
        z99 z99Var = new z99(R.raw.sun, am.M(28.0f), am.M(28.0f), true, null);
        this.w = z99Var;
        z99Var.h = true;
        z99Var.a0 = true;
        z99Var.j();
        this.w.L(jwb.C0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(jwb.C0().o() ? this.w.e[0] - 1 : 0, false, false);
        ca9Var.setContentDescription(jh6.M0(jwb.C0().o() ? 2131754746 : 2131754745, null));
        ca9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new gx5(this, ca9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, b1f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, b1f.e(ru7.d3, ru7.f2, 17));
        textureView.setSurfaceTextureListener(new ix5(this, b));
        mqc mqcVar = new mqc(context);
        this.d = mqcVar;
        mqcVar.setAdapter(new tg5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, b1f.c(-1.0f, -1));
        this.d.b(new hw(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        v8 v8Var = new v8(this, context);
        this.n = v8Var;
        n7f.b(v8Var, 0.02f, 1.2f);
        this.n.setText(jh6.M0(2131744487, null));
        this.n.setGravity(17);
        this.n.setTypeface(am.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        this.s.addView(this.n, b1f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: hx5
            public final /* synthetic */ kx5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                kx5 kx5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!kx5Var.E) {
                            kx5Var.E = true;
                            kx5Var.presentFragment(new nn6(), true);
                            kx5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!kx5Var.E && kx5Var.M != null) {
                            kx5Var.E = true;
                            ce ceVar = new ce(3, null, view.getContext());
                            ceVar.j0 = false;
                            ceVar.r(1000L);
                            ru7.e().a(new xv0(kx5Var, ceVar, b4), ru7.C4);
                            jh6.D0().d(kx5Var.M, true, false, kx5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, b1f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, b1f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: hx5
            public final /* synthetic */ kx5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                kx5 kx5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!kx5Var.E) {
                            kx5Var.E = true;
                            kx5Var.presentFragment(new nn6(), true);
                            kx5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!kx5Var.E && kx5Var.M != null) {
                            kx5Var.E = true;
                            ce ceVar = new ce(3, null, view.getContext());
                            ceVar.j0 = false;
                            ceVar.r(1000L);
                            ru7.e().a(new xv0(kx5Var, ceVar, b4), ru7.C4);
                            jh6.D0().d(kx5Var.M, true, false, kx5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, b1f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ru7.e().b(this, ru7.D4);
        int i = this.c;
        ru7.f(i).b(this, ru7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        jh6.D0().V0(i, true);
        a0();
        this.y = true;
        b0(false);
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.D4 || i == ru7.K2) {
            a0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return f8f.a(new b20(this, (byte) 8), jwb.d6, jwb.q6, jwb.P9, jwb.Q9, jwb.Hi, jwb.G6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(jwb.x0(null, jwb.d6, true)) > 0.699999988079071d;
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
        li7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, jh6.M0(2131747404, null), jh6.M0(2131747402, null), jh6.M0(2131747398, null), jh6.M0(2131747400, null), jh6.M0(2131747396, null)};
        this.H = new String[]{jh6.M0(2131747407, null), jh6.M0(2131747405, null), jh6.M0(2131747403, null), jh6.M0(2131747399, null), jh6.M0(2131747401, null), jh6.M0(2131747397, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        am.r(this.Q);
        ru7.e().n(this, ru7.D4);
        ru7.f(this.c).n(this, ru7.K2);
        li7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        am.N3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = jh6.a0;
            mqc mqcVar = this.d;
            if (z) {
                mqcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                mqcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        am.h2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ow3 ow3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = jwb.Di;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(jwb.Ei);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int r1 = jwb.r1(0.9f, getThemedColor(jwb.A8));
                Drawable drawable = this.F;
                if (drawable != null && r1 != this.T) {
                    this.T = r1;
                    drawable.setColorFilter(r1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(jwb.x0(null, jwb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(jwb.x0(null, jwb.q6, false));
                }
                v8 v8Var = this.n;
                if (v8Var != null) {
                    v8Var.setTextColor(jwb.x0(null, jwb.Hi, false));
                    jwb.H1(this.n.getBackground(), jwb.x0(null, jwb.Fi, false), true);
                }
                int x0 = jwb.x0(null, i, false);
                z99 z99Var = this.w;
                if (z99Var != null && x0 != this.U) {
                    this.U = x0;
                    z99Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
                }
                hy0 hy0Var = this.e;
                if (hy0Var != null) {
                    hy0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(jwb.x0(null, jwb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(jwb.x0(null, jwb.G6, false));
                        }
                    }
                }
                if (this.J == null || this.P == jwb.x0(null, jwb.d6, false)) {
                    return;
                }
                am.r(ow3Var);
                am.g3(ow3Var, 100L);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}

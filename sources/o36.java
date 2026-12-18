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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o36 extends e implements r18 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public n36 M;
    public long N;
    public boolean O;
    public ln6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final rz3 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public z2d d;
    public vy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public gfa s;
    public bi9 w;
    public int x;
    public boolean y;

    public o36() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = ztc.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new rz3(this, (byte) 16);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = y40.e(context, R.drawable.telegram_logo);
        this.I = e;
        final byte b = 0;
        e.setBounds(0, cm.M(8.666f), cm.M(115.0f), cm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131747354, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        ei9 ei9Var = new ei9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(ei9Var, zdf.e(28, 28, 17));
        gfa gfaVar = new gfa(this, context, frameLayout, (byte) 20);
        this.s = gfaVar;
        scrollView.addView(gfaVar, zdf.x(-1, -2, 51));
        bi9 bi9Var = new bi9(R.raw.sun, cm.M(28.0f), cm.M(28.0f), true, null);
        this.w = bi9Var;
        bi9Var.h = true;
        bi9Var.d0 = true;
        bi9Var.j();
        this.w.L(j6c.A0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(j6c.A0().o() ? this.w.e[0] - 1 : 0, false, false);
        ei9Var.setContentDescription(on6.M0(j6c.A0().o() ? 2131754746 : 2131754745, null));
        ei9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new k36(this, ei9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, zdf.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, zdf.e(v18.d3, v18.f2, 17));
        textureView.setSurfaceTextureListener(new m36(this, b));
        z2d z2dVar = new z2d(context);
        this.d = z2dVar;
        z2dVar.setAdapter(new mm5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, zdf.c(-1.0f, -1));
        this.d.b(new kw(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        nkf.b(w8Var, 0.02f, 1.2f);
        this.n.setText(on6.M0(2131744435, null));
        this.n.setGravity(17);
        this.n.setTypeface(cm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        this.s.addView(this.n, zdf.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: l36
            public final /* synthetic */ o36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                o36 o36Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!o36Var.H) {
                            o36Var.H = true;
                            o36Var.presentFragment(new ut6(), true);
                            o36Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!o36Var.H && o36Var.P != null) {
                            o36Var.H = true;
                            ee eeVar = new ee(3, null, view.getContext());
                            eeVar.m0 = false;
                            eeVar.r(1000L);
                            v18.e().a(new lw0(o36Var, eeVar, b4), v18.C4);
                            on6.D0().d(o36Var.P, true, false, o36Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        vy0 vy0Var = new vy0(context, this.d, 6);
        this.e = vy0Var;
        this.s.addView(vy0Var, zdf.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, zdf.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: l36
            public final /* synthetic */ o36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                o36 o36Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!o36Var.H) {
                            o36Var.H = true;
                            o36Var.presentFragment(new ut6(), true);
                            o36Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!o36Var.H && o36Var.P != null) {
                            o36Var.H = true;
                            ee eeVar = new ee(3, null, view.getContext());
                            eeVar.m0 = false;
                            eeVar.r(1000L);
                            v18.e().a(new lw0(o36Var, eeVar, b4), v18.C4);
                            on6.D0().d(o36Var.P, true, false, o36Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, zdf.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        v18.e().b(this, v18.D4);
        int i = this.c;
        v18.f(i).b(this, v18.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        on6.D0().V0(i, true);
        g0();
        this.y = true;
        h0(false);
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.D4 || i == v18.K2) {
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
        ln6 ln6Var;
        int i2;
        ln6 ln6Var2;
        o36 o36Var;
        ln6 ln6Var3 = on6.D0().B;
        int i3 = this.c;
        String str2 = ep7.s1(i3).y3;
        if ((str2 == null || (str2.equals("en") && on6.D0().z.getLanguage() != null && !on6.D0().z.getLanguage().equals("en"))) && (str2 = on6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            ln6Var = ln6Var3;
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
            ln6Var2 = null;
            ln6 ln6Var4 = null;
            for (i2 = 0; i2 < on6.D0().J.size(); i2++) {
                ln6 ln6Var5 = (ln6) on6.D0().J.get(i2);
                if (ln6Var5.c.equals("en")) {
                    ln6Var2 = ln6Var5;
                }
                if (ln6Var5.c.replace("_", "-").equals(str2) || ln6Var5.c.equals(str3) || ln6Var5.c.equals(str)) {
                    ln6Var4 = ln6Var5;
                }
                if (ln6Var2 != null && ln6Var4 != null) {
                    ln6 ln6Var6 = ln6Var4;
                    if (ln6Var2 == null || ln6Var6 == null || ln6Var2 == ln6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (ln6Var6 != ln6Var) {
                        tL_langpack_getStrings.lang_code = ln6Var6.c();
                        o36Var = this;
                        o36Var.P = ln6Var6;
                    } else {
                        o36Var = this;
                        tL_langpack_getStrings.lang_code = ln6Var2.c();
                        o36Var.P = ln6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new i24(o36Var, str2, (byte) 12), 8);
                    return;
                }
            }
            ln6 ln6Var62 = ln6Var4;
            if (ln6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        ln6Var = ln6Var3;
        i = i3;
        str = null;
        ln6Var2 = null;
        ln6 ln6Var42 = null;
        while (i2 < on6.D0().J.size()) {
        }
        ln6 ln6Var622 = ln6Var42;
        if (ln6Var2 == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return dlf.a(new l20(this, (byte) 8), j6c.X5, j6c.k6, j6c.J9, j6c.K9, j6c.Bi, j6c.A6);
    }

    public final void h0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = j6c.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(j6c.yi)});
        this.I.setColorFilter(j6c.p1(0.9f, getThemedColor(j6c.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = j6c.X5;
        view.setBackgroundColor(j6c.v0(null, i2, false));
        this.f.setTextColor(j6c.v0(null, j6c.k6, false));
        this.n.setTextColor(j6c.v0(null, j6c.Bi, false));
        w8 w8Var = this.n;
        int M = cm.M(24.0f);
        int v0 = j6c.v0(null, j6c.zi, false);
        w8Var.setBackground(j6c.g0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = j6c.v0(null, i2, false);
        if (!z) {
            Intro.a(j6c.v0(null, i2, false));
            return;
        }
        n36 n36Var = this.M;
        if (n36Var != null) {
            n36Var.postRunnable(new ff5(this, (byte) 21));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = j6c.A6;
            textView.setTextColor(j6c.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(j6c.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return lq2.h(j6c.v0(null, j6c.X5, true)) > 0.699999988079071d;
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
        ep7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, on6.M0(2131747352, null), on6.M0(2131747350, null), on6.M0(2131747346, null), on6.M0(2131747348, null), on6.M0(2131747344, null)};
        this.K = new String[]{on6.M0(2131747355, null), on6.M0(2131747353, null), on6.M0(2131747351, null), on6.M0(2131747347, null), on6.M0(2131747349, null), on6.M0(2131747345, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        cm.r(this.T);
        v18.e().n(this, v18.D4);
        v18.f(this.c).n(this, v18.K2);
        ep7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cm.N3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = on6.a0;
            z2d z2dVar = this.d;
            if (z) {
                z2dVar.setCurrentItem(6);
                this.x = 6;
            } else {
                z2dVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        cm.h2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        rz3 rz3Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = j6c.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(j6c.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = j6c.p1(0.9f, getThemedColor(j6c.u8));
                Drawable drawable = this.I;
                if (drawable != null && p1 != this.W) {
                    this.W = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(j6c.v0(null, j6c.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(j6c.v0(null, j6c.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(j6c.v0(null, j6c.Bi, false));
                    j6c.F1(this.n.getBackground(), j6c.v0(null, j6c.zi, false), true);
                }
                int v0 = j6c.v0(null, i, false);
                bi9 bi9Var = this.w;
                if (bi9Var != null && v0 != this.X) {
                    this.X = v0;
                    bi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                vy0 vy0Var = this.e;
                if (vy0Var != null) {
                    vy0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(j6c.v0(null, j6c.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(j6c.v0(null, j6c.A6, false));
                        }
                    }
                }
                if (this.M == null || this.S == j6c.v0(null, j6c.X5, false)) {
                    return;
                }
                cm.r(rz3Var);
                cm.g3(rz3Var, 100L);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}

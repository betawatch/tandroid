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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class az5 extends e implements uv7 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public zy5 M;
    public long N;
    public boolean O;
    public hi6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final qu3 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public dff d;
    public py0 e;
    public TextView f;
    public GradientDrawable h;
    public u8 n;
    public FrameLayout r;
    public u6a s;
    public pa9 w;
    public int x;
    public boolean y;

    public az5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = b6f.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new qu3(this, (byte) 19);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = h50.e(context, R.drawable.telegram_logo);
        this.I = e;
        final byte b = 0;
        e.setBounds(0, nm.M(8.666f), nm.M(115.0f), nm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131747313, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        sa9 sa9Var = new sa9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(sa9Var, nqh.e(28, 28, 17));
        u6a u6aVar = new u6a(this, context, frameLayout, (byte) 22);
        this.s = u6aVar;
        scrollView.addView(u6aVar, nqh.x(-1, -2, 51));
        pa9 pa9Var = new pa9(R.raw.sun, nm.M(28.0f), nm.M(28.0f), true, null);
        this.w = pa9Var;
        pa9Var.h = true;
        pa9Var.d0 = true;
        pa9Var.j();
        this.w.L(aje.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(aje.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        sa9Var.setContentDescription(ki6.M0(aje.B0().o() ? 2131754746 : 2131754745, null));
        sa9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new vy5(this, sa9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, nqh.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, nqh.e(yv7.d3, yv7.f2, 17));
        textureView.setSurfaceTextureListener(new yy5(this, b));
        dff dffVar = new dff(context);
        this.d = dffVar;
        dffVar.setAdapter(new ai5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, nqh.c(-1.0f, -1));
        this.d.b(new uw(this, (byte) 3));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        u8 u8Var = new u8(this, context);
        this.n = u8Var;
        cxh.b(u8Var, 0.02f, 1.2f);
        this.n.setText(ki6.M0(2131744364, null));
        this.n.setGravity(17);
        this.n.setTypeface(nm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        this.s.addView(this.n, nqh.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: wy5
            public final /* synthetic */ az5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                az5 az5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!az5Var.H) {
                            az5Var.H = true;
                            az5Var.presentFragment(new po6(), true);
                            az5Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!az5Var.H && az5Var.P != null) {
                            az5Var.H = true;
                            ze zeVar = new ze(3, null, view.getContext());
                            zeVar.m0 = false;
                            zeVar.r(1000L);
                            yv7.e().a(new fw0(az5Var, zeVar, b4), yv7.G4);
                            ki6.D0().d(az5Var.P, true, false, az5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        py0 py0Var = new py0(context, this.d, 6);
        this.e = py0Var;
        this.s.addView(py0Var, nqh.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, nqh.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: wy5
            public final /* synthetic */ az5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                az5 az5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!az5Var.H) {
                            az5Var.H = true;
                            az5Var.presentFragment(new po6(), true);
                            az5Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!az5Var.H && az5Var.P != null) {
                            az5Var.H = true;
                            ze zeVar = new ze(3, null, view.getContext());
                            zeVar.m0 = false;
                            zeVar.r(1000L);
                            yv7.e().a(new fw0(az5Var, zeVar, b4), yv7.G4);
                            ki6.D0().d(az5Var.P, true, false, az5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, nqh.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        yv7.e().b(this, yv7.H4);
        int i = this.c;
        yv7.f(i).b(this, yv7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        ki6.D0().V0(i, true);
        h0();
        this.y = true;
        i0(false);
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.H4 || i == yv7.K2) {
            h0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 8), aje.X5, aje.k6, aje.J9, aje.K9, aje.Bi, aje.A6);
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
        hi6 hi6Var;
        int i2;
        hi6 hi6Var2;
        az5 az5Var;
        hi6 hi6Var3 = ki6.D0().B;
        int i3 = this.c;
        String str2 = gj7.w1(i3).y3;
        if ((str2 == null || (str2.equals("en") && ki6.D0().z.getLanguage() != null && !ki6.D0().z.getLanguage().equals("en"))) && (str2 = ki6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            hi6Var = hi6Var3;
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
            hi6Var2 = null;
            hi6 hi6Var4 = null;
            for (i2 = 0; i2 < ki6.D0().J.size(); i2++) {
                hi6 hi6Var5 = (hi6) ki6.D0().J.get(i2);
                if (hi6Var5.c.equals("en")) {
                    hi6Var2 = hi6Var5;
                }
                if (hi6Var5.c.replace("_", "-").equals(str2) || hi6Var5.c.equals(str3) || hi6Var5.c.equals(str)) {
                    hi6Var4 = hi6Var5;
                }
                if (hi6Var2 != null && hi6Var4 != null) {
                    hi6 hi6Var6 = hi6Var4;
                    if (hi6Var2 == null || hi6Var6 == null || hi6Var2 == hi6Var6) {
                        return;
                    }
                    kvd kvdVar = new kvd();
                    kvdVar.lang_pack = "android";
                    if (hi6Var6 != hi6Var) {
                        kvdVar.lang_code = hi6Var6.c();
                        az5Var = this;
                        az5Var.P = hi6Var6;
                    } else {
                        az5Var = this;
                        kvdVar.lang_code = hi6Var2.c();
                        az5Var.P = hi6Var2;
                    }
                    kvdVar.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(kvdVar, new i04(az5Var, str2, (byte) 13), 8);
                    return;
                }
            }
            hi6 hi6Var62 = hi6Var4;
            if (hi6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        hi6Var = hi6Var3;
        i = i3;
        str = null;
        hi6Var2 = null;
        hi6 hi6Var42 = null;
        while (i2 < ki6.D0().J.size()) {
        }
        hi6 hi6Var622 = hi6Var42;
        if (hi6Var2 == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    public final void i0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = aje.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(aje.yi)});
        this.I.setColorFilter(aje.q1(0.9f, getThemedColor(aje.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = aje.X5;
        view.setBackgroundColor(aje.v0(null, i2, false));
        this.f.setTextColor(aje.v0(null, aje.k6, false));
        this.n.setTextColor(aje.v0(null, aje.Bi, false));
        u8 u8Var = this.n;
        int M = nm.M(24.0f);
        int v0 = aje.v0(null, aje.zi, false);
        u8Var.setBackground(aje.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(aje.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = aje.v0(null, i2, false);
        if (!z) {
            Intro.a(aje.v0(null, i2, false));
            return;
        }
        zy5 zy5Var = this.M;
        if (zy5Var != null) {
            zy5Var.postRunnable(new r45(this, (byte) 29));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = aje.A6;
            textView.setTextColor(aje.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(aje.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return ro2.h(aje.v0(null, aje.X5, true)) > 0.699999988079071d;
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
        gj7.g1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, ki6.M0(2131747311, null), ki6.M0(2131747309, null), ki6.M0(2131747305, null), ki6.M0(2131747307, null), ki6.M0(2131747303, null)};
        this.K = new String[]{ki6.M0(2131747314, null), ki6.M0(2131747312, null), ki6.M0(2131747310, null), ki6.M0(2131747306, null), ki6.M0(2131747308, null), ki6.M0(2131747304, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        nm.r(this.T);
        yv7.e().n(this, yv7.H4);
        yv7.f(this.c).n(this, yv7.K2);
        gj7.g1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = ki6.a0;
            dff dffVar = this.d;
            if (z) {
                dffVar.setCurrentItem(6);
                this.x = 6;
            } else {
                dffVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        nm.i2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        qu3 qu3Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = aje.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(aje.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = aje.q1(0.9f, getThemedColor(aje.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(aje.v0(null, aje.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(aje.v0(null, aje.k6, false));
                }
                u8 u8Var = this.n;
                if (u8Var != null) {
                    u8Var.setTextColor(aje.v0(null, aje.Bi, false));
                    aje.G1(this.n.getBackground(), aje.v0(null, aje.zi, false), true);
                }
                int v0 = aje.v0(null, i, false);
                pa9 pa9Var = this.w;
                if (pa9Var != null && v0 != this.X) {
                    this.X = v0;
                    pa9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(aje.v0(null, aje.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(aje.v0(null, aje.A6, false));
                        }
                    }
                }
                if (this.M == null || this.S == aje.v0(null, aje.X5, false)) {
                    return;
                }
                nm.r(qu3Var);
                nm.i3(qu3Var, 100L);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}

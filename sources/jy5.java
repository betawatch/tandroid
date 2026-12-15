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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jy5 extends e implements ov7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public iy5 J;
    public long K;
    public boolean L;
    public fi6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final ex3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public psc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public n7a s;
    public eb9 w;
    public int x;
    public boolean y;

    public jy5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = glc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new ex3(this, (byte) 16);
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
        fi6 fi6Var;
        int i2;
        fi6 fi6Var2;
        jy5 jy5Var;
        fi6 fi6Var3 = ii6.D0().B;
        int i3 = this.c;
        String str2 = mj7.s1(i3).v3;
        if ((str2 == null || (str2.equals("en") && ii6.D0().z.getLanguage() != null && !ii6.D0().z.getLanguage().equals("en"))) && (str2 = ii6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            fi6Var = fi6Var3;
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
            fi6Var2 = null;
            fi6 fi6Var4 = null;
            for (i2 = 0; i2 < ii6.D0().J.size(); i2++) {
                fi6 fi6Var5 = (fi6) ii6.D0().J.get(i2);
                if (fi6Var5.c.equals("en")) {
                    fi6Var2 = fi6Var5;
                }
                if (fi6Var5.c.replace("_", "-").equals(str2) || fi6Var5.c.equals(str3) || fi6Var5.c.equals(str)) {
                    fi6Var4 = fi6Var5;
                }
                if (fi6Var2 != null && fi6Var4 != null) {
                    fi6 fi6Var6 = fi6Var4;
                    if (fi6Var2 == null || fi6Var6 == null || fi6Var2 == fi6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (fi6Var6 != fi6Var) {
                        tL_langpack_getStrings.lang_code = fi6Var6.c();
                        jy5Var = this;
                        jy5Var.M = fi6Var6;
                    } else {
                        jy5Var = this;
                        tL_langpack_getStrings.lang_code = fi6Var2.c();
                        jy5Var.M = fi6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new oz3(jy5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            fi6 fi6Var62 = fi6Var4;
            if (fi6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        fi6Var = fi6Var3;
        i = i3;
        str = null;
        fi6Var2 = null;
        fi6 fi6Var42 = null;
        while (i2 < ii6.D0().J.size()) {
        }
        fi6 fi6Var622 = fi6Var42;
        if (fi6Var2 == null) {
        }
    }

    public final void b0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = eyb.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(eyb.yi)});
        this.F.setColorFilter(eyb.p1(0.9f, getThemedColor(eyb.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = eyb.X5;
        view.setBackgroundColor(eyb.v0(null, i2, false));
        this.f.setTextColor(eyb.v0(null, eyb.k6, false));
        this.n.setTextColor(eyb.v0(null, eyb.Bi, false));
        w8 w8Var = this.n;
        int M = bm.M(24.0f);
        int v0 = eyb.v0(null, eyb.zi, false);
        w8Var.setBackground(eyb.g0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = eyb.v0(null, i2, false);
        if (!z) {
            Intro.a(eyb.v0(null, i2, false));
            return;
        }
        iy5 iy5Var = this.J;
        if (iy5Var != null) {
            iy5Var.postRunnable(new xb5(this, (byte) 21));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = eyb.A6;
            textView.setTextColor(eyb.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(eyb.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = o40.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131747390, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        hb9 hb9Var = new hb9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(hb9Var, j3f.e(28, 28, 17));
        n7a n7aVar = new n7a(this, context, frameLayout, (byte) 20);
        this.s = n7aVar;
        scrollView.addView(n7aVar, j3f.x(-1, -2, 51));
        eb9 eb9Var = new eb9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = eb9Var;
        eb9Var.h = true;
        eb9Var.a0 = true;
        eb9Var.j();
        this.w.L(eyb.A0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(eyb.A0().o() ? this.w.e[0] - 1 : 0, false, false);
        hb9Var.setContentDescription(ii6.M0(eyb.A0().o() ? 2131754746 : 2131754745, null));
        hb9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new fy5(this, hb9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, j3f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, j3f.e(sv7.d3, sv7.f2, 17));
        textureView.setSurfaceTextureListener(new hy5(this, b));
        psc pscVar = new psc(context);
        this.d = pscVar;
        pscVar.setAdapter(new rh5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, j3f.c(-1.0f, -1));
        this.d.b(new iw(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        t9f.b(w8Var, 0.02f, 1.2f);
        this.n.setText(ii6.M0(2131744471, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, j3f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: gy5
            public final /* synthetic */ jy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                jy5 jy5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!jy5Var.E) {
                            jy5Var.E = true;
                            jy5Var.presentFragment(new lo6(), true);
                            jy5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!jy5Var.E && jy5Var.M != null) {
                            jy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            sv7.e().a(new xv0(jy5Var, deVar, b4), sv7.C4);
                            ii6.D0().d(jy5Var.M, true, false, jy5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, j3f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, j3f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: gy5
            public final /* synthetic */ jy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                jy5 jy5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!jy5Var.E) {
                            jy5Var.E = true;
                            jy5Var.presentFragment(new lo6(), true);
                            jy5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!jy5Var.E && jy5Var.M != null) {
                            jy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            sv7.e().a(new xv0(jy5Var, deVar, b4), sv7.C4);
                            ii6.D0().d(jy5Var.M, true, false, jy5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, j3f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        sv7.e().b(this, sv7.D4);
        int i = this.c;
        sv7.f(i).b(this, sv7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        ii6.D0().V0(i, true);
        a0();
        this.y = true;
        b0(false);
        return this.fragmentView;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.D4 || i == sv7.K2) {
            a0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return laf.a(new b20(this, (byte) 8), eyb.X5, eyb.k6, eyb.J9, eyb.K9, eyb.Bi, eyb.A6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(eyb.v0(null, eyb.X5, true)) > 0.699999988079071d;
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
        mj7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, ii6.M0(2131747388, null), ii6.M0(2131747386, null), ii6.M0(2131747382, null), ii6.M0(2131747384, null), ii6.M0(2131747380, null)};
        this.H = new String[]{ii6.M0(2131747391, null), ii6.M0(2131747389, null), ii6.M0(2131747387, null), ii6.M0(2131747383, null), ii6.M0(2131747385, null), ii6.M0(2131747381, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        sv7.e().n(this, sv7.D4);
        sv7.f(this.c).n(this, sv7.K2);
        mj7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bm.N3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = ii6.a0;
            psc pscVar = this.d;
            if (z) {
                pscVar.setCurrentItem(6);
                this.x = 6;
            } else {
                pscVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        bm.h2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ex3 ex3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = eyb.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(eyb.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = eyb.p1(0.9f, getThemedColor(eyb.u8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(eyb.v0(null, eyb.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(eyb.v0(null, eyb.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(eyb.v0(null, eyb.Bi, false));
                    eyb.F1(this.n.getBackground(), eyb.v0(null, eyb.zi, false), true);
                }
                int v0 = eyb.v0(null, i, false);
                eb9 eb9Var = this.w;
                if (eb9Var != null && v0 != this.U) {
                    this.U = v0;
                    eb9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(eyb.v0(null, eyb.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(eyb.v0(null, eyb.A6, false));
                        }
                    }
                }
                if (this.J == null || this.P == eyb.v0(null, eyb.X5, false)) {
                    return;
                }
                bm.r(ex3Var);
                bm.g3(ex3Var, 100L);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}

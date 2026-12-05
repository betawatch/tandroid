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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cw5 extends e implements nt7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public bw5 J;
    public long K;
    public boolean L;
    public xf6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final hw3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public vpc d;
    public xx0 e;
    public TextView f;
    public GradientDrawable h;
    public u8 n;
    public FrameLayout r;
    public fu s;
    public u89 w;
    public int x;
    public boolean y;

    public cw5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = nic.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new hw3(this, (byte) 16);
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
        xf6 xf6Var;
        int i2;
        xf6 xf6Var2;
        cw5 cw5Var;
        xf6 xf6Var3 = ag6.D0().B;
        int i3 = this.c;
        String str2 = kh7.s1(i3).v3;
        if ((str2 == null || (str2.equals("en") && ag6.D0().z.getLanguage() != null && !ag6.D0().z.getLanguage().equals("en"))) && (str2 = ag6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            xf6Var = xf6Var3;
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
            xf6Var2 = null;
            xf6 xf6Var4 = null;
            for (i2 = 0; i2 < ag6.D0().J.size(); i2++) {
                xf6 xf6Var5 = (xf6) ag6.D0().J.get(i2);
                if (xf6Var5.c.equals("en")) {
                    xf6Var2 = xf6Var5;
                }
                if (xf6Var5.c.replace("_", "-").equals(str2) || xf6Var5.c.equals(str3) || xf6Var5.c.equals(str)) {
                    xf6Var4 = xf6Var5;
                }
                if (xf6Var2 != null && xf6Var4 != null) {
                    xf6 xf6Var6 = xf6Var4;
                    if (xf6Var2 == null || xf6Var6 == null || xf6Var2 == xf6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (xf6Var6 != xf6Var) {
                        tL_langpack_getStrings.lang_code = xf6Var6.c();
                        cw5Var = this;
                        cw5Var.M = xf6Var6;
                    } else {
                        cw5Var = this;
                        tL_langpack_getStrings.lang_code = xf6Var2.c();
                        cw5Var.M = xf6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new ry3(cw5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            xf6 xf6Var62 = xf6Var4;
            if (xf6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        xf6Var = xf6Var3;
        i = i3;
        str = null;
        xf6Var2 = null;
        xf6 xf6Var42 = null;
        while (i2 < ag6.D0().J.size()) {
        }
        xf6 xf6Var622 = xf6Var42;
        if (xf6Var2 == null) {
        }
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = lvb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(lvb.Gi)});
        this.F.setColorFilter(lvb.p1(0.9f, getThemedColor(lvb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = lvb.d6;
        view.setBackgroundColor(lvb.w0(null, i2, false));
        this.f.setTextColor(lvb.w0(null, lvb.q6, false));
        this.n.setTextColor(lvb.w0(null, lvb.Ji, false));
        u8 u8Var = this.n;
        int M = pl.M(24.0f);
        int w0 = lvb.w0(null, lvb.Hi, false);
        u8Var.setBackground(lvb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = lvb.w0(null, i2, false);
        if (!z) {
            Intro.a(lvb.w0(null, i2, false));
            return;
        }
        bw5 bw5Var = this.J;
        if (bw5Var != null) {
            bw5Var.postRunnable(new xc5(this, (byte) 18));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = lvb.G6;
            textView.setTextColor(lvb.w0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(lvb.w0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = a10.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, pl.M(8.666f), pl.M(115.0f), pl.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131747422, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        x89 x89Var = new x89(context);
        FrameLayout frameLayout = new FrameLayout(context);
        byte b3 = 28;
        frameLayout.addView(x89Var, j0f.e(28, 28, 17));
        fu fuVar = new fu(this, context, frameLayout, (byte) 19);
        this.s = fuVar;
        scrollView.addView(fuVar, j0f.x(-1, -2, 51));
        u89 u89Var = new u89(R.raw.sun, pl.M(28.0f), pl.M(28.0f), true, null);
        this.w = u89Var;
        u89Var.h = true;
        u89Var.a0 = true;
        u89Var.j();
        this.w.L(lvb.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(lvb.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        x89Var.setContentDescription(ag6.M0(lvb.B0().o() ? 2131754746 : 2131754745, null));
        x89Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new ig3(this, x89Var, b3));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, j0f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, j0f.e(rt7.d3, rt7.f2, 17));
        textureView.setSurfaceTextureListener(new aw5(this, b));
        vpc vpcVar = new vpc(context);
        this.d = vpcVar;
        vpcVar.setAdapter(new jf5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, j0f.c(-1.0f, -1));
        this.d.b(new yv(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        u8 u8Var = new u8(this, context);
        this.n = u8Var;
        x6f.b(u8Var, 0.02f, 1.2f);
        this.n.setText(ag6.M0(2131744509, null));
        this.n.setGravity(17);
        this.n.setTypeface(pl.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        this.s.addView(this.n, j0f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: zv5
            public final /* synthetic */ cw5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                cw5 cw5Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        if (!cw5Var.E) {
                            cw5Var.E = true;
                            cw5Var.presentFragment(new dm6(), true);
                            cw5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!cw5Var.E && cw5Var.M != null) {
                            cw5Var.E = true;
                            qd qdVar = new qd(3, null, view.getContext());
                            qdVar.j0 = false;
                            qdVar.q(1000L);
                            rt7.e().a(new nv0(cw5Var, qdVar, b5), rt7.C4);
                            ag6.D0().d(cw5Var.M, true, false, cw5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        xx0 xx0Var = new xx0(context, this.d, 6);
        this.e = xx0Var;
        this.s.addView(xx0Var, j0f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, j0f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: zv5
            public final /* synthetic */ cw5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                cw5 cw5Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        if (!cw5Var.E) {
                            cw5Var.E = true;
                            cw5Var.presentFragment(new dm6(), true);
                            cw5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!cw5Var.E && cw5Var.M != null) {
                            cw5Var.E = true;
                            qd qdVar = new qd(3, null, view.getContext());
                            qdVar.j0 = false;
                            qdVar.q(1000L);
                            rt7.e().a(new nv0(cw5Var, qdVar, b5), rt7.C4);
                            ag6.D0().d(cw5Var.M, true, false, cw5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, j0f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        rt7.e().b(this, rt7.D4);
        int i = this.c;
        rt7.f(i).b(this, rt7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        ag6.D0().V0(i, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.D4 || i == rt7.K2) {
            Z();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return m7f.a(new s10(this, (byte) 8), lvb.d6, lvb.q6, lvb.P9, lvb.Q9, lvb.Ji, lvb.G6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mo2.h(lvb.w0(null, lvb.d6, true)) > 0.699999988079071d;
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
        kh7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, ag6.M0(2131747420, null), ag6.M0(2131747418, null), ag6.M0(2131747414, null), ag6.M0(2131747416, null), ag6.M0(2131747412, null)};
        this.H = new String[]{ag6.M0(2131747423, null), ag6.M0(2131747421, null), ag6.M0(2131747419, null), ag6.M0(2131747415, null), ag6.M0(2131747417, null), ag6.M0(2131747413, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        pl.r(this.Q);
        rt7.e().n(this, rt7.D4);
        rt7.f(this.c).n(this, rt7.K2);
        kh7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        pl.M3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = ag6.a0;
            vpc vpcVar = this.d;
            if (z) {
                vpcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                vpcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        pl.g2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        hw3 hw3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = lvb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(lvb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = lvb.p1(0.9f, getThemedColor(lvb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(lvb.w0(null, lvb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(lvb.w0(null, lvb.q6, false));
                }
                u8 u8Var = this.n;
                if (u8Var != null) {
                    u8Var.setTextColor(lvb.w0(null, lvb.Ji, false));
                    lvb.F1(this.n.getBackground(), lvb.w0(null, lvb.Hi, false), true);
                }
                int w0 = lvb.w0(null, i, false);
                u89 u89Var = this.w;
                if (u89Var != null && w0 != this.U) {
                    this.U = w0;
                    u89Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                xx0 xx0Var = this.e;
                if (xx0Var != null) {
                    xx0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(lvb.w0(null, lvb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(lvb.w0(null, lvb.G6, false));
                        }
                    }
                }
                if (this.J == null || this.P == lvb.w0(null, lvb.d6, false)) {
                    return;
                }
                pl.r(hw3Var);
                pl.f3(hw3Var, 100L);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}

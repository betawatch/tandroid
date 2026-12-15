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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iy5 extends e implements nv7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public hy5 J;
    public long K;
    public boolean L;
    public ei6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final dx3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public nsc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public m7a s;
    public db9 w;
    public int x;
    public boolean y;

    public iy5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = dlc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new dx3(this, (byte) 16);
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
        ei6 ei6Var;
        int i2;
        ei6 ei6Var2;
        iy5 iy5Var;
        ei6 ei6Var3 = hi6.D0().B;
        int i3 = this.c;
        String str2 = lj7.s1(i3).v3;
        if ((str2 == null || (str2.equals("en") && hi6.D0().z.getLanguage() != null && !hi6.D0().z.getLanguage().equals("en"))) && (str2 = hi6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            ei6Var = ei6Var3;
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
            ei6Var2 = null;
            ei6 ei6Var4 = null;
            for (i2 = 0; i2 < hi6.D0().J.size(); i2++) {
                ei6 ei6Var5 = (ei6) hi6.D0().J.get(i2);
                if (ei6Var5.c.equals("en")) {
                    ei6Var2 = ei6Var5;
                }
                if (ei6Var5.c.replace("_", "-").equals(str2) || ei6Var5.c.equals(str3) || ei6Var5.c.equals(str)) {
                    ei6Var4 = ei6Var5;
                }
                if (ei6Var2 != null && ei6Var4 != null) {
                    ei6 ei6Var6 = ei6Var4;
                    if (ei6Var2 == null || ei6Var6 == null || ei6Var2 == ei6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (ei6Var6 != ei6Var) {
                        tL_langpack_getStrings.lang_code = ei6Var6.c();
                        iy5Var = this;
                        iy5Var.M = ei6Var6;
                    } else {
                        iy5Var = this;
                        tL_langpack_getStrings.lang_code = ei6Var2.c();
                        iy5Var.M = ei6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new nz3(iy5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            ei6 ei6Var62 = ei6Var4;
            if (ei6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        ei6Var = ei6Var3;
        i = i3;
        str = null;
        ei6Var2 = null;
        ei6 ei6Var42 = null;
        while (i2 < hi6.D0().J.size()) {
        }
        ei6 ei6Var622 = ei6Var42;
        if (ei6Var2 == null) {
        }
    }

    public final void b0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = cyb.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(cyb.yi)});
        this.F.setColorFilter(cyb.p1(0.9f, getThemedColor(cyb.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = cyb.X5;
        view.setBackgroundColor(cyb.v0(null, i2, false));
        this.f.setTextColor(cyb.v0(null, cyb.k6, false));
        this.n.setTextColor(cyb.v0(null, cyb.Bi, false));
        w8 w8Var = this.n;
        int M = bm.M(24.0f);
        int v0 = cyb.v0(null, cyb.zi, false);
        w8Var.setBackground(cyb.g0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(cyb.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = cyb.v0(null, i2, false);
        if (!z) {
            Intro.a(cyb.v0(null, i2, false));
            return;
        }
        hy5 hy5Var = this.J;
        if (hy5Var != null) {
            hy5Var.postRunnable(new wb5(this, (byte) 21));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = cyb.A6;
            textView.setTextColor(cyb.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(cyb.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = o40.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131747390, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        gb9 gb9Var = new gb9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(gb9Var, h3f.e(28, 28, 17));
        m7a m7aVar = new m7a(this, context, frameLayout, (byte) 20);
        this.s = m7aVar;
        scrollView.addView(m7aVar, h3f.x(-1, -2, 51));
        db9 db9Var = new db9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = db9Var;
        db9Var.h = true;
        db9Var.a0 = true;
        db9Var.j();
        this.w.L(cyb.A0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(cyb.A0().o() ? this.w.e[0] - 1 : 0, false, false);
        gb9Var.setContentDescription(hi6.M0(cyb.A0().o() ? 2131754746 : 2131754745, null));
        gb9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new ey5(this, gb9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, h3f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, h3f.e(rv7.d3, rv7.f2, 17));
        textureView.setSurfaceTextureListener(new gy5(this, b));
        nsc nscVar = new nsc(context);
        this.d = nscVar;
        nscVar.setAdapter(new qh5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, h3f.c(-1.0f, -1));
        this.d.b(new iw(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        r9f.b(w8Var, 0.02f, 1.2f);
        this.n.setText(hi6.M0(2131744471, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, h3f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: fy5
            public final /* synthetic */ iy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                iy5 iy5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!iy5Var.E) {
                            iy5Var.E = true;
                            iy5Var.presentFragment(new ko6(), true);
                            iy5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!iy5Var.E && iy5Var.M != null) {
                            iy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            rv7.e().a(new xv0(iy5Var, deVar, b4), rv7.C4);
                            hi6.D0().d(iy5Var.M, true, false, iy5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, h3f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, h3f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: fy5
            public final /* synthetic */ iy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                iy5 iy5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!iy5Var.E) {
                            iy5Var.E = true;
                            iy5Var.presentFragment(new ko6(), true);
                            iy5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!iy5Var.E && iy5Var.M != null) {
                            iy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            rv7.e().a(new xv0(iy5Var, deVar, b4), rv7.C4);
                            hi6.D0().d(iy5Var.M, true, false, iy5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, h3f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        rv7.e().b(this, rv7.D4);
        int i = this.c;
        rv7.f(i).b(this, rv7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        hi6.D0().V0(i, true);
        a0();
        this.y = true;
        b0(false);
        return this.fragmentView;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.D4 || i == rv7.K2) {
            a0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return jaf.a(new b20(this, (byte) 8), cyb.X5, cyb.k6, cyb.J9, cyb.K9, cyb.Bi, cyb.A6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(cyb.v0(null, cyb.X5, true)) > 0.699999988079071d;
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
        lj7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, hi6.M0(2131747388, null), hi6.M0(2131747386, null), hi6.M0(2131747382, null), hi6.M0(2131747384, null), hi6.M0(2131747380, null)};
        this.H = new String[]{hi6.M0(2131747391, null), hi6.M0(2131747389, null), hi6.M0(2131747387, null), hi6.M0(2131747383, null), hi6.M0(2131747385, null), hi6.M0(2131747381, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        rv7.e().n(this, rv7.D4);
        rv7.f(this.c).n(this, rv7.K2);
        lj7.e1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = hi6.a0;
            nsc nscVar = this.d;
            if (z) {
                nscVar.setCurrentItem(6);
                this.x = 6;
            } else {
                nscVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        bm.h2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        dx3 dx3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = cyb.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(cyb.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = cyb.p1(0.9f, getThemedColor(cyb.u8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(cyb.v0(null, cyb.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(cyb.v0(null, cyb.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(cyb.v0(null, cyb.Bi, false));
                    cyb.F1(this.n.getBackground(), cyb.v0(null, cyb.zi, false), true);
                }
                int v0 = cyb.v0(null, i, false);
                db9 db9Var = this.w;
                if (db9Var != null && v0 != this.U) {
                    this.U = v0;
                    db9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(cyb.v0(null, cyb.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(cyb.v0(null, cyb.A6, false));
                        }
                    }
                }
                if (this.J == null || this.P == cyb.v0(null, cyb.X5, false)) {
                    return;
                }
                bm.r(dx3Var);
                bm.g3(dx3Var, 100L);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}

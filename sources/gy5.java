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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gy5 extends e implements kv7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public fy5 J;
    public long K;
    public boolean L;
    public ci6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final bx3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public fsc d;
    public hy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public j7a s;
    public ab9 w;
    public int x;
    public boolean y;

    public gy5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = wkc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new bx3(this, (byte) 16);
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
        ci6 ci6Var;
        int i2;
        ci6 ci6Var2;
        gy5 gy5Var;
        ci6 ci6Var3 = fi6.D0().B;
        int i3 = this.c;
        String str2 = ij7.s1(i3).v3;
        if ((str2 == null || (str2.equals("en") && fi6.D0().z.getLanguage() != null && !fi6.D0().z.getLanguage().equals("en"))) && (str2 = fi6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            ci6Var = ci6Var3;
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
            ci6Var2 = null;
            ci6 ci6Var4 = null;
            for (i2 = 0; i2 < fi6.D0().J.size(); i2++) {
                ci6 ci6Var5 = (ci6) fi6.D0().J.get(i2);
                if (ci6Var5.c.equals("en")) {
                    ci6Var2 = ci6Var5;
                }
                if (ci6Var5.c.replace("_", "-").equals(str2) || ci6Var5.c.equals(str3) || ci6Var5.c.equals(str)) {
                    ci6Var4 = ci6Var5;
                }
                if (ci6Var2 != null && ci6Var4 != null) {
                    ci6 ci6Var6 = ci6Var4;
                    if (ci6Var2 == null || ci6Var6 == null || ci6Var2 == ci6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (ci6Var6 != ci6Var) {
                        tL_langpack_getStrings.lang_code = ci6Var6.c();
                        gy5Var = this;
                        gy5Var.M = ci6Var6;
                    } else {
                        gy5Var = this;
                        tL_langpack_getStrings.lang_code = ci6Var2.c();
                        gy5Var.M = ci6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new lz3(gy5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            ci6 ci6Var62 = ci6Var4;
            if (ci6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        ci6Var = ci6Var3;
        i = i3;
        str = null;
        ci6Var2 = null;
        ci6 ci6Var42 = null;
        while (i2 < fi6.D0().J.size()) {
        }
        ci6 ci6Var622 = ci6Var42;
        if (ci6Var2 == null) {
        }
    }

    public final void b0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = vxb.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(vxb.yi)});
        this.F.setColorFilter(vxb.p1(0.9f, getThemedColor(vxb.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = vxb.X5;
        view.setBackgroundColor(vxb.v0(null, i2, false));
        this.f.setTextColor(vxb.v0(null, vxb.k6, false));
        this.n.setTextColor(vxb.v0(null, vxb.Bi, false));
        w8 w8Var = this.n;
        int M = bm.M(24.0f);
        int v0 = vxb.v0(null, vxb.zi, false);
        w8Var.setBackground(vxb.g0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = vxb.v0(null, i2, false);
        if (!z) {
            Intro.a(vxb.v0(null, i2, false));
            return;
        }
        fy5 fy5Var = this.J;
        if (fy5Var != null) {
            fy5Var.postRunnable(new ub5(this, (byte) 21));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = vxb.A6;
            textView.setTextColor(vxb.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(vxb.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = o40.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131747390, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        db9 db9Var = new db9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(db9Var, x2f.e(28, 28, 17));
        j7a j7aVar = new j7a(this, context, frameLayout, (byte) 20);
        this.s = j7aVar;
        scrollView.addView(j7aVar, x2f.x(-1, -2, 51));
        ab9 ab9Var = new ab9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = ab9Var;
        ab9Var.h = true;
        ab9Var.a0 = true;
        ab9Var.j();
        this.w.L(vxb.A0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(vxb.A0().o() ? this.w.e[0] - 1 : 0, false, false);
        db9Var.setContentDescription(fi6.M0(vxb.A0().o() ? 2131754746 : 2131754745, null));
        db9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new cy5(this, db9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, x2f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, x2f.e(ov7.d3, ov7.f2, 17));
        textureView.setSurfaceTextureListener(new ey5(this, b));
        fsc fscVar = new fsc(context);
        this.d = fscVar;
        fscVar.setAdapter(new oh5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, x2f.c(-1.0f, -1));
        this.d.b(new iw(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        h9f.b(w8Var, 0.02f, 1.2f);
        this.n.setText(fi6.M0(2131744471, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, x2f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: dy5
            public final /* synthetic */ gy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                gy5 gy5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!gy5Var.E) {
                            gy5Var.E = true;
                            gy5Var.presentFragment(new io6(), true);
                            gy5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!gy5Var.E && gy5Var.M != null) {
                            gy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            ov7.e().a(new xv0(gy5Var, deVar, b4), ov7.C4);
                            fi6.D0().d(gy5Var.M, true, false, gy5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        hy0 hy0Var = new hy0(context, this.d, 6);
        this.e = hy0Var;
        this.s.addView(hy0Var, x2f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, x2f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: dy5
            public final /* synthetic */ gy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                gy5 gy5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!gy5Var.E) {
                            gy5Var.E = true;
                            gy5Var.presentFragment(new io6(), true);
                            gy5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!gy5Var.E && gy5Var.M != null) {
                            gy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            ov7.e().a(new xv0(gy5Var, deVar, b4), ov7.C4);
                            fi6.D0().d(gy5Var.M, true, false, gy5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, x2f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ov7.e().b(this, ov7.D4);
        int i = this.c;
        ov7.f(i).b(this, ov7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        fi6.D0().V0(i, true);
        a0();
        this.y = true;
        b0(false);
        return this.fragmentView;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.D4 || i == ov7.K2) {
            a0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return z9f.a(new b20(this, (byte) 8), vxb.X5, vxb.k6, vxb.J9, vxb.K9, vxb.Bi, vxb.A6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(vxb.v0(null, vxb.X5, true)) > 0.699999988079071d;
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
        ij7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, fi6.M0(2131747388, null), fi6.M0(2131747386, null), fi6.M0(2131747382, null), fi6.M0(2131747384, null), fi6.M0(2131747380, null)};
        this.H = new String[]{fi6.M0(2131747391, null), fi6.M0(2131747389, null), fi6.M0(2131747387, null), fi6.M0(2131747383, null), fi6.M0(2131747385, null), fi6.M0(2131747381, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        ov7.e().n(this, ov7.D4);
        ov7.f(this.c).n(this, ov7.K2);
        ij7.e1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = fi6.a0;
            fsc fscVar = this.d;
            if (z) {
                fscVar.setCurrentItem(6);
                this.x = 6;
            } else {
                fscVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        bm.h2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        bx3 bx3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = vxb.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(vxb.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = vxb.p1(0.9f, getThemedColor(vxb.u8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(vxb.v0(null, vxb.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(vxb.v0(null, vxb.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(vxb.v0(null, vxb.Bi, false));
                    vxb.F1(this.n.getBackground(), vxb.v0(null, vxb.zi, false), true);
                }
                int v0 = vxb.v0(null, i, false);
                ab9 ab9Var = this.w;
                if (ab9Var != null && v0 != this.U) {
                    this.U = v0;
                    ab9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(vxb.v0(null, vxb.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(vxb.v0(null, vxb.A6, false));
                        }
                    }
                }
                if (this.J == null || this.P == vxb.v0(null, vxb.X5, false)) {
                    return;
                }
                bm.r(bx3Var);
                bm.g3(bx3Var, 100L);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}

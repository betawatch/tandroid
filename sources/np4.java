// default package

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.util.Size;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class np4 {
    public final Rect A = new Rect();
    public final Point B = new Point();
    public final int[] C = new int[2];
    public final Region D = new Region();
    public final int E;
    public boolean F;
    public boolean G;
    public final Size H;
    public Size I;
    public Size J;
    public MenuItem.OnMenuItemClickListener K;
    public final h6 L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public final /* synthetic */ pp4 Q;
    public final Context a;
    public final View b;
    public final PopupWindow c;
    public final int d;
    public final int e;
    public final RelativeLayout f;
    public final gwb g;
    public final lp4 h;
    public final FrameLayout i;
    public final View j;
    public final ip4 k;
    public final TextView l;
    public final Drawable m;
    public final Drawable n;
    public final AnimatedVectorDrawable o;
    public final AnimatedVectorDrawable p;
    public final mp4 q;
    public final kp4 r;
    public final Interpolator s;
    public final Interpolator t;
    public final Interpolator u;
    public final AnimatorSet v;
    public final AnimatorSet w;
    public final AnimatorSet x;
    public final AnimationSet y;
    public final AnimationSet z;

    public np4(pp4 pp4Var, Context context, View view) {
        float f;
        float f2;
        int i;
        int i2;
        int w0;
        this.Q = pp4Var;
        new lw3(this, (byte) 7);
        this.F = true;
        this.L = new h6(this, (byte) 6);
        this.P = -4;
        this.b = view;
        this.a = context;
        nvb nvbVar = pp4Var.n;
        int i3 = pp4Var.i;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int M = ul.M(20.0f);
        marginLayoutParams.rightMargin = M;
        marginLayoutParams.topMargin = M;
        marginLayoutParams.leftMargin = M;
        marginLayoutParams.bottomMargin = M;
        relativeLayout.setLayoutParams(marginLayoutParams);
        relativeLayout.setElevation(ul.M(1.0f));
        relativeLayout.setFocusable(true);
        relativeLayout.setFocusableInTouchMode(true);
        nm0 nm0Var = pp4Var.o;
        if (nm0Var != null) {
            lm0 c = nm0Var.c(relativeLayout, null, true);
            rm0 rm0Var = new rm0(nvbVar);
            f = 1.0f;
            f2 = 12.0f;
            rm0Var.e = new b10((byte) 18);
            rm0Var.d(687865855, 687865855);
            rm0Var.c(352321535, 352321535);
            float O = ul.O(0.6666667f);
            float O2 = ul.O(0.6666667f);
            rm0Var.f = O;
            rm0Var.h = O2;
            c.q(rm0Var);
            c.s(ul.M(12.0f));
            relativeLayout.setBackground(c);
        } else {
            f = 1.0f;
            f2 = 12.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float M2 = ul.M(12.0f);
            gradientDrawable.setCornerRadii(new float[]{M2, M2, M2, M2, M2, M2, M2, M2});
            if (i3 == 0) {
                i = svb.h5;
            } else {
                if (i3 == 2) {
                    gradientDrawable.setColor(-115203550);
                } else if (i3 == 1) {
                    i = svb.d6;
                }
                i = -1;
            }
            if (i >= 0) {
                gradientDrawable.setColor(-1);
            }
            relativeLayout.setBackground(gradientDrawable);
            if (i >= 0) {
                qwb.x(relativeLayout, gradientDrawable, i, nvbVar, PorterDuff.Mode.SRC_IN);
            }
        }
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        relativeLayout.setClipToOutline(true);
        this.f = relativeLayout;
        h7 h7Var = new h7(relativeLayout.getContext());
        PopupWindow popupWindow = new PopupWindow(h7Var);
        popupWindow.setClippingEnabled(false);
        popupWindow.setAnimationStyle(0);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setSplitTouchEnabled(true);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        h7Var.addView(relativeLayout);
        this.c = popupWindow;
        this.d = ul.M(16.0f);
        this.e = ul.M(8.0f);
        this.E = ul.M(48.0f);
        int M3 = ul.M(8.0f);
        this.r = new kp4();
        this.s = AnimationUtils.loadInterpolator(context, R.interpolator.fast_out_slow_in);
        this.t = AnimationUtils.loadInterpolator(context, R.interpolator.linear_out_slow_in);
        this.u = AnimationUtils.loadInterpolator(context, R.interpolator.fast_out_linear_in);
        Drawable mutate = context.getDrawable(org.telegram.messenger.beta.R.drawable.ft_avd_tooverflow).mutate();
        this.m = mutate;
        mutate.setAutoMirrored(true);
        Drawable mutate2 = context.getDrawable(org.telegram.messenger.beta.R.drawable.ft_avd_toarrow).mutate();
        this.n = mutate2;
        mutate2.setAutoMirrored(true);
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) context.getDrawable(org.telegram.messenger.beta.R.drawable.ft_avd_toarrow_animation).mutate();
        this.o = animatedVectorDrawable;
        animatedVectorDrawable.setAutoMirrored(true);
        AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) context.getDrawable(org.telegram.messenger.beta.R.drawable.ft_avd_tooverflow_animation).mutate();
        this.p = animatedVectorDrawable2;
        animatedVectorDrawable2.setAutoMirrored(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i = frameLayout;
        ip4 ip4Var = new ip4(this, context);
        this.k = ip4Var;
        ip4Var.setLayoutParams(new ViewGroup.LayoutParams(ul.M(56.0f), ul.M(48.0f)));
        ip4Var.setPaddingRelative(ul.M(16.0f), ul.M(f2), ul.M(16.0f), ul.M(f2));
        ip4Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ip4Var.setImageDrawable(mutate2);
        TextView textView = new TextView(context);
        this.l = textView;
        xg4.u(16.0f, 2131753741, 1, textView, null);
        textView.setAlpha(0.0f);
        View view2 = new View(context);
        this.j = view2;
        if (i3 == 0) {
            int i4 = svb.j5;
            int w02 = svb.w0(i4, nvbVar);
            int i5 = svb.i6;
            i2 = M3;
            kg0 f0 = svb.f0(svb.w0(i5, nvbVar), 1, -1);
            mwb M4 = qwb.M(i5);
            ip4Var.setBackground(f0);
            qwb.j(ip4Var, f0, null, M4, nvbVar);
            kg0 f02 = svb.f0(svb.w0(i5, nvbVar), 2, -1);
            mwb M5 = qwb.M(i5);
            frameLayout.setBackground(f02);
            qwb.j(frameLayout, f02, null, M5, nvbVar);
            qwb.i(view2, qwb.K(0.4f, i4), nvbVar);
            w0 = w02;
        } else {
            i2 = M3;
            if (i3 == 2) {
                ip4Var.setBackground(svb.f0(553648127, 1, -1));
                frameLayout.setBackground(svb.f0(553648127, 2, -1));
                view2.setBackgroundColor(553648127);
                w0 = -328966;
            } else {
                w0 = svb.w0(svb.G6, nvbVar);
                int i6 = svb.i6;
                kg0 f03 = svb.f0(svb.w0(i6, nvbVar), 1, -1);
                mwb M6 = qwb.M(i6);
                ip4Var.setBackground(f03);
                qwb.j(ip4Var, f03, null, M6, nvbVar);
                kg0 f04 = svb.f0(svb.w0(i6, nvbVar), 2, -1);
                mwb M7 = qwb.M(i6);
                frameLayout.setBackground(f04);
                qwb.j(frameLayout, f04, null, M7, nvbVar);
                qwb.h(svb.d7, nvbVar, view2);
            }
        }
        mutate2.setTint(w0);
        mutate.setTint(w0);
        animatedVectorDrawable.setTint(w0);
        animatedVectorDrawable2.setTint(w0);
        textView.setTextColor(w0);
        if (i3 != 2) {
            int i7 = i3 == 0 ? svb.j5 : svb.G6;
            qwb.X(textView, i7, nvbVar);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            qwb.x(ip4Var, mutate2, i7, nvbVar, mode);
            qwb.x(ip4Var, mutate, i7, nvbVar, mode);
            qwb.x(ip4Var, animatedVectorDrawable, i7, nvbVar, mode);
            qwb.x(ip4Var, animatedVectorDrawable2, i7, nvbVar, mode);
        }
        ip4Var.setOnClickListener(new dp4(this, (byte) 2));
        frameLayout.addView(ip4Var, n0f.e(-2, -2, 19));
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 19, 56.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.addView(view2, n0f.a(-1.0f, f / ul.p, 55));
        ip4Var.measure(0, 0);
        this.H = new Size(ip4Var.getMeasuredWidth(), ip4Var.getMeasuredHeight());
        this.g = new gwb((byte) 6, context, this);
        this.q = new mp4(this, context, i2);
        final lp4 lp4Var = new lp4(this);
        lp4Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        lp4Var.setDivider(null);
        lp4Var.setDividerHeight(0);
        hp4 hp4Var = new hp4(this, context);
        lp4Var.setPadding(0, ul.M(4.0f), 0, ul.M(2.0f));
        lp4Var.setClipToPadding(false);
        lp4Var.setAdapter((ListAdapter) hp4Var);
        lp4Var.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ep4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view3, int i8, long j) {
                MenuItem menuItem = (MenuItem) lp4Var.getAdapter().getItem(i8);
                np4 np4Var = np4.this;
                pp4 pp4Var2 = np4Var.Q;
                if (pp4Var2.j == null || !pp4.r.contains(Integer.valueOf(menuItem.getItemId()))) {
                    MenuItem.OnMenuItemClickListener onMenuItemClickListener = np4Var.K;
                    if (onMenuItemClickListener != null) {
                        onMenuItemClickListener.onMenuItemClick(menuItem);
                        return;
                    }
                    return;
                }
                int i9 = -np4Var.P;
                np4Var.P = i9;
                ul.C3(i9, view3, null);
                by0.E.a();
                pp4Var2.j.run();
            }
        });
        this.h = lp4Var;
        byte b = 1;
        ae aeVar = new ae(this, b);
        AnimationSet animationSet = new AnimationSet(true);
        this.y = animationSet;
        animationSet.setAnimationListener(aeVar);
        AnimationSet animationSet2 = new AnimationSet(true);
        this.z = animationSet2;
        animationSet2.setAnimationListener(aeVar);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(relativeLayout, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L));
        this.v = animatorSet;
        this.w = pp4.a(relativeLayout, yt7.f2, new jp4(this, (byte) 0));
        this.x = pp4.a(relativeLayout, 0, new jp4(this, b));
    }

    public static void l(View view, int i, int i2) {
        view.setMinimumWidth(i);
        view.setMinimumHeight(i2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(0, 0);
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void m(View view, Size size) {
        l(view, size.getWidth(), size.getHeight());
    }

    public final int a(int i) {
        int max = Math.max(2, i);
        lp4 lp4Var = this.h;
        int min = Math.min(4, Math.min(max, lp4Var.getCount()));
        int count = lp4Var.getCount();
        int i2 = this.E;
        return this.H.getHeight() + (min * i2) + (min < count ? (int) (i2 * 0.5f) : 0);
    }

    public final void b() {
        this.f.clearAnimation();
        this.g.animate().cancel();
        this.h.animate().cancel();
        this.o.stop();
        this.p.stop();
    }

    public final int c() {
        int i = this.O;
        return i < 150 ? yt7.d3 : i > 300 ? yt7.W4 : yt7.Y3;
    }

    public final boolean d() {
        AnimationSet animationSet = this.y;
        boolean z = animationSet.hasStarted() && !animationSet.hasEnded();
        AnimationSet animationSet2 = this.z;
        return z || (animationSet2.hasStarted() && !animationSet2.hasEnded());
    }

    public final boolean e() {
        return (this.F || this.G) ? false : true;
    }

    public final void f() {
        boolean z = this.N;
        Interpolator interpolator = this.t;
        lp4 lp4Var = this.h;
        gwb gwbVar = this.g;
        kp4 kp4Var = this.r;
        Interpolator interpolator2 = this.s;
        FrameLayout frameLayout = this.i;
        RelativeLayout relativeLayout = this.f;
        ip4 ip4Var = this.k;
        if (z) {
            AnimatedVectorDrawable animatedVectorDrawable = this.p;
            ip4Var.setImageDrawable(animatedVectorDrawable);
            animatedVectorDrawable.start();
            int width = this.J.getWidth();
            int width2 = relativeLayout.getWidth();
            float x = relativeLayout.getX();
            fp4 fp4Var = new fp4(this, width, width2, x, relativeLayout.getWidth() + x, (byte) 3);
            byte b = 0;
            fp4 fp4Var2 = new fp4(this, this.J.getHeight(), relativeLayout.getHeight(), relativeLayout.getY() + relativeLayout.getHeight(), b);
            float x2 = frameLayout.getX();
            gp4 gp4Var = new gp4(this, x2, (width2 + x2) - ip4Var.getWidth(), width2, b);
            fp4Var.setInterpolator(interpolator2);
            fp4Var.setDuration(c());
            fp4Var2.setInterpolator(kp4Var);
            fp4Var2.setDuration(c());
            gp4Var.setInterpolator(interpolator2);
            gp4Var.setDuration(c());
            AnimationSet animationSet = this.z;
            animationSet.getAnimations().clear();
            animationSet.addAnimation(fp4Var);
            animationSet.addAnimation(fp4Var2);
            animationSet.addAnimation(gp4Var);
            relativeLayout.startAnimation(animationSet);
            this.N = false;
            n();
            gwbVar.animate().alpha(1.0f).withLayer().setInterpolator(this.u).setDuration(100L).start();
            lp4Var.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(150L).start();
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable2 = this.o;
        ip4Var.setImageDrawable(animatedVectorDrawable2);
        animatedVectorDrawable2.start();
        int width3 = this.I.getWidth();
        int height = this.I.getHeight();
        int width4 = relativeLayout.getWidth();
        int height2 = relativeLayout.getHeight();
        float y = relativeLayout.getY();
        float x3 = relativeLayout.getX();
        fp4 fp4Var3 = new fp4(this, width3, width4, x3, x3 + relativeLayout.getWidth(), (byte) 1);
        fp4 fp4Var4 = new fp4(this, height, height2, y, (byte) 2);
        float x4 = frameLayout.getX();
        gp4 gp4Var2 = new gp4(this, x4, ip4Var.getWidth() + (x4 - width3), width4, (byte) 1);
        fp4Var3.setInterpolator(kp4Var);
        fp4Var3.setDuration(c());
        fp4Var4.setInterpolator(interpolator2);
        fp4Var4.setDuration(c());
        gp4Var2.setInterpolator(interpolator2);
        gp4Var2.setDuration(c());
        AnimationSet animationSet2 = this.y;
        animationSet2.getAnimations().clear();
        animationSet2.addAnimation(fp4Var3);
        animationSet2.addAnimation(fp4Var4);
        animationSet2.addAnimation(gp4Var2);
        relativeLayout.startAnimation(animationSet2);
        this.N = true;
        n();
        gwbVar.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(250L).start();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.width = lp4Var.getWidth();
        frameLayout.setLayoutParams(layoutParams);
        lp4Var.setAlpha(1.0f);
    }

    public final void g() {
        if (this.M) {
            RelativeLayout relativeLayout = this.f;
            this.g.setY(relativeLayout.getHeight() - this.J.getHeight());
            int height = relativeLayout.getHeight();
            this.i.setY(height - r2.getHeight());
            this.h.setY(relativeLayout.getHeight() - this.I.getHeight());
        }
    }

    public final void h() {
        RelativeLayout relativeLayout = this.f;
        relativeLayout.removeAllViews();
        if (this.I != null) {
            relativeLayout.addView(this.h);
        }
        relativeLayout.addView(this.g);
        if (this.I != null) {
            relativeLayout.addView(this.i);
        }
        k();
        j();
    }

    public final void i(Rect rect) {
        View view = this.b;
        Rect rect2 = this.A;
        view.getWindowVisibleDisplayFrame(rect2);
        int centerX = rect.centerX();
        PopupWindow popupWindow = this.c;
        int min = Math.min(centerX - (popupWindow.getWidth() / 2), rect2.right - popupWindow.getWidth());
        int i = rect.top;
        int i2 = rect2.top;
        int i3 = i - i2;
        int i4 = rect2.bottom;
        int i5 = rect.bottom;
        int i6 = i4 - i5;
        int i7 = this.e;
        int i8 = i7 << 1;
        int i9 = this.E;
        int i10 = i9 + i8;
        if (this.I != null) {
            int a = a(2) + i8;
            int i11 = (rect2.bottom - rect.top) + i10;
            int i12 = (rect.bottom - rect2.top) + i10;
            if (i3 >= a) {
                o(i3 - i8);
                i5 = rect.top - popupWindow.getHeight();
                this.M = true;
            } else if (i3 >= i10 && i11 >= a) {
                o(i11 - i8);
                i5 = rect.top - i10;
                this.M = false;
            } else if (i6 >= a) {
                o(i6 - i8);
                i5 = rect.bottom;
                this.M = false;
            } else if (i6 < i10 || rect2.height() < a) {
                o(rect2.height() - i8);
                i5 = rect2.top;
                this.M = false;
            } else {
                o(i12 - i8);
                i5 = (rect.bottom + i10) - popupWindow.getHeight();
                this.M = true;
            }
        } else if (i3 >= i10) {
            i5 = i - i10;
        } else if (i6 < i10) {
            i5 = i6 >= i9 ? i5 - i7 : Math.max(i2, i - i10);
        }
        View rootView = view.getRootView();
        int[] iArr = this.C;
        rootView.getLocationOnScreen(iArr);
        int i13 = iArr[0];
        int i14 = iArr[1];
        view.getRootView().getLocationInWindow(iArr);
        this.B.set(Math.max(0, min - (i13 - iArr[0])), Math.max(0, i5 - (i14 - iArr[1])));
    }

    public final void j() {
        int width;
        int height;
        if (this.N) {
            width = this.I.getWidth();
            height = this.I.getHeight();
        } else {
            width = this.J.getWidth();
            height = this.J.getHeight();
        }
        RelativeLayout relativeLayout = this.f;
        this.D.set((int) relativeLayout.getX(), (int) relativeLayout.getY(), ((int) relativeLayout.getX()) + width, ((int) relativeLayout.getY()) + height);
    }

    public final void k() {
        FrameLayout frameLayout = this.i;
        frameLayout.setEnabled(true);
        lp4 lp4Var = this.h;
        lp4Var.awakenScrollBars();
        boolean z = this.N;
        PopupWindow popupWindow = this.c;
        ip4 ip4Var = this.k;
        int i = this.d;
        Size size = this.H;
        int i2 = this.e;
        RelativeLayout relativeLayout = this.f;
        gwb gwbVar = this.g;
        if (z) {
            m(relativeLayout, this.I);
            gwbVar.setAlpha(0.0f);
            gwbVar.setVisibility(4);
            lp4Var.setAlpha(1.0f);
            lp4Var.setVisibility(0);
            ip4Var.setImageDrawable(this.m);
            frameLayout.setContentDescription(fg6.M0(2131754834, null));
            relativeLayout.setX((popupWindow.getWidth() - r3.getWidth()) - i);
            gwbVar.setX(-relativeLayout.getX());
            frameLayout.setX(0.0f);
            lp4Var.setX(0.0f);
            if (this.M) {
                relativeLayout.setY(i2);
                gwbVar.setY(r3.getHeight() - relativeLayout.getHeight());
                frameLayout.setY(r3.getHeight() - size.getHeight());
                lp4Var.setY(0.0f);
                return;
            }
            relativeLayout.setY(i2);
            gwbVar.setY(0.0f);
            frameLayout.setY(0.0f);
            lp4Var.setY(size.getHeight());
            return;
        }
        m(relativeLayout, this.J);
        gwbVar.setAlpha(1.0f);
        gwbVar.setVisibility(0);
        lp4Var.setAlpha(0.0f);
        lp4Var.setVisibility(4);
        ip4Var.setImageDrawable(this.n);
        frameLayout.setContentDescription(fg6.M0(2131754834, null));
        if (this.I == null) {
            relativeLayout.setX(i);
            relativeLayout.setY(i2);
            gwbVar.setX(0.0f);
            gwbVar.setY(0.0f);
            return;
        }
        relativeLayout.setX((popupWindow.getWidth() - r3.getWidth()) - i);
        gwbVar.setX(0.0f);
        frameLayout.setX(r3.getWidth() - size.getWidth());
        lp4Var.setX(r3.getWidth() - this.I.getWidth());
        if (this.M) {
            relativeLayout.setY((this.I.getHeight() + i2) - r3.getHeight());
            gwbVar.setY(0.0f);
            frameLayout.setY(0.0f);
            lp4Var.setY(r3.getHeight() - this.I.getHeight());
            return;
        }
        relativeLayout.setY(i2);
        gwbVar.setY(0.0f);
        frameLayout.setY(0.0f);
        lp4Var.setY(size.getHeight());
    }

    public final void n() {
        boolean z = this.N;
        ip4 ip4Var = this.k;
        FrameLayout frameLayout = this.i;
        if (z) {
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(new dp4(this, (byte) 0));
            ip4Var.setClickable(false);
            ip4Var.setOnClickListener(null);
            return;
        }
        frameLayout.setClickable(false);
        frameLayout.setOnClickListener(null);
        ip4Var.setClickable(true);
        ip4Var.setOnClickListener(new dp4(this, (byte) 1));
    }

    public final void o(int i) {
        if (this.I != null) {
            int a = a((i - this.H.getHeight()) / this.E);
            if (this.I.getHeight() != a) {
                this.I = new Size(this.I.getWidth(), a);
            }
            m(this.h, this.I);
            boolean z = this.N;
            RelativeLayout relativeLayout = this.f;
            if (z) {
                m(relativeLayout, this.I);
                if (this.M) {
                    float height = this.I.getHeight() - a;
                    relativeLayout.setY(relativeLayout.getY() + height);
                    FrameLayout frameLayout = this.i;
                    frameLayout.setY(frameLayout.getY() - height);
                }
            } else {
                m(relativeLayout, this.J);
            }
            p();
        }
    }

    public final void p() {
        int i;
        Size size = this.J;
        int i2 = 0;
        if (size != null) {
            i2 = Math.max(0, size.getWidth());
            i = Math.max(0, this.J.getHeight());
        } else {
            i = 0;
        }
        Size size2 = this.I;
        if (size2 != null) {
            i2 = Math.max(i2, size2.getWidth());
            i = Math.max(i, this.I.getHeight());
        }
        int i3 = i2 + (this.d << 1);
        PopupWindow popupWindow = this.c;
        popupWindow.setWidth(i3);
        popupWindow.setHeight(i + (this.e << 1));
        Size size3 = this.J;
        if (size3 == null || this.I == null) {
            return;
        }
        int width = size3.getWidth() - this.I.getWidth();
        int height = this.I.getHeight() - this.J.getHeight();
        this.O = (int) (Math.sqrt((height * height) + (width * width)) / this.f.getContext().getResources().getDisplayMetrics().density);
    }
}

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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class au4 {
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
    public final /* synthetic */ cu4 Q;
    public final Context a;
    public final View b;
    public final PopupWindow c;
    public final int d;
    public final int e;
    public final RelativeLayout f;
    public final y6c g;
    public final yt4 h;
    public final FrameLayout i;
    public final View j;
    public final vt4 k;
    public final TextView l;
    public final Drawable m;
    public final Drawable n;
    public final AnimatedVectorDrawable o;
    public final AnimatedVectorDrawable p;
    public final zt4 q;
    public final xt4 r;
    public final Interpolator s;
    public final Interpolator t;
    public final Interpolator u;
    public final AnimatorSet v;
    public final AnimatorSet w;
    public final AnimatorSet x;
    public final AnimationSet y;
    public final AnimationSet z;

    public au4(cu4 cu4Var, Context context, View view) {
        float f;
        float f2;
        int i;
        int i2;
        int u0;
        this.Q = cu4Var;
        new rz3(this, (byte) 7);
        this.F = true;
        this.L = new h6(this, (byte) 6);
        this.P = -4;
        this.b = view;
        this.a = context;
        f6c f6cVar = cu4Var.n;
        int i3 = cu4Var.i;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int M = cm.M(20.0f);
        marginLayoutParams.rightMargin = M;
        marginLayoutParams.topMargin = M;
        marginLayoutParams.leftMargin = M;
        marginLayoutParams.bottomMargin = M;
        relativeLayout.setLayoutParams(marginLayoutParams);
        relativeLayout.setElevation(cm.M(1.0f));
        relativeLayout.setFocusable(true);
        relativeLayout.setFocusableInTouchMode(true);
        jn0 jn0Var = cu4Var.o;
        if (jn0Var != null) {
            hn0 c = jn0Var.c(relativeLayout, null, true);
            nn0 nn0Var = new nn0(f6cVar);
            f = 1.0f;
            f2 = 12.0f;
            nn0Var.e = new xz((byte) 20);
            nn0Var.d(687865855, 687865855);
            nn0Var.c(352321535, 352321535);
            float O = cm.O(0.6666667f);
            float O2 = cm.O(0.6666667f);
            nn0Var.f = O;
            nn0Var.h = O2;
            c.q(nn0Var);
            c.s(cm.M(12.0f));
            relativeLayout.setBackground(c);
        } else {
            f = 1.0f;
            f2 = 12.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float M2 = cm.M(12.0f);
            gradientDrawable.setCornerRadii(new float[]{M2, M2, M2, M2, M2, M2, M2, M2});
            if (i3 == 0) {
                i = j6c.b5;
            } else {
                if (i3 == 2) {
                    gradientDrawable.setColor(-115203550);
                } else if (i3 == 1) {
                    i = j6c.X5;
                }
                i = -1;
            }
            if (i >= 0) {
                gradientDrawable.setColor(-1);
            }
            relativeLayout.setBackground(gradientDrawable);
            if (i >= 0) {
                m7c.x(relativeLayout, gradientDrawable, i, f6cVar, PorterDuff.Mode.SRC_IN);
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
        this.d = cm.M(16.0f);
        this.e = cm.M(8.0f);
        this.E = cm.M(48.0f);
        int M3 = cm.M(8.0f);
        this.r = new xt4();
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
        vt4 vt4Var = new vt4(this, context);
        this.k = vt4Var;
        vt4Var.setLayoutParams(new ViewGroup.LayoutParams(cm.M(56.0f), cm.M(48.0f)));
        vt4Var.setPaddingRelative(cm.M(16.0f), cm.M(f2), cm.M(16.0f), cm.M(f2));
        vt4Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        vt4Var.setImageDrawable(mutate2);
        TextView textView = new TextView(context);
        this.l = textView;
        nk4.u(16.0f, 2131753742, 1, textView, null);
        textView.setAlpha(0.0f);
        View view2 = new View(context);
        this.j = view2;
        if (i3 == 0) {
            int i4 = j6c.d5;
            int u02 = j6c.u0(i4, f6cVar);
            int i5 = j6c.c6;
            i2 = M3;
            w2a c0 = j6c.c0(j6c.u0(i5, f6cVar), 1, -1);
            i7c M4 = m7c.M(i5);
            vt4Var.setBackground(c0);
            m7c.j(vt4Var, c0, null, M4, f6cVar);
            w2a c02 = j6c.c0(j6c.u0(i5, f6cVar), 2, -1);
            i7c M5 = m7c.M(i5);
            frameLayout.setBackground(c02);
            m7c.j(frameLayout, c02, null, M5, f6cVar);
            m7c.i(view2, m7c.K(0.4f, i4), f6cVar);
            u0 = u02;
        } else {
            i2 = M3;
            if (i3 == 2) {
                vt4Var.setBackground(j6c.c0(553648127, 1, -1));
                frameLayout.setBackground(j6c.c0(553648127, 2, -1));
                view2.setBackgroundColor(553648127);
                u0 = -328966;
            } else {
                u0 = j6c.u0(j6c.A6, f6cVar);
                int i6 = j6c.c6;
                w2a c03 = j6c.c0(j6c.u0(i6, f6cVar), 1, -1);
                i7c M6 = m7c.M(i6);
                vt4Var.setBackground(c03);
                m7c.j(vt4Var, c03, null, M6, f6cVar);
                w2a c04 = j6c.c0(j6c.u0(i6, f6cVar), 2, -1);
                i7c M7 = m7c.M(i6);
                frameLayout.setBackground(c04);
                m7c.j(frameLayout, c04, null, M7, f6cVar);
                m7c.h(j6c.X6, f6cVar, view2);
            }
        }
        mutate2.setTint(u0);
        mutate.setTint(u0);
        animatedVectorDrawable.setTint(u0);
        animatedVectorDrawable2.setTint(u0);
        textView.setTextColor(u0);
        if (i3 != 2) {
            int i7 = i3 == 0 ? j6c.d5 : j6c.A6;
            m7c.X(textView, i7, f6cVar);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            m7c.x(vt4Var, mutate2, i7, f6cVar, mode);
            m7c.x(vt4Var, mutate, i7, f6cVar, mode);
            m7c.x(vt4Var, animatedVectorDrawable, i7, f6cVar, mode);
            m7c.x(vt4Var, animatedVectorDrawable2, i7, f6cVar, mode);
        }
        vt4Var.setOnClickListener(new qt4(this, (byte) 2));
        frameLayout.addView(vt4Var, zdf.e(-2, -2, 19));
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 19, 56.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.addView(view2, zdf.a(-1.0f, f / cm.p, 55));
        vt4Var.measure(0, 0);
        this.H = new Size(vt4Var.getMeasuredWidth(), vt4Var.getMeasuredHeight());
        this.g = new y6c((byte) 6, context, this);
        this.q = new zt4(this, context, i2);
        final yt4 yt4Var = new yt4(this);
        yt4Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        yt4Var.setDivider(null);
        yt4Var.setDividerHeight(0);
        ut4 ut4Var = new ut4(this, context);
        yt4Var.setPadding(0, cm.M(4.0f), 0, cm.M(2.0f));
        yt4Var.setClipToPadding(false);
        yt4Var.setAdapter((ListAdapter) ut4Var);
        yt4Var.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: rt4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view3, int i8, long j) {
                MenuItem menuItem = (MenuItem) yt4Var.getAdapter().getItem(i8);
                au4 au4Var = au4.this;
                cu4 cu4Var2 = au4Var.Q;
                if (cu4Var2.j == null || !cu4.r.contains(Integer.valueOf(menuItem.getItemId()))) {
                    MenuItem.OnMenuItemClickListener onMenuItemClickListener = au4Var.K;
                    if (onMenuItemClickListener != null) {
                        onMenuItemClickListener.onMenuItemClick(menuItem);
                        return;
                    }
                    return;
                }
                int i9 = -au4Var.P;
                au4Var.P = i9;
                cm.D3(i9, view3, null);
                uy0.H.a();
                cu4Var2.j.run();
            }
        });
        this.h = yt4Var;
        byte b = 1;
        ie ieVar = new ie(this, b);
        AnimationSet animationSet = new AnimationSet(true);
        this.y = animationSet;
        animationSet.setAnimationListener(ieVar);
        AnimationSet animationSet2 = new AnimationSet(true);
        this.z = animationSet2;
        animationSet2.setAnimationListener(ieVar);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(relativeLayout, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L));
        this.v = animatorSet;
        this.w = cu4.a(relativeLayout, v18.f2, new wt4(this, (byte) 0));
        this.x = cu4.a(relativeLayout, 0, new wt4(this, b));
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
        yt4 yt4Var = this.h;
        int min = Math.min(4, Math.min(max, yt4Var.getCount()));
        int count = yt4Var.getCount();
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
        return i < 150 ? v18.d3 : i > 300 ? v18.W4 : v18.Y3;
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
        yt4 yt4Var = this.h;
        y6c y6cVar = this.g;
        xt4 xt4Var = this.r;
        Interpolator interpolator2 = this.s;
        FrameLayout frameLayout = this.i;
        RelativeLayout relativeLayout = this.f;
        vt4 vt4Var = this.k;
        if (z) {
            AnimatedVectorDrawable animatedVectorDrawable = this.p;
            vt4Var.setImageDrawable(animatedVectorDrawable);
            animatedVectorDrawable.start();
            int width = this.J.getWidth();
            int width2 = relativeLayout.getWidth();
            float x = relativeLayout.getX();
            st4 st4Var = new st4(this, width, width2, x, relativeLayout.getWidth() + x, (byte) 3);
            byte b = 0;
            st4 st4Var2 = new st4(this, this.J.getHeight(), relativeLayout.getHeight(), relativeLayout.getY() + relativeLayout.getHeight(), b);
            float x2 = frameLayout.getX();
            tt4 tt4Var = new tt4(this, x2, (width2 + x2) - vt4Var.getWidth(), width2, b);
            st4Var.setInterpolator(interpolator2);
            st4Var.setDuration(c());
            st4Var2.setInterpolator(xt4Var);
            st4Var2.setDuration(c());
            tt4Var.setInterpolator(interpolator2);
            tt4Var.setDuration(c());
            AnimationSet animationSet = this.z;
            animationSet.getAnimations().clear();
            animationSet.addAnimation(st4Var);
            animationSet.addAnimation(st4Var2);
            animationSet.addAnimation(tt4Var);
            relativeLayout.startAnimation(animationSet);
            this.N = false;
            n();
            y6cVar.animate().alpha(1.0f).withLayer().setInterpolator(this.u).setDuration(100L).start();
            yt4Var.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(150L).start();
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable2 = this.o;
        vt4Var.setImageDrawable(animatedVectorDrawable2);
        animatedVectorDrawable2.start();
        int width3 = this.I.getWidth();
        int height = this.I.getHeight();
        int width4 = relativeLayout.getWidth();
        int height2 = relativeLayout.getHeight();
        float y = relativeLayout.getY();
        float x3 = relativeLayout.getX();
        st4 st4Var3 = new st4(this, width3, width4, x3, x3 + relativeLayout.getWidth(), (byte) 1);
        st4 st4Var4 = new st4(this, height, height2, y, (byte) 2);
        float x4 = frameLayout.getX();
        tt4 tt4Var2 = new tt4(this, x4, vt4Var.getWidth() + (x4 - width3), width4, (byte) 1);
        st4Var3.setInterpolator(xt4Var);
        st4Var3.setDuration(c());
        st4Var4.setInterpolator(interpolator2);
        st4Var4.setDuration(c());
        tt4Var2.setInterpolator(interpolator2);
        tt4Var2.setDuration(c());
        AnimationSet animationSet2 = this.y;
        animationSet2.getAnimations().clear();
        animationSet2.addAnimation(st4Var3);
        animationSet2.addAnimation(st4Var4);
        animationSet2.addAnimation(tt4Var2);
        relativeLayout.startAnimation(animationSet2);
        this.N = true;
        n();
        y6cVar.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(250L).start();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.width = yt4Var.getWidth();
        frameLayout.setLayoutParams(layoutParams);
        yt4Var.setAlpha(1.0f);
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
        yt4 yt4Var = this.h;
        yt4Var.awakenScrollBars();
        boolean z = this.N;
        PopupWindow popupWindow = this.c;
        vt4 vt4Var = this.k;
        int i = this.d;
        Size size = this.H;
        int i2 = this.e;
        RelativeLayout relativeLayout = this.f;
        y6c y6cVar = this.g;
        if (z) {
            m(relativeLayout, this.I);
            y6cVar.setAlpha(0.0f);
            y6cVar.setVisibility(4);
            yt4Var.setAlpha(1.0f);
            yt4Var.setVisibility(0);
            vt4Var.setImageDrawable(this.m);
            frameLayout.setContentDescription(on6.M0(2131754834, null));
            relativeLayout.setX((popupWindow.getWidth() - r3.getWidth()) - i);
            y6cVar.setX(-relativeLayout.getX());
            frameLayout.setX(0.0f);
            yt4Var.setX(0.0f);
            if (this.M) {
                relativeLayout.setY(i2);
                y6cVar.setY(r3.getHeight() - relativeLayout.getHeight());
                frameLayout.setY(r3.getHeight() - size.getHeight());
                yt4Var.setY(0.0f);
                return;
            }
            relativeLayout.setY(i2);
            y6cVar.setY(0.0f);
            frameLayout.setY(0.0f);
            yt4Var.setY(size.getHeight());
            return;
        }
        m(relativeLayout, this.J);
        y6cVar.setAlpha(1.0f);
        y6cVar.setVisibility(0);
        yt4Var.setAlpha(0.0f);
        yt4Var.setVisibility(4);
        vt4Var.setImageDrawable(this.n);
        frameLayout.setContentDescription(on6.M0(2131754834, null));
        if (this.I == null) {
            relativeLayout.setX(i);
            relativeLayout.setY(i2);
            y6cVar.setX(0.0f);
            y6cVar.setY(0.0f);
            return;
        }
        relativeLayout.setX((popupWindow.getWidth() - r3.getWidth()) - i);
        y6cVar.setX(0.0f);
        frameLayout.setX(r3.getWidth() - size.getWidth());
        yt4Var.setX(r3.getWidth() - this.I.getWidth());
        if (this.M) {
            relativeLayout.setY((this.I.getHeight() + i2) - r3.getHeight());
            y6cVar.setY(0.0f);
            frameLayout.setY(0.0f);
            yt4Var.setY(r3.getHeight() - this.I.getHeight());
            return;
        }
        relativeLayout.setY(i2);
        y6cVar.setY(0.0f);
        frameLayout.setY(0.0f);
        yt4Var.setY(size.getHeight());
    }

    public final void n() {
        boolean z = this.N;
        vt4 vt4Var = this.k;
        FrameLayout frameLayout = this.i;
        if (z) {
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(new qt4(this, (byte) 0));
            vt4Var.setClickable(false);
            vt4Var.setOnClickListener(null);
            return;
        }
        frameLayout.setClickable(false);
        frameLayout.setOnClickListener(null);
        vt4Var.setClickable(true);
        vt4Var.setOnClickListener(new qt4(this, (byte) 1));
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

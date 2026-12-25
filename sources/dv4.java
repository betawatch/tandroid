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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dv4 {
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
    public final /* synthetic */ fv4 Q;
    public final Context a;
    public final View b;
    public final PopupWindow c;
    public final int d;
    public final int e;
    public final RelativeLayout f;
    public final r7c g;
    public final bv4 h;
    public final FrameLayout i;
    public final View j;
    public final yu4 k;
    public final TextView l;
    public final Drawable m;
    public final Drawable n;
    public final AnimatedVectorDrawable o;
    public final AnimatedVectorDrawable p;
    public final cv4 q;
    public final av4 r;
    public final Interpolator s;
    public final Interpolator t;
    public final Interpolator u;
    public final AnimatorSet v;
    public final AnimatorSet w;
    public final AnimatorSet x;
    public final AnimationSet y;
    public final AnimationSet z;

    public dv4(fv4 fv4Var, Context context, View view) {
        float f;
        float f2;
        int i;
        int i2;
        int u0;
        this.Q = fv4Var;
        new x04(this, (byte) 7);
        this.F = true;
        this.L = new h6(this, (byte) 6);
        this.P = -4;
        this.b = view;
        this.a = context;
        z6c z6cVar = fv4Var.n;
        int i3 = fv4Var.i;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int M = cn.M(20.0f);
        marginLayoutParams.rightMargin = M;
        marginLayoutParams.topMargin = M;
        marginLayoutParams.leftMargin = M;
        marginLayoutParams.bottomMargin = M;
        relativeLayout.setLayoutParams(marginLayoutParams);
        relativeLayout.setElevation(cn.M(1.0f));
        relativeLayout.setFocusable(true);
        relativeLayout.setFocusableInTouchMode(true);
        jo0 jo0Var = fv4Var.o;
        if (jo0Var != null) {
            ho0 c = jo0Var.c(relativeLayout, null, true);
            mo0 mo0Var = new mo0(z6cVar);
            f = 1.0f;
            f2 = 12.0f;
            mo0Var.e = new a00((byte) 21);
            mo0Var.f(687865855, 687865855);
            mo0Var.e(352321535, 352321535);
            float O = cn.O(0.6666667f);
            float O2 = cn.O(0.6666667f);
            mo0Var.f = O;
            mo0Var.h = O2;
            c.q(mo0Var);
            c.s(cn.M(12.0f));
            relativeLayout.setBackground(c);
        } else {
            f = 1.0f;
            f2 = 12.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float M2 = cn.M(12.0f);
            gradientDrawable.setCornerRadii(new float[]{M2, M2, M2, M2, M2, M2, M2, M2});
            if (i3 == 0) {
                i = d7c.b5;
            } else {
                if (i3 == 2) {
                    gradientDrawable.setColor(-115203550);
                } else if (i3 == 1) {
                    i = d7c.X5;
                }
                i = -1;
            }
            if (i >= 0) {
                gradientDrawable.setColor(-1);
            }
            relativeLayout.setBackground(gradientDrawable);
            if (i >= 0) {
                f8c.x(relativeLayout, gradientDrawable, i, z6cVar, PorterDuff.Mode.SRC_IN);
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
        this.d = cn.M(16.0f);
        this.e = cn.M(8.0f);
        this.E = cn.M(48.0f);
        int M3 = cn.M(8.0f);
        this.r = new av4();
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
        yu4 yu4Var = new yu4(this, context);
        this.k = yu4Var;
        yu4Var.setLayoutParams(new ViewGroup.LayoutParams(cn.M(56.0f), cn.M(48.0f)));
        yu4Var.setPaddingRelative(cn.M(16.0f), cn.M(f2), cn.M(16.0f), cn.M(f2));
        yu4Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        yu4Var.setImageDrawable(mutate2);
        TextView textView = new TextView(context);
        this.l = textView;
        pl4.u(16.0f, 2131753710, 1, textView, null);
        textView.setAlpha(0.0f);
        View view2 = new View(context);
        this.j = view2;
        if (i3 == 0) {
            int i4 = d7c.d5;
            int u02 = d7c.u0(i4, z6cVar);
            int i5 = d7c.c6;
            i2 = M3;
            k3a d0 = d7c.d0(d7c.u0(i5, z6cVar), 1, -1);
            b8c M4 = f8c.M(i5);
            yu4Var.setBackground(d0);
            f8c.j(yu4Var, d0, null, M4, z6cVar);
            k3a d02 = d7c.d0(d7c.u0(i5, z6cVar), 2, -1);
            b8c M5 = f8c.M(i5);
            frameLayout.setBackground(d02);
            f8c.j(frameLayout, d02, null, M5, z6cVar);
            f8c.i(view2, f8c.K(0.4f, i4), z6cVar);
            u0 = u02;
        } else {
            i2 = M3;
            if (i3 == 2) {
                yu4Var.setBackground(d7c.d0(553648127, 1, -1));
                frameLayout.setBackground(d7c.d0(553648127, 2, -1));
                view2.setBackgroundColor(553648127);
                u0 = -328966;
            } else {
                u0 = d7c.u0(d7c.A6, z6cVar);
                int i6 = d7c.c6;
                k3a d03 = d7c.d0(d7c.u0(i6, z6cVar), 1, -1);
                b8c M6 = f8c.M(i6);
                yu4Var.setBackground(d03);
                f8c.j(yu4Var, d03, null, M6, z6cVar);
                k3a d04 = d7c.d0(d7c.u0(i6, z6cVar), 2, -1);
                b8c M7 = f8c.M(i6);
                frameLayout.setBackground(d04);
                f8c.j(frameLayout, d04, null, M7, z6cVar);
                f8c.h(d7c.X6, z6cVar, view2);
            }
        }
        mutate2.setTint(u0);
        mutate.setTint(u0);
        animatedVectorDrawable.setTint(u0);
        animatedVectorDrawable2.setTint(u0);
        textView.setTextColor(u0);
        if (i3 != 2) {
            int i7 = i3 == 0 ? d7c.d5 : d7c.A6;
            f8c.X(textView, i7, z6cVar);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            f8c.x(yu4Var, mutate2, i7, z6cVar, mode);
            f8c.x(yu4Var, mutate, i7, z6cVar, mode);
            f8c.x(yu4Var, animatedVectorDrawable, i7, z6cVar, mode);
            f8c.x(yu4Var, animatedVectorDrawable2, i7, z6cVar, mode);
        }
        yu4Var.setOnClickListener(new tu4(this, (byte) 2));
        frameLayout.addView(yu4Var, eff.e(-2, -2, 19));
        frameLayout.addView(textView, eff.d(-1, -2.0f, 19, 56.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.addView(view2, eff.a(-1.0f, f / cn.p, 55));
        yu4Var.measure(0, 0);
        this.H = new Size(yu4Var.getMeasuredWidth(), yu4Var.getMeasuredHeight());
        this.g = new r7c((byte) 6, context, this);
        this.q = new cv4(this, context, i2);
        final bv4 bv4Var = new bv4(this);
        bv4Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        bv4Var.setDivider(null);
        bv4Var.setDividerHeight(0);
        xu4 xu4Var = new xu4(this, context);
        bv4Var.setPadding(0, cn.M(4.0f), 0, cn.M(2.0f));
        bv4Var.setClipToPadding(false);
        bv4Var.setAdapter((ListAdapter) xu4Var);
        bv4Var.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: uu4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view3, int i8, long j) {
                MenuItem menuItem = (MenuItem) bv4Var.getAdapter().getItem(i8);
                dv4 dv4Var = dv4.this;
                fv4 fv4Var2 = dv4Var.Q;
                if (fv4Var2.j == null || !fv4.r.contains(Integer.valueOf(menuItem.getItemId()))) {
                    MenuItem.OnMenuItemClickListener onMenuItemClickListener = dv4Var.K;
                    if (onMenuItemClickListener != null) {
                        onMenuItemClickListener.onMenuItemClick(menuItem);
                        return;
                    }
                    return;
                }
                int i9 = -dv4Var.P;
                dv4Var.P = i9;
                cn.E3(i9, view3, null);
                sz0.H.a();
                fv4Var2.j.run();
            }
        });
        this.h = bv4Var;
        byte b = 1;
        jf jfVar = new jf(this, b);
        AnimationSet animationSet = new AnimationSet(true);
        this.y = animationSet;
        animationSet.setAnimationListener(jfVar);
        AnimationSet animationSet2 = new AnimationSet(true);
        this.z = animationSet2;
        animationSet2.setAnimationListener(jfVar);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(relativeLayout, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L));
        this.v = animatorSet;
        this.w = fv4.a(relativeLayout, v28.f2, new zu4(this, (byte) 0));
        this.x = fv4.a(relativeLayout, 0, new zu4(this, b));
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
        bv4 bv4Var = this.h;
        int min = Math.min(4, Math.min(max, bv4Var.getCount()));
        int count = bv4Var.getCount();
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
        return i < 150 ? v28.d3 : i > 300 ? v28.W4 : v28.Y3;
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
        bv4 bv4Var = this.h;
        r7c r7cVar = this.g;
        av4 av4Var = this.r;
        Interpolator interpolator2 = this.s;
        FrameLayout frameLayout = this.i;
        RelativeLayout relativeLayout = this.f;
        yu4 yu4Var = this.k;
        if (z) {
            AnimatedVectorDrawable animatedVectorDrawable = this.p;
            yu4Var.setImageDrawable(animatedVectorDrawable);
            animatedVectorDrawable.start();
            int width = this.J.getWidth();
            int width2 = relativeLayout.getWidth();
            float x = relativeLayout.getX();
            vu4 vu4Var = new vu4(this, width, width2, x, relativeLayout.getWidth() + x, (byte) 3);
            byte b = 0;
            vu4 vu4Var2 = new vu4(this, this.J.getHeight(), relativeLayout.getHeight(), relativeLayout.getY() + relativeLayout.getHeight(), b);
            float x2 = frameLayout.getX();
            wu4 wu4Var = new wu4(this, x2, (width2 + x2) - yu4Var.getWidth(), width2, b);
            vu4Var.setInterpolator(interpolator2);
            vu4Var.setDuration(c());
            vu4Var2.setInterpolator(av4Var);
            vu4Var2.setDuration(c());
            wu4Var.setInterpolator(interpolator2);
            wu4Var.setDuration(c());
            AnimationSet animationSet = this.z;
            animationSet.getAnimations().clear();
            animationSet.addAnimation(vu4Var);
            animationSet.addAnimation(vu4Var2);
            animationSet.addAnimation(wu4Var);
            relativeLayout.startAnimation(animationSet);
            this.N = false;
            n();
            r7cVar.animate().alpha(1.0f).withLayer().setInterpolator(this.u).setDuration(100L).start();
            bv4Var.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(150L).start();
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable2 = this.o;
        yu4Var.setImageDrawable(animatedVectorDrawable2);
        animatedVectorDrawable2.start();
        int width3 = this.I.getWidth();
        int height = this.I.getHeight();
        int width4 = relativeLayout.getWidth();
        int height2 = relativeLayout.getHeight();
        float y = relativeLayout.getY();
        float x3 = relativeLayout.getX();
        vu4 vu4Var3 = new vu4(this, width3, width4, x3, x3 + relativeLayout.getWidth(), (byte) 1);
        vu4 vu4Var4 = new vu4(this, height, height2, y, (byte) 2);
        float x4 = frameLayout.getX();
        wu4 wu4Var2 = new wu4(this, x4, yu4Var.getWidth() + (x4 - width3), width4, (byte) 1);
        vu4Var3.setInterpolator(av4Var);
        vu4Var3.setDuration(c());
        vu4Var4.setInterpolator(interpolator2);
        vu4Var4.setDuration(c());
        wu4Var2.setInterpolator(interpolator2);
        wu4Var2.setDuration(c());
        AnimationSet animationSet2 = this.y;
        animationSet2.getAnimations().clear();
        animationSet2.addAnimation(vu4Var3);
        animationSet2.addAnimation(vu4Var4);
        animationSet2.addAnimation(wu4Var2);
        relativeLayout.startAnimation(animationSet2);
        this.N = true;
        n();
        r7cVar.animate().alpha(0.0f).withLayer().setInterpolator(interpolator).setDuration(250L).start();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.width = bv4Var.getWidth();
        frameLayout.setLayoutParams(layoutParams);
        bv4Var.setAlpha(1.0f);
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
        bv4 bv4Var = this.h;
        bv4Var.awakenScrollBars();
        boolean z = this.N;
        PopupWindow popupWindow = this.c;
        yu4 yu4Var = this.k;
        int i = this.d;
        Size size = this.H;
        int i2 = this.e;
        RelativeLayout relativeLayout = this.f;
        r7c r7cVar = this.g;
        if (z) {
            m(relativeLayout, this.I);
            r7cVar.setAlpha(0.0f);
            r7cVar.setVisibility(4);
            bv4Var.setAlpha(1.0f);
            bv4Var.setVisibility(0);
            yu4Var.setImageDrawable(this.m);
            frameLayout.setContentDescription(uo6.M0(2131754834, null));
            relativeLayout.setX((popupWindow.getWidth() - r3.getWidth()) - i);
            r7cVar.setX(-relativeLayout.getX());
            frameLayout.setX(0.0f);
            bv4Var.setX(0.0f);
            if (this.M) {
                relativeLayout.setY(i2);
                r7cVar.setY(r3.getHeight() - relativeLayout.getHeight());
                frameLayout.setY(r3.getHeight() - size.getHeight());
                bv4Var.setY(0.0f);
                return;
            }
            relativeLayout.setY(i2);
            r7cVar.setY(0.0f);
            frameLayout.setY(0.0f);
            bv4Var.setY(size.getHeight());
            return;
        }
        m(relativeLayout, this.J);
        r7cVar.setAlpha(1.0f);
        r7cVar.setVisibility(0);
        bv4Var.setAlpha(0.0f);
        bv4Var.setVisibility(4);
        yu4Var.setImageDrawable(this.n);
        frameLayout.setContentDescription(uo6.M0(2131754834, null));
        if (this.I == null) {
            relativeLayout.setX(i);
            relativeLayout.setY(i2);
            r7cVar.setX(0.0f);
            r7cVar.setY(0.0f);
            return;
        }
        relativeLayout.setX((popupWindow.getWidth() - r3.getWidth()) - i);
        r7cVar.setX(0.0f);
        frameLayout.setX(r3.getWidth() - size.getWidth());
        bv4Var.setX(r3.getWidth() - this.I.getWidth());
        if (this.M) {
            relativeLayout.setY((this.I.getHeight() + i2) - r3.getHeight());
            r7cVar.setY(0.0f);
            frameLayout.setY(0.0f);
            bv4Var.setY(r3.getHeight() - this.I.getHeight());
            return;
        }
        relativeLayout.setY(i2);
        r7cVar.setY(0.0f);
        frameLayout.setY(0.0f);
        bv4Var.setY(size.getHeight());
    }

    public final void n() {
        boolean z = this.N;
        yu4 yu4Var = this.k;
        FrameLayout frameLayout = this.i;
        if (z) {
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(new tu4(this, (byte) 0));
            yu4Var.setClickable(false);
            yu4Var.setOnClickListener(null);
            return;
        }
        frameLayout.setClickable(false);
        frameLayout.setOnClickListener(null);
        yu4Var.setClickable(true);
        yu4Var.setOnClickListener(new tu4(this, (byte) 1));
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

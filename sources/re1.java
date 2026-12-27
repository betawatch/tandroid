// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Objects;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.z;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class re1 extends ne1 {
    public boolean V0;
    public final ImageView W0;
    public boolean X0;
    public final ImageView Y0;
    public final me1 Z0;
    public y66 a1;
    public final ud b1;
    public final ImageView c1;
    public ns5 d1;
    public int e1;
    public final int[] f1;
    public final ns5 g1;
    public final Runnable h1;
    public final RectF i1;
    public final Drawable j1;
    public final hp k1;
    public final p71 l1;
    public eo0 m1;
    public final go n1;
    public final go o1;
    public final go p1;
    public boolean q1;
    public boolean r1;
    public final oe1 s1;
    public boolean t1;
    public qhe u1;
    public boolean v1;

    public re1(Context context, z zVar, b6b b6bVar, FrameLayout frameLayout, krd krdVar, po0 po0Var, Runnable runnable) {
        super(context, zVar, b6bVar, frameLayout, krdVar, po0Var);
        float f;
        float f2;
        this.e1 = 0;
        this.f1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.i1 = new RectF();
        hp hpVar = new hp(false, false, false);
        this.k1 = hpVar;
        this.l1 = new p71(this);
        d93 d93Var = d93.h;
        this.n1 = new go(this, 0L, 350L, d93Var);
        this.o1 = new go(this, 0L, 350L, d93Var);
        this.p1 = new go(this, 0L, 350L, d93Var);
        this.s1 = new oe1(this, (byte) 0);
        this.h1 = runnable;
        hpVar.w(an.M(14.0f));
        hpVar.N = an.q.x;
        hpVar.u(-1);
        boolean z = this instanceof is8;
        if (z) {
            hpVar.t(qo6.M0(2131747959, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            hpVar.t(qo6.M0(2131747958, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(ord.d0(1090519039, 1, an.M(18.0f)));
        C(false);
        int i = (z ? 48 : 80) | 3;
        float f3 = z ? 6.0f : 0.0f;
        if (z) {
            f2 = 0.0f;
            f = 0.0f;
        } else {
            f = 6.0f;
            f2 = 0.0f;
        }
        float f4 = f2;
        addView(imageView, tzg.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.Y0 = imageView2;
        me1 me1Var = new me1(5);
        this.Z0 = me1Var;
        imageView2.setImageDrawable(me1Var);
        imageView2.setBackground(ord.d0(1090519039, 1, an.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, tzg.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        ns5 ns5Var = new ns5(context, z ? 1 : 3);
        this.g1 = ns5Var;
        ns5Var.s(12.0f);
        ns5Var.setPadding(an.M(12.0f), an.M(z ? 8.0f : f4), an.M(12.0f), an.M(z ? f4 : 8.0f));
        ns5Var.p(1.0f, -21.0f);
        ns5Var.r(true);
        addView(ns5Var, tzg.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.c1 = imageView3;
        ud udVar = new ud(context);
        this.b1 = udVar;
        imageView3.setImageDrawable(udVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(ord.d0(1090519039, 1, an.M(16.0f)));
        addView(imageView3, tzg.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(qo6.M0(2131755003, null));
        m6h.a(imageView3);
        this.f.getEditText().addTextChangedListener(new d7(this, (byte) 4));
        imageView3.setVisibility(8);
        imageView3.setAlpha(f4);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new t91(this, (byte) 6));
        imageView2.setOnClickListener(new pe1((Object) this, (Object) zVar, (byte) 0));
    }

    public abstract void A();

    public abstract void B();

    public final void C(boolean z) {
        this.V0 = z;
        ImageView imageView = this.W0;
        imageView.animate().cancel();
        int i = 0;
        imageView.setVisibility(z ? 0 : 8);
        imageView.setAlpha(z ? 1.0f : 0.0f);
        imageView.setTranslationX(z ? 0.0f : an.M(-8.0f));
        he1 he1Var = this.f;
        he1Var.getEditText().setTranslationX(an.Y1(this.r0, getEditTextLeft() + an.M(-26.0f), an.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) he1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = an.M(32 + i);
        he1Var.setLayoutParams(marginLayoutParams);
    }

    public final void D(boolean z, boolean z2) {
        if (this.q1 == z && z2) {
            return;
        }
        this.q1 = z;
        if (!z2) {
            this.o1.g(z, true);
        }
        invalidate();
    }

    public final void E(boolean z, boolean z2) {
        this.X0 = z;
        ImageView imageView = this.Y0;
        imageView.animate().cancel();
        int i = 0;
        if (z2) {
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : an.M(8.0f)).withEndAction(new qe1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : an.M(8.0f));
        }
        he1 he1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) he1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = an.M(32 + i);
        he1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.v1 != z) {
            if (z) {
                kq7.w1(this.b0).U1().b();
            }
            this.v1 = z;
            ImageView imageView = this.c1;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(d93.h).setDuration(420L).withEndAction(new qe1(this, z, (byte) 1)).start();
            if (!z) {
                ns5 ns5Var = this.d1;
                if (ns5Var != null) {
                    ns5Var.f(true);
                    this.d1 = null;
                    return;
                }
                return;
            }
            ud udVar = this.b1;
            Objects.requireNonNull(udVar);
            imageView.postDelayed(new td(udVar, (byte) 1), 220L);
            ns5 ns5Var2 = this.d1;
            if (ns5Var2 != null) {
                ns5Var2.f(true);
                this.d1 = null;
            }
            if (kq7.g1().getInt("aihintshown", 0) < 3) {
                ns5 ns5Var3 = new ns5(getContext(), 3);
                this.d1 = ns5Var3;
                ns5Var3.r(true);
                this.d1.v(qo6.M0(2131754989, null));
                this.d1.q(1.0f, ((-imageView.getWidth()) / 2.0f) + an.M(4.0f));
                addView(this.d1, tzg.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ns5 ns5Var4 = this.d1;
                ns5Var4.u0 = new b31(this, ns5Var3, (byte) 17);
                ns5Var4.d = 4000L;
                ns5Var4.y();
                kq7.g1().edit().putInt("aihintshown", kq7.g1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(krd krdVar) {
        this.a = krdVar;
        this.h.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.O5, false), PorterDuff.Mode.SRC_IN));
        int M = an.M(16.0f);
        int i = ord.ig;
        ShapeDrawable I = ord.I(M, ord.u0(i, krdVar));
        kr2 kr2Var = this.n;
        kr2Var.a = I;
        kr2Var.invalidateSelf();
        this.Z0.g(-1, ord.u0(i, krdVar), -1);
    }

    @Override // ne1
    public final int a() {
        return 0;
    }

    @Override // ne1
    public final void c(boolean z) {
        int i = (z || !this.X0) ? 8 : 0;
        ImageView imageView = this.Y0;
        imageView.setVisibility(i);
        int i2 = (z || !this.V0) ? 8 : 0;
        ImageView imageView2 = this.W0;
        imageView2.setVisibility(i2);
        if (z) {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
        }
    }

    @Override // ne1
    public final void d(boolean z) {
        if (!z) {
            this.Y0.setVisibility(this.X0 ? 0 : 8);
            this.W0.setVisibility(this.V0 ? 0 : 8);
        }
        ns5 ns5Var = this.g1;
        if (ns5Var != null) {
            ns5Var.f(true);
        }
    }

    @Override // ne1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.D0;
        ImageView imageView = this.c1;
        if (imageView != null) {
            imageView.setTranslationX(-an.M((1.0f - this.r0) * 4.0f));
            if (this instanceof is8) {
                f2 = rectF.bottom - an.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.n1.f(false, this.f.getEditText().getLineCount())) + 4.0f) * an.M(3.0f) * i) + f2);
        }
        float g = this.o1.g(this.q1, !G());
        float e = this.p1.e(this.r1);
        if (g > 0.0f) {
            float a = this.l1.a(0.03f);
            int M = an.M((1.0f - this.r0) * 4.0f);
            boolean z = this instanceof is8;
            hp hpVar = this.k1;
            RectF rectF2 = this.i1;
            if (z) {
                f = 1.0f;
                rectF2.set(an.M(7.0f) + M, rectF.bottom + an.M(10.0f), ayb.f(hpVar.c(), an.M(11.0f), e, an.M(44.0f) + M), rectF.bottom + an.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(an.M(7.0f) + M, rectF.top - an.M(42.0f), ayb.f(hpVar.c(), an.M(11.0f), e, an.M(44.0f) + M), rectF.top - an.M(10.0f));
            }
            if (g < f) {
                canvas.saveLayerAlpha(rectF2, (int) (g * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            go0 go0Var = this.k0;
            if (go0Var != null) {
                if (this.m1 == null) {
                    eo0 c = go0Var.c(this, null, false);
                    c.q(r1g.i(this.a));
                    c.r(an.M(5.0f));
                    c.s(an.M(16.0f));
                    this.m1 = c;
                }
                Rect rect = an.Q;
                rectF2.round(rect);
                rect.inset(-an.M(5.0f), -an.M(5.0f));
                this.m1.setBounds(rect);
                this.m1.draw(canvas);
            }
            int M2 = (int) (rectF2.left + an.M(9.0f));
            int centerY = (int) (rectF2.centerY() - an.M(10.0f));
            int M3 = (int) (rectF2.left + an.M(29.0f));
            int centerY2 = (int) (rectF2.centerY() + an.M(10.0f));
            Drawable drawable = this.j1;
            drawable.setBounds(M2, centerY, M3, centerY2);
            drawable.draw(canvas);
            hpVar.o(rectF2.left + an.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            hpVar.C = (int) (e * 255.0f);
            hpVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // ne1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.i1;
        go goVar = this.o1;
        p71 p71Var = this.l1;
        if (action == 0) {
            p71Var.c(goVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (p71Var.i && (goVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                p71Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && p71Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.k1.t(qo6.M0(this instanceof is8 ? 2131747959 : 2131747958, null), true, true);
            }
            p71Var.c(false);
            return true;
        }
        return p71Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // ne1
    public final boolean f(View view) {
        return view != this.g1;
    }

    @Override // ne1
    public int getCaptionDefaultLimit() {
        return kq7.w1(this.b0).r4.x1.f();
    }

    @Override // ne1
    public int getCaptionLimit() {
        return mfe.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // ne1
    public int getCaptionPremiumLimit() {
        return kq7.w1(this.b0).r4.y1.f();
    }

    @Override // ne1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // ne1
    public int getEditTextLeft() {
        if (this.V0) {
            return an.M(31.0f);
        }
        return 0;
    }

    @Override // ne1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // ne1
    public final void r(int i) {
        this.g1.setTranslationY(((-Math.min(an.M(34.0f), i)) - an.M(10.0f)) * (this instanceof is8 ? -1.0f : 1.0f));
    }

    @Override // ne1
    public final void s(int i, int i2) {
        CharSequence text = getText();
        F((i2 <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        if (this.v1) {
            if ((i < 3) != (i2 < 3)) {
                invalidate();
            }
        }
    }

    public void setIsVideo(boolean z) {
        this.t1 = z;
    }

    public void setOnAddPhotoClick(View.OnClickListener onClickListener) {
        this.W0.setOnClickListener(onClickListener);
    }

    public void setOnTimerChange(qhe qheVar) {
        this.u1 = qheVar;
    }

    @Override // ne1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.e1 = i;
        this.Z0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.e1 > 0, true);
        ns5 ns5Var = this.g1;
        if (ns5Var != null) {
            ns5Var.f(true);
        }
    }

    @Override // ne1
    public final void t() {
        Runnable runnable = this.h1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // ne1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.Y0.setAlpha(f2);
        this.W0.setAlpha(f2);
    }

    @Override // ne1
    public void x(int i) {
        boolean z = this.p0;
        super.x(i);
        if (z || !this.P.c()) {
            return;
        }
        B();
    }

    public final void z() {
        boolean z;
        oe1 oe1Var = this.s1;
        an.r(oe1Var);
        if (kq7.w1(this.b0).d4.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = a41.a;
            z = false;
        } else {
            z = true;
        }
        this.r1 = z;
        if (z) {
            SharedPreferences sharedPreferences = kq7.w1(this.b0).d4;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            an.i3(oe1Var, 5000L);
        }
    }
}

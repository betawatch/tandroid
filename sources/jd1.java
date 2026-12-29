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
import org.telegram.ui.w;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class jd1 extends fd1 {
    public boolean V0;
    public final ImageView W0;
    public boolean X0;
    public final ImageView Y0;
    public final ed1 Z0;
    public h16 a1;
    public final qd b1;
    public final ImageView c1;
    public an5 d1;
    public int e1;
    public final int[] f1;
    public final an5 g1;
    public final Runnable h1;
    public final RectF i1;
    public final Drawable j1;
    public final uo k1;
    public final m61 l1;
    public in0 m1;
    public final sn n1;
    public final sn o1;
    public final sn p1;
    public boolean q1;
    public boolean r1;
    public final gd1 s1;
    public boolean t1;
    public ubf u1;
    public boolean v1;

    public jd1(Context context, w wVar, uwa uwaVar, FrameLayout frameLayout, ule uleVar, tn0 tn0Var, Runnable runnable) {
        super(context, wVar, uwaVar, frameLayout, uleVar, tn0Var);
        float f;
        float f2;
        this.e1 = 0;
        this.f1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.i1 = new RectF();
        uo uoVar = new uo(false, false, false);
        this.k1 = uoVar;
        this.l1 = new m61(this);
        i63 i63Var = i63.h;
        this.n1 = new sn(this, 0L, 350L, i63Var);
        this.o1 = new sn(this, 0L, 350L, i63Var);
        this.p1 = new sn(this, 0L, 350L, i63Var);
        this.s1 = new gd1(this, (byte) 0);
        this.h1 = runnable;
        uoVar.w(nm.M(14.0f));
        uoVar.N = nm.q.x;
        uoVar.u(-1);
        boolean z = this instanceof rl8;
        if (z) {
            uoVar.t(fj6.M0(2131747926, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            uoVar.t(fj6.M0(2131747925, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(yle.d0(1090519039, 1, nm.M(18.0f)));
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
        addView(imageView, euh.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.Y0 = imageView2;
        ed1 ed1Var = new ed1(5);
        this.Z0 = ed1Var;
        imageView2.setImageDrawable(ed1Var);
        imageView2.setBackground(yle.d0(1090519039, 1, nm.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, euh.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        an5 an5Var = new an5(context, z ? 1 : 3);
        this.g1 = an5Var;
        an5Var.s(12.0f);
        an5Var.setPadding(nm.M(12.0f), nm.M(z ? 8.0f : f4), nm.M(12.0f), nm.M(z ? f4 : 8.0f));
        an5Var.p(1.0f, -21.0f);
        an5Var.r(true);
        addView(an5Var, euh.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.c1 = imageView3;
        qd qdVar = new qd(context);
        this.b1 = qdVar;
        imageView3.setImageDrawable(qdVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(yle.d0(1090519039, 1, nm.M(16.0f)));
        addView(imageView3, euh.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(fj6.M0(2131755003, null));
        u0i.a(imageView3);
        byte b = 6;
        this.f.getEditText().addTextChangedListener(new u(this, b));
        imageView3.setVisibility(8);
        imageView3.setAlpha(f4);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new p81(this, b));
        imageView2.setOnClickListener(new hd1((Object) this, (Object) wVar, (byte) 0));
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
        imageView.setTranslationX(z ? 0.0f : nm.M(-8.0f));
        ad1 ad1Var = this.f;
        ad1Var.getEditText().setTranslationX(nm.Y1(this.r0, getEditTextLeft() + nm.M(-26.0f), nm.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ad1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = nm.M(32 + i);
        ad1Var.setLayoutParams(marginLayoutParams);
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
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : nm.M(8.0f)).withEndAction(new id1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : nm.M(8.0f));
        }
        ad1 ad1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ad1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = nm.M(32 + i);
        ad1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.v1 != z) {
            if (z) {
                mk7.w1(this.b0).U1().b();
            }
            this.v1 = z;
            ImageView imageView = this.c1;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(i63.h).setDuration(420L).withEndAction(new id1(this, z, (byte) 1)).start();
            if (!z) {
                an5 an5Var = this.d1;
                if (an5Var != null) {
                    an5Var.f(true);
                    this.d1 = null;
                    return;
                }
                return;
            }
            qd qdVar = this.b1;
            Objects.requireNonNull(qdVar);
            imageView.postDelayed(new pd(qdVar, (byte) 1), 220L);
            an5 an5Var2 = this.d1;
            if (an5Var2 != null) {
                an5Var2.f(true);
                this.d1 = null;
            }
            if (mk7.g1().getInt("aihintshown", 0) < 3) {
                an5 an5Var3 = new an5(getContext(), 3);
                this.d1 = an5Var3;
                an5Var3.r(true);
                this.d1.v(fj6.M0(2131754989, null));
                this.d1.q(1.0f, ((-imageView.getWidth()) / 2.0f) + nm.M(4.0f));
                addView(this.d1, euh.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                an5 an5Var4 = this.d1;
                an5Var4.u0 = new a21(this, an5Var3, (byte) 17);
                an5Var4.d = 4000L;
                an5Var4.y();
                mk7.g1().edit().putInt("aihintshown", mk7.g1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(ule uleVar) {
        this.a = uleVar;
        this.h.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.O5, false), PorterDuff.Mode.SRC_IN));
        int M = nm.M(16.0f);
        int i = yle.ig;
        ShapeDrawable I = yle.I(M, yle.u0(i, uleVar));
        wo2 wo2Var = this.n;
        wo2Var.a = I;
        wo2Var.invalidateSelf();
        this.Z0.g(-1, yle.u0(i, uleVar), -1);
    }

    @Override // fd1
    public final int a() {
        return 0;
    }

    @Override // fd1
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

    @Override // fd1
    public final void d(boolean z) {
        if (!z) {
            this.Y0.setVisibility(this.X0 ? 0 : 8);
            this.W0.setVisibility(this.V0 ? 0 : 8);
        }
        an5 an5Var = this.g1;
        if (an5Var != null) {
            an5Var.f(true);
        }
    }

    @Override // fd1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.D0;
        ImageView imageView = this.c1;
        if (imageView != null) {
            imageView.setTranslationX(-nm.M((1.0f - this.r0) * 4.0f));
            if (this instanceof rl8) {
                f2 = rectF.bottom - nm.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.n1.f(false, this.f.getEditText().getLineCount())) + 4.0f) * nm.M(3.0f) * i) + f2);
        }
        float g = this.o1.g(this.q1, !G());
        float e = this.p1.e(this.r1);
        if (g > 0.0f) {
            float a = this.l1.a(0.03f);
            int M = nm.M((1.0f - this.r0) * 4.0f);
            boolean z = this instanceof rl8;
            uo uoVar = this.k1;
            RectF rectF2 = this.i1;
            if (z) {
                f = 1.0f;
                rectF2.set(nm.M(7.0f) + M, rectF.bottom + nm.M(10.0f), mob.g(uoVar.c(), nm.M(11.0f), e, nm.M(44.0f) + M), rectF.bottom + nm.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(nm.M(7.0f) + M, rectF.top - nm.M(42.0f), mob.g(uoVar.c(), nm.M(11.0f), e, nm.M(44.0f) + M), rectF.top - nm.M(10.0f));
            }
            if (g < f) {
                canvas.saveLayerAlpha(rectF2, (int) (g * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            kn0 kn0Var = this.k0;
            if (kn0Var != null) {
                if (this.m1 == null) {
                    in0 c = kn0Var.c(this, null, false);
                    c.q(awg.i(this.a));
                    c.r(nm.M(5.0f));
                    c.s(nm.M(16.0f));
                    this.m1 = c;
                }
                Rect rect = nm.Q;
                rectF2.round(rect);
                rect.inset(-nm.M(5.0f), -nm.M(5.0f));
                this.m1.setBounds(rect);
                this.m1.draw(canvas);
            }
            int M2 = (int) (rectF2.left + nm.M(9.0f));
            int centerY = (int) (rectF2.centerY() - nm.M(10.0f));
            int M3 = (int) (rectF2.left + nm.M(29.0f));
            int centerY2 = (int) (rectF2.centerY() + nm.M(10.0f));
            Drawable drawable = this.j1;
            drawable.setBounds(M2, centerY, M3, centerY2);
            drawable.draw(canvas);
            uoVar.o(rectF2.left + nm.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            uoVar.C = (int) (e * 255.0f);
            uoVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // fd1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.i1;
        sn snVar = this.o1;
        m61 m61Var = this.l1;
        if (action == 0) {
            m61Var.c(snVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (m61Var.i && (snVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                m61Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && m61Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.k1.t(fj6.M0(this instanceof rl8 ? 2131747926 : 2131747925, null), true, true);
            }
            m61Var.c(false);
            return true;
        }
        return m61Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // fd1
    public final boolean f(View view) {
        return view != this.g1;
    }

    @Override // fd1
    public int getCaptionDefaultLimit() {
        return mk7.w1(this.b0).r4.y1.f();
    }

    @Override // fd1
    public int getCaptionLimit() {
        return t9f.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // fd1
    public int getCaptionPremiumLimit() {
        return mk7.w1(this.b0).r4.z1.f();
    }

    @Override // fd1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // fd1
    public int getEditTextLeft() {
        if (this.V0) {
            return nm.M(31.0f);
        }
        return 0;
    }

    @Override // fd1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // fd1
    public final void r(int i) {
        this.g1.setTranslationY(((-Math.min(nm.M(34.0f), i)) - nm.M(10.0f)) * (this instanceof rl8 ? -1.0f : 1.0f));
    }

    @Override // fd1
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

    public void setOnTimerChange(ubf ubfVar) {
        this.u1 = ubfVar;
    }

    @Override // fd1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.e1 = i;
        this.Z0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.e1 > 0, true);
        an5 an5Var = this.g1;
        if (an5Var != null) {
            an5Var.f(true);
        }
    }

    @Override // fd1
    public final void t() {
        Runnable runnable = this.h1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // fd1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.Y0.setAlpha(f2);
        this.W0.setAlpha(f2);
    }

    @Override // fd1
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
        gd1 gd1Var = this.s1;
        nm.r(gd1Var);
        if (mk7.w1(this.b0).d4.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = z21.a;
            z = false;
        } else {
            z = true;
        }
        this.r1 = z;
        if (z) {
            SharedPreferences sharedPreferences = mk7.w1(this.b0).d4;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            nm.i3(gd1Var, 5000L);
        }
    }
}

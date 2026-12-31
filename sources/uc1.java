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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class uc1 extends qc1 {
    public boolean V0;
    public final ImageView W0;
    public boolean X0;
    public final ImageView Y0;
    public final pc1 Z0;
    public wx5 a1;
    public final sd b1;
    public final ImageView c1;
    public wj5 d1;
    public int e1;
    public final int[] f1;
    public final wj5 g1;
    public final Runnable h1;
    public final RectF i1;
    public final Drawable j1;
    public final wo k1;
    public final a61 l1;
    public cn0 m1;
    public final un n1;
    public final un o1;
    public final un p1;
    public boolean q1;
    public boolean r1;
    public final rc1 s1;
    public boolean t1;
    public yjf u1;
    public boolean v1;

    public uc1(Context context, w wVar, cqa cqaVar, FrameLayout frameLayout, wue wueVar, nn0 nn0Var, Runnable runnable) {
        super(context, wVar, cqaVar, frameLayout, wueVar, nn0Var);
        float f;
        float f2;
        this.e1 = 0;
        this.f1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.i1 = new RectF();
        wo woVar = new wo(false, false, false);
        this.k1 = woVar;
        this.l1 = new a61(this);
        t43 t43Var = t43.h;
        this.n1 = new un(this, 0L, 350L, t43Var);
        this.o1 = new un(this, 0L, 350L, t43Var);
        this.p1 = new un(this, 0L, 350L, t43Var);
        this.s1 = new rc1(this, (byte) 0);
        this.h1 = runnable;
        woVar.w(pm.M(14.0f));
        woVar.N = pm.q.x;
        woVar.u(-1);
        boolean z = this instanceof wg8;
        if (z) {
            woVar.t(rf6.M0(2131747926, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            woVar.t(rf6.M0(2131747925, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(ave.d0(1090519039, 1, pm.M(18.0f)));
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
        addView(imageView, g2i.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.Y0 = imageView2;
        pc1 pc1Var = new pc1(5);
        this.Z0 = pc1Var;
        imageView2.setImageDrawable(pc1Var);
        imageView2.setBackground(ave.d0(1090519039, 1, pm.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, g2i.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        wj5 wj5Var = new wj5(context, z ? 1 : 3);
        this.g1 = wj5Var;
        wj5Var.s(12.0f);
        wj5Var.setPadding(pm.M(12.0f), pm.M(z ? 8.0f : f4), pm.M(12.0f), pm.M(z ? f4 : 8.0f));
        wj5Var.p(1.0f, -21.0f);
        wj5Var.r(true);
        addView(wj5Var, g2i.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.c1 = imageView3;
        sd sdVar = new sd(context);
        this.b1 = sdVar;
        imageView3.setImageDrawable(sdVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(ave.d0(1090519039, 1, pm.M(16.0f)));
        addView(imageView3, g2i.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(rf6.M0(2131755003, null));
        u8i.a(imageView3);
        byte b = 6;
        this.f.getEditText().addTextChangedListener(new u(this, b));
        imageView3.setVisibility(8);
        imageView3.setAlpha(f4);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new d81(this, b));
        imageView2.setOnClickListener(new sc1((Object) this, (Object) wVar, (byte) 0));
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
        imageView.setTranslationX(z ? 0.0f : pm.M(-8.0f));
        lc1 lc1Var = this.f;
        lc1Var.getEditText().setTranslationX(pm.Y1(this.r0, getEditTextLeft() + pm.M(-26.0f), pm.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lc1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = pm.M(32 + i);
        lc1Var.setLayoutParams(marginLayoutParams);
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
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : pm.M(8.0f)).withEndAction(new tc1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : pm.M(8.0f));
        }
        lc1 lc1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lc1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = pm.M(32 + i);
        lc1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.v1 != z) {
            if (z) {
                gg7.w1(this.b0).U1().b();
            }
            this.v1 = z;
            ImageView imageView = this.c1;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(t43.h).setDuration(420L).withEndAction(new tc1(this, z, (byte) 1)).start();
            if (!z) {
                wj5 wj5Var = this.d1;
                if (wj5Var != null) {
                    wj5Var.f(true);
                    this.d1 = null;
                    return;
                }
                return;
            }
            sd sdVar = this.b1;
            Objects.requireNonNull(sdVar);
            imageView.postDelayed(new rd(sdVar, (byte) 1), 220L);
            wj5 wj5Var2 = this.d1;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
                this.d1 = null;
            }
            if (gg7.g1().getInt("aihintshown", 0) < 3) {
                wj5 wj5Var3 = new wj5(getContext(), 3);
                this.d1 = wj5Var3;
                wj5Var3.r(true);
                this.d1.v(rf6.M0(2131754989, null));
                this.d1.q(1.0f, ((-imageView.getWidth()) / 2.0f) + pm.M(4.0f));
                addView(this.d1, g2i.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                wj5 wj5Var4 = this.d1;
                wj5Var4.u0 = new p11(this, wj5Var3, (byte) 17);
                wj5Var4.d = 4000L;
                wj5Var4.y();
                gg7.g1().edit().putInt("aihintshown", gg7.g1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(wue wueVar) {
        this.a = wueVar;
        this.h.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.O5, false), PorterDuff.Mode.SRC_IN));
        int M = pm.M(16.0f);
        int i = ave.ig;
        ShapeDrawable I = ave.I(M, ave.u0(i, wueVar));
        in2 in2Var = this.n;
        in2Var.a = I;
        in2Var.invalidateSelf();
        this.Z0.g(-1, ave.u0(i, wueVar), -1);
    }

    @Override // qc1
    public final int a() {
        return 0;
    }

    @Override // qc1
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

    @Override // qc1
    public final void d(boolean z) {
        if (!z) {
            this.Y0.setVisibility(this.X0 ? 0 : 8);
            this.W0.setVisibility(this.V0 ? 0 : 8);
        }
        wj5 wj5Var = this.g1;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
    }

    @Override // qc1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.D0;
        ImageView imageView = this.c1;
        if (imageView != null) {
            imageView.setTranslationX(-pm.M((1.0f - this.r0) * 4.0f));
            if (this instanceof wg8) {
                f2 = rectF.bottom - pm.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.n1.f(false, this.f.getEditText().getLineCount())) + 4.0f) * pm.M(3.0f) * i) + f2);
        }
        float g = this.o1.g(this.q1, !G());
        float e = this.p1.e(this.r1);
        if (g > 0.0f) {
            float a = this.l1.a(0.03f);
            int M = pm.M((1.0f - this.r0) * 4.0f);
            boolean z = this instanceof wg8;
            wo woVar = this.k1;
            RectF rectF2 = this.i1;
            if (z) {
                f = 1.0f;
                rectF2.set(pm.M(7.0f) + M, rectF.bottom + pm.M(10.0f), loa.w(woVar.c(), pm.M(11.0f), e, pm.M(44.0f) + M), rectF.bottom + pm.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(pm.M(7.0f) + M, rectF.top - pm.M(42.0f), loa.w(woVar.c(), pm.M(11.0f), e, pm.M(44.0f) + M), rectF.top - pm.M(10.0f));
            }
            if (g < f) {
                canvas.saveLayerAlpha(rectF2, (int) (g * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            en0 en0Var = this.k0;
            if (en0Var != null) {
                if (this.m1 == null) {
                    cn0 c = en0Var.c(this, null, false);
                    c.q(u3h.i(this.a));
                    c.r(pm.M(5.0f));
                    c.s(pm.M(16.0f));
                    this.m1 = c;
                }
                Rect rect = pm.Q;
                rectF2.round(rect);
                rect.inset(-pm.M(5.0f), -pm.M(5.0f));
                this.m1.setBounds(rect);
                this.m1.draw(canvas);
            }
            int M2 = (int) (rectF2.left + pm.M(9.0f));
            int centerY = (int) (rectF2.centerY() - pm.M(10.0f));
            int M3 = (int) (rectF2.left + pm.M(29.0f));
            int centerY2 = (int) (rectF2.centerY() + pm.M(10.0f));
            Drawable drawable = this.j1;
            drawable.setBounds(M2, centerY, M3, centerY2);
            drawable.draw(canvas);
            woVar.o(rectF2.left + pm.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            woVar.C = (int) (e * 255.0f);
            woVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // qc1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.i1;
        un unVar = this.o1;
        a61 a61Var = this.l1;
        if (action == 0) {
            a61Var.c(unVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (a61Var.i && (unVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                a61Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && a61Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.k1.t(rf6.M0(this instanceof wg8 ? 2131747926 : 2131747925, null), true, true);
            }
            a61Var.c(false);
            return true;
        }
        return a61Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // qc1
    public final boolean f(View view) {
        return view != this.g1;
    }

    @Override // qc1
    public int getCaptionDefaultLimit() {
        return gg7.w1(this.b0).r4.y1.f();
    }

    @Override // qc1
    public int getCaptionLimit() {
        return zhf.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // qc1
    public int getCaptionPremiumLimit() {
        return gg7.w1(this.b0).r4.z1.f();
    }

    @Override // qc1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // qc1
    public int getEditTextLeft() {
        if (this.V0) {
            return pm.M(31.0f);
        }
        return 0;
    }

    @Override // qc1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // qc1
    public final void r(int i) {
        this.g1.setTranslationY(((-Math.min(pm.M(34.0f), i)) - pm.M(10.0f)) * (this instanceof wg8 ? -1.0f : 1.0f));
    }

    @Override // qc1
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

    public void setOnTimerChange(yjf yjfVar) {
        this.u1 = yjfVar;
    }

    @Override // qc1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.e1 = i;
        this.Z0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.e1 > 0, true);
        wj5 wj5Var = this.g1;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
    }

    @Override // qc1
    public final void t() {
        Runnable runnable = this.h1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // qc1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.Y0.setAlpha(f2);
        this.W0.setAlpha(f2);
    }

    @Override // qc1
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
        rc1 rc1Var = this.s1;
        pm.r(rc1Var);
        if (gg7.w1(this.b0).d4.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = n21.a;
            z = false;
        } else {
            z = true;
        }
        this.r1 = z;
        if (z) {
            SharedPreferences sharedPreferences = gg7.w1(this.b0).d4;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            pm.i3(rc1Var, 5000L);
        }
    }
}

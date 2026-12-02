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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class hc1 extends dc1 {
    public boolean S0;
    public final ImageView T0;
    public boolean U0;
    public final ImageView V0;
    public final cc1 W0;
    public hx5 X0;
    public final gc Y0;
    public final ImageView Z0;
    public kj5 a1;
    public int b1;
    public final int[] c1;
    public final kj5 d1;
    public final Runnable e1;
    public final RectF f1;
    public final Drawable g1;
    public final gn h1;
    public final h51 i1;
    public ul0 j1;
    public final lm k1;
    public final lm l1;
    public final lm m1;
    public boolean n1;
    public boolean o1;
    public final ec1 p1;
    public boolean q1;
    public vhc r1;
    public boolean s1;

    public hc1(Context context, z zVar, wra wraVar, FrameLayout frameLayout, atb atbVar, em0 em0Var, Runnable runnable) {
        super(context, zVar, wraVar, frameLayout, atbVar, em0Var);
        float f;
        float f2;
        this.b1 = 0;
        byte b = 3;
        this.c1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.f1 = new RectF();
        gn gnVar = new gn(false, false, false);
        this.h1 = gnVar;
        this.i1 = new h51(this);
        q53 q53Var = q53.h;
        this.k1 = new lm(this, 0L, 350L, q53Var);
        this.l1 = new lm(this, 0L, 350L, q53Var);
        this.m1 = new lm(this, 0L, 350L, q53Var);
        this.p1 = new ec1(this, (byte) 0);
        this.e1 = runnable;
        gnVar.w(gl.M(14.0f));
        gnVar.N = gl.q.x;
        gnVar.u(-1);
        boolean z = this instanceof cg8;
        if (z) {
            gnVar.t(ue6.M0(2131748068, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            gnVar.t(ue6.M0(2131748067, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.T0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(etb.f0(1090519039, 1, gl.M(18.0f)));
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
        addView(imageView, vxe.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.V0 = imageView2;
        cc1 cc1Var = new cc1(5);
        this.W0 = cc1Var;
        imageView2.setImageDrawable(cc1Var);
        imageView2.setBackground(etb.f0(1090519039, 1, gl.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, vxe.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        kj5 kj5Var = new kj5(context, z ? 1 : 3);
        this.d1 = kj5Var;
        kj5Var.r(12.0f);
        kj5Var.setPadding(gl.M(12.0f), gl.M(z ? 8.0f : f4), gl.M(12.0f), gl.M(z ? f4 : 8.0f));
        kj5Var.o(1.0f, -21.0f);
        kj5Var.q(true);
        addView(kj5Var, vxe.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.Z0 = imageView3;
        gc gcVar = new gc(context);
        this.Y0 = gcVar;
        imageView3.setImageDrawable(gcVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(etb.f0(1090519039, 1, gl.M(16.0f)));
        addView(imageView3, vxe.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(ue6.M0(2131755003, null));
        g4f.a(imageView3);
        this.f.getEditText().addTextChangedListener(new b7(this, b));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new f91(this, (byte) 4));
        imageView2.setOnClickListener(new fc1((Object) this, (Object) zVar, (byte) 0));
    }

    public abstract void A();

    public abstract void B();

    public final void C(boolean z) {
        this.S0 = z;
        ImageView imageView = this.T0;
        imageView.animate().cancel();
        int i = 0;
        imageView.setVisibility(z ? 0 : 8);
        imageView.setAlpha(z ? 1.0f : 0.0f);
        imageView.setTranslationX(z ? 0.0f : gl.M(-8.0f));
        xb1 xb1Var = this.f;
        xb1Var.getEditText().setTranslationX(gl.V1(this.o0, getEditTextLeft() + gl.M(-26.0f), gl.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xb1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = gl.M(32 + i);
        xb1Var.setLayoutParams(marginLayoutParams);
    }

    public final void D(boolean z, boolean z2) {
        if (this.n1 == z && z2) {
            return;
        }
        this.n1 = z;
        if (!z2) {
            this.l1.f(z, true);
        }
        invalidate();
    }

    public final void E(boolean z, boolean z2) {
        this.U0 = z;
        ImageView imageView = this.V0;
        imageView.animate().cancel();
        int i = 0;
        if (z2) {
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : gl.M(8.0f)).withEndAction(new gc1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : gl.M(8.0f));
        }
        xb1 xb1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xb1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = gl.M(32 + i);
        xb1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.s1 != z) {
            if (z) {
                fg7.s1(this.V).Q1().b();
            }
            this.s1 = z;
            ImageView imageView = this.Z0;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(q53.h).setDuration(420L).withEndAction(new gc1(this, z, (byte) 1)).start();
            if (!z) {
                kj5 kj5Var = this.a1;
                if (kj5Var != null) {
                    kj5Var.f(true);
                    this.a1 = null;
                    return;
                }
                return;
            }
            gc gcVar = this.Y0;
            Objects.requireNonNull(gcVar);
            imageView.postDelayed(new fc(gcVar, (byte) 1), 220L);
            kj5 kj5Var2 = this.a1;
            if (kj5Var2 != null) {
                kj5Var2.f(true);
                this.a1 = null;
            }
            if (fg7.e1().getInt("aihintshown", 0) < 3) {
                kj5 kj5Var3 = new kj5(getContext(), 3);
                this.a1 = kj5Var3;
                kj5Var3.q(true);
                this.a1.u(ue6.M0(2131754989, null));
                this.a1.p(1.0f, ((-imageView.getWidth()) / 2.0f) + gl.M(4.0f));
                addView(this.a1, vxe.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                kj5 kj5Var4 = this.a1;
                kj5Var4.r0 = new l31(this, kj5Var3, (byte) 14);
                kj5Var4.d = 4000L;
                kj5Var4.w();
                fg7.e1().edit().putInt("aihintshown", fg7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(atb atbVar) {
        this.a = atbVar;
        this.h.setColorFilter(new PorterDuffColorFilter(etb.w0(null, etb.U5, false), PorterDuff.Mode.SRC_IN));
        int M = gl.M(16.0f);
        int i = etb.qg;
        ShapeDrawable K = etb.K(M, etb.v0(i, atbVar));
        co2 co2Var = this.n;
        co2Var.a = K;
        co2Var.invalidateSelf();
        this.W0.g(-1, etb.v0(i, atbVar), -1);
    }

    @Override // dc1
    public final int a() {
        return 0;
    }

    @Override // dc1
    public final void c(boolean z) {
        int i = (z || !this.U0) ? 8 : 0;
        ImageView imageView = this.V0;
        imageView.setVisibility(i);
        int i2 = (z || !this.S0) ? 8 : 0;
        ImageView imageView2 = this.T0;
        imageView2.setVisibility(i2);
        if (z) {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
        }
    }

    @Override // dc1
    public final void d(boolean z) {
        if (!z) {
            this.V0.setVisibility(this.U0 ? 0 : 8);
            this.T0.setVisibility(this.S0 ? 0 : 8);
        }
        kj5 kj5Var = this.d1;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
    }

    @Override // dc1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.A0;
        ImageView imageView = this.Z0;
        if (imageView != null) {
            imageView.setTranslationX(-gl.M((1.0f - this.o0) * 4.0f));
            if (this instanceof cg8) {
                f2 = rectF.bottom - gl.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.k1.e(false, this.f.getEditText().getLineCount())) + 4.0f) * gl.M(3.0f) * i) + f2);
        }
        float f3 = this.l1.f(this.n1, !G());
        float d = this.m1.d(this.o1);
        if (f3 > 0.0f) {
            float a = this.i1.a(0.03f);
            int M = gl.M((1.0f - this.o0) * 4.0f);
            boolean z = this instanceof cg8;
            gn gnVar = this.h1;
            RectF rectF2 = this.f1;
            if (z) {
                f = 1.0f;
                rectF2.set(gl.M(7.0f) + M, rectF.bottom + gl.M(10.0f), nm9.u(gnVar.c(), gl.M(11.0f), d, gl.M(44.0f) + M), rectF.bottom + gl.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(gl.M(7.0f) + M, rectF.top - gl.M(42.0f), nm9.u(gnVar.c(), gl.M(11.0f), d, gl.M(44.0f) + M), rectF.top - gl.M(10.0f));
            }
            if (f3 < f) {
                canvas.saveLayerAlpha(rectF2, (int) (f3 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            wl0 wl0Var = this.h0;
            if (wl0Var != null) {
                if (this.j1 == null) {
                    ul0 c = wl0Var.c(this, null, false);
                    c.q(izd.i(this.a));
                    c.r(gl.M(5.0f));
                    c.s(gl.M(16.0f));
                    this.j1 = c;
                }
                Rect rect = gl.Q;
                rectF2.round(rect);
                rect.inset(-gl.M(5.0f), -gl.M(5.0f));
                this.j1.setBounds(rect);
                this.j1.draw(canvas);
            }
            int M2 = (int) (rectF2.left + gl.M(9.0f));
            int centerY = (int) (rectF2.centerY() - gl.M(10.0f));
            int M3 = (int) (rectF2.left + gl.M(29.0f));
            int centerY2 = (int) (rectF2.centerY() + gl.M(10.0f));
            Drawable drawable = this.g1;
            drawable.setBounds(M2, centerY, M3, centerY2);
            drawable.draw(canvas);
            gnVar.o(rectF2.left + gl.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            gnVar.C = (int) (d * 255.0f);
            gnVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // dc1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.f1;
        lm lmVar = this.l1;
        h51 h51Var = this.i1;
        if (action == 0) {
            h51Var.c(lmVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (h51Var.i && (lmVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                h51Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && h51Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.h1.t(ue6.M0(this instanceof cg8 ? 2131748068 : 2131748067, null), true, true);
            }
            h51Var.c(false);
            return true;
        }
        return h51Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // dc1
    public final boolean f(View view) {
        return view != this.d1;
    }

    @Override // dc1
    public int getCaptionDefaultLimit() {
        return fg7.s1(this.V).l4.p1.f();
    }

    @Override // dc1
    public int getCaptionLimit() {
        return dgc.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // dc1
    public int getCaptionPremiumLimit() {
        return fg7.s1(this.V).l4.q1.f();
    }

    @Override // dc1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // dc1
    public int getEditTextLeft() {
        if (this.S0) {
            return gl.M(31.0f);
        }
        return 0;
    }

    @Override // dc1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // dc1
    public final void r(int i) {
        this.d1.setTranslationY(((-Math.min(gl.M(34.0f), i)) - gl.M(10.0f)) * (this instanceof cg8 ? -1.0f : 1.0f));
    }

    @Override // dc1
    public final void s(int i, int i2) {
        CharSequence text = getText();
        F((i2 <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        if (this.s1) {
            if ((i < 3) != (i2 < 3)) {
                invalidate();
            }
        }
    }

    public void setIsVideo(boolean z) {
        this.q1 = z;
    }

    public void setOnAddPhotoClick(View.OnClickListener onClickListener) {
        this.T0.setOnClickListener(onClickListener);
    }

    public void setOnTimerChange(vhc vhcVar) {
        this.r1 = vhcVar;
    }

    @Override // dc1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.b1 = i;
        this.W0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.b1 > 0, true);
        kj5 kj5Var = this.d1;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
    }

    @Override // dc1
    public final void t() {
        Runnable runnable = this.e1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // dc1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.V0.setAlpha(f2);
        this.T0.setAlpha(f2);
    }

    @Override // dc1
    public void x(int i) {
        boolean z = this.m0;
        super.x(i);
        if (z || !this.M.c()) {
            return;
        }
        B();
    }

    public final void z() {
        boolean z;
        ec1 ec1Var = this.p1;
        gl.r(ec1Var);
        if (fg7.s1(this.V).Y3.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = r11.a;
            z = false;
        } else {
            z = true;
        }
        this.o1 = z;
        if (z) {
            SharedPreferences sharedPreferences = fg7.s1(this.V).Y3;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            gl.e3(ec1Var, 5000L);
        }
    }
}

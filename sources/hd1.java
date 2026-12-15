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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class hd1 extends dd1 {
    public boolean S0;
    public final ImageView T0;
    public boolean U0;
    public final ImageView V0;
    public final cd1 W0;
    public s06 X0;
    public final sc Y0;
    public final ImageView Z0;
    public um5 a1;
    public int b1;
    public final int[] c1;
    public final um5 d1;
    public final Runnable e1;
    public final RectF f1;
    public final Drawable g1;
    public final io h1;
    public final e61 i1;
    public rm0 j1;
    public final gn k1;
    public final gn l1;
    public final gn m1;
    public boolean n1;
    public boolean o1;
    public final ed1 p1;
    public boolean q1;
    public xmc r1;
    public boolean s1;

    public hd1(Context context, z zVar, mwa mwaVar, FrameLayout frameLayout, yxb yxbVar, cn0 cn0Var, Runnable runnable) {
        super(context, zVar, mwaVar, frameLayout, yxbVar, cn0Var);
        float f;
        float f2;
        this.b1 = 0;
        byte b = 3;
        this.c1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.f1 = new RectF();
        io ioVar = new io(false, false, false);
        this.h1 = ioVar;
        this.i1 = new e61(this);
        f73 f73Var = f73.h;
        this.k1 = new gn(this, 0L, 350L, f73Var);
        this.l1 = new gn(this, 0L, 350L, f73Var);
        this.m1 = new gn(this, 0L, 350L, f73Var);
        this.p1 = new ed1(this, (byte) 0);
        this.e1 = runnable;
        ioVar.w(bm.M(14.0f));
        ioVar.N = bm.q.x;
        ioVar.u(-1);
        boolean z = this instanceof gk8;
        if (z) {
            ioVar.t(hi6.M0(2131748036, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            ioVar.t(hi6.M0(2131748035, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.T0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(cyb.c0(1090519039, 1, bm.M(18.0f)));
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
        addView(imageView, h3f.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.V0 = imageView2;
        byte b2 = 5;
        cd1 cd1Var = new cd1(5);
        this.W0 = cd1Var;
        imageView2.setImageDrawable(cd1Var);
        imageView2.setBackground(cyb.c0(1090519039, 1, bm.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, h3f.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        um5 um5Var = new um5(context, z ? 1 : 3);
        this.d1 = um5Var;
        um5Var.r(12.0f);
        um5Var.setPadding(bm.M(12.0f), bm.M(z ? 8.0f : f4), bm.M(12.0f), bm.M(z ? f4 : 8.0f));
        um5Var.o(1.0f, -21.0f);
        um5Var.q(true);
        addView(um5Var, h3f.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.Z0 = imageView3;
        sc scVar = new sc(context);
        this.Y0 = scVar;
        imageView3.setImageDrawable(scVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(cyb.c0(1090519039, 1, bm.M(16.0f)));
        addView(imageView3, h3f.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(hi6.M0(2131755003, null));
        r9f.a(imageView3);
        this.f.getEditText().addTextChangedListener(new d7(this, b));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new x81(this, b2));
        imageView2.setOnClickListener(new fd1((Object) this, (Object) zVar, (byte) 0));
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
        imageView.setTranslationX(z ? 0.0f : bm.M(-8.0f));
        xc1 xc1Var = this.f;
        xc1Var.getEditText().setTranslationX(bm.X1(this.o0, getEditTextLeft() + bm.M(-26.0f), bm.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xc1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = bm.M(32 + i);
        xc1Var.setLayoutParams(marginLayoutParams);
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
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : bm.M(8.0f)).withEndAction(new gd1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : bm.M(8.0f));
        }
        xc1 xc1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xc1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = bm.M(32 + i);
        xc1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.s1 != z) {
            if (z) {
                lj7.s1(this.V).Q1().b();
            }
            this.s1 = z;
            ImageView imageView = this.Z0;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(f73.h).setDuration(420L).withEndAction(new gd1(this, z, (byte) 1)).start();
            if (!z) {
                um5 um5Var = this.a1;
                if (um5Var != null) {
                    um5Var.f(true);
                    this.a1 = null;
                    return;
                }
                return;
            }
            sc scVar = this.Y0;
            Objects.requireNonNull(scVar);
            imageView.postDelayed(new rc(scVar, (byte) 1), 220L);
            um5 um5Var2 = this.a1;
            if (um5Var2 != null) {
                um5Var2.f(true);
                this.a1 = null;
            }
            if (lj7.e1().getInt("aihintshown", 0) < 3) {
                um5 um5Var3 = new um5(getContext(), 3);
                this.a1 = um5Var3;
                um5Var3.q(true);
                this.a1.u(hi6.M0(2131754989, null));
                this.a1.p(1.0f, ((-imageView.getWidth()) / 2.0f) + bm.M(4.0f));
                addView(this.a1, h3f.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                um5 um5Var4 = this.a1;
                um5Var4.r0 = new i41(this, um5Var3, (byte) 15);
                um5Var4.d = 4000L;
                um5Var4.w();
                lj7.e1().edit().putInt("aihintshown", lj7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(yxb yxbVar) {
        this.a = yxbVar;
        this.h.setColorFilter(new PorterDuffColorFilter(cyb.v0(null, cyb.O5, false), PorterDuff.Mode.SRC_IN));
        int M = bm.M(16.0f);
        int i = cyb.ig;
        ShapeDrawable H = cyb.H(M, cyb.u0(i, yxbVar));
        lp2 lp2Var = this.n;
        lp2Var.a = H;
        lp2Var.invalidateSelf();
        this.W0.g(-1, cyb.u0(i, yxbVar), -1);
    }

    @Override // dd1
    public final int a() {
        return 0;
    }

    @Override // dd1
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

    @Override // dd1
    public final void d(boolean z) {
        if (!z) {
            this.V0.setVisibility(this.U0 ? 0 : 8);
            this.T0.setVisibility(this.S0 ? 0 : 8);
        }
        um5 um5Var = this.d1;
        if (um5Var != null) {
            um5Var.f(true);
        }
    }

    @Override // dd1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.A0;
        ImageView imageView = this.Z0;
        if (imageView != null) {
            imageView.setTranslationX(-bm.M((1.0f - this.o0) * 4.0f));
            if (this instanceof gk8) {
                f2 = rectF.bottom - bm.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.k1.e(false, this.f.getEditText().getLineCount())) + 4.0f) * bm.M(3.0f) * i) + f2);
        }
        float f3 = this.l1.f(this.n1, !G());
        float d = this.m1.d(this.o1);
        if (f3 > 0.0f) {
            float a = this.i1.a(0.03f);
            int M = bm.M((1.0f - this.o0) * 4.0f);
            boolean z = this instanceof gk8;
            io ioVar = this.h1;
            RectF rectF2 = this.f1;
            if (z) {
                f = 1.0f;
                rectF2.set(bm.M(7.0f) + M, rectF.bottom + bm.M(10.0f), ps9.u(ioVar.c(), bm.M(11.0f), d, bm.M(44.0f) + M), rectF.bottom + bm.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(bm.M(7.0f) + M, rectF.top - bm.M(42.0f), ps9.u(ioVar.c(), bm.M(11.0f), d, bm.M(44.0f) + M), rectF.top - bm.M(10.0f));
            }
            if (f3 < f) {
                canvas.saveLayerAlpha(rectF2, (int) (f3 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            tm0 tm0Var = this.h0;
            if (tm0Var != null) {
                if (this.j1 == null) {
                    rm0 c = tm0Var.c(this, null, false);
                    c.q(q4e.i(this.a));
                    c.r(bm.M(5.0f));
                    c.s(bm.M(16.0f));
                    this.j1 = c;
                }
                Rect rect = bm.Q;
                rectF2.round(rect);
                rect.inset(-bm.M(5.0f), -bm.M(5.0f));
                this.j1.setBounds(rect);
                this.j1.draw(canvas);
            }
            int M2 = (int) (rectF2.left + bm.M(9.0f));
            int centerY = (int) (rectF2.centerY() - bm.M(10.0f));
            int M3 = (int) (rectF2.left + bm.M(29.0f));
            int centerY2 = (int) (rectF2.centerY() + bm.M(10.0f));
            Drawable drawable = this.g1;
            drawable.setBounds(M2, centerY, M3, centerY2);
            drawable.draw(canvas);
            ioVar.o(rectF2.left + bm.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            ioVar.C = (int) (d * 255.0f);
            ioVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // dd1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.f1;
        gn gnVar = this.l1;
        e61 e61Var = this.i1;
        if (action == 0) {
            e61Var.c(gnVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (e61Var.i && (gnVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                e61Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && e61Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.h1.t(hi6.M0(this instanceof gk8 ? 2131748036 : 2131748035, null), true, true);
            }
            e61Var.c(false);
            return true;
        }
        return e61Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // dd1
    public final boolean f(View view) {
        return view != this.d1;
    }

    @Override // dd1
    public int getCaptionDefaultLimit() {
        return lj7.s1(this.V).n4.p1.f();
    }

    @Override // dd1
    public int getCaptionLimit() {
        return dlc.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // dd1
    public int getCaptionPremiumLimit() {
        return lj7.s1(this.V).n4.q1.f();
    }

    @Override // dd1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // dd1
    public int getEditTextLeft() {
        if (this.S0) {
            return bm.M(31.0f);
        }
        return 0;
    }

    @Override // dd1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // dd1
    public final void r(int i) {
        this.d1.setTranslationY(((-Math.min(bm.M(34.0f), i)) - bm.M(10.0f)) * (this instanceof gk8 ? -1.0f : 1.0f));
    }

    @Override // dd1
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

    public void setOnTimerChange(xmc xmcVar) {
        this.r1 = xmcVar;
    }

    @Override // dd1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.b1 = i;
        this.W0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.b1 > 0, true);
        um5 um5Var = this.d1;
        if (um5Var != null) {
            um5Var.f(true);
        }
    }

    @Override // dd1
    public final void t() {
        Runnable runnable = this.e1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // dd1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.V0.setAlpha(f2);
        this.T0.setAlpha(f2);
    }

    @Override // dd1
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
        ed1 ed1Var = this.p1;
        bm.r(ed1Var);
        if (lj7.s1(this.V).a4.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = o21.a;
            z = false;
        } else {
            z = true;
        }
        this.o1 = z;
        if (z) {
            SharedPreferences sharedPreferences = lj7.s1(this.V).a4;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            bm.g3(ed1Var, 5000L);
        }
    }
}

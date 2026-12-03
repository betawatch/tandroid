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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class uc1 extends qc1 {
    public boolean S0;
    public final ImageView T0;
    public boolean U0;
    public final ImageView V0;
    public final pc1 W0;
    public dy5 X0;
    public final pc Y0;
    public final ImageView Z0;
    public gk5 a1;
    public int b1;
    public final int[] c1;
    public final gk5 d1;
    public final Runnable e1;
    public final RectF f1;
    public final Drawable g1;
    public final un h1;
    public final u51 i1;
    public hm0 j1;
    public final um k1;
    public final um l1;
    public final um m1;
    public boolean n1;
    public boolean o1;
    public final rc1 p1;
    public boolean q1;
    public qic r1;
    public boolean s1;

    public uc1(Context context, z zVar, psa psaVar, FrameLayout frameLayout, stb stbVar, rm0 rm0Var, Runnable runnable) {
        super(context, zVar, psaVar, frameLayout, stbVar, rm0Var);
        float f;
        float f2;
        this.b1 = 0;
        byte b = 3;
        this.c1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.f1 = new RectF();
        un unVar = new un(false, false, false);
        this.h1 = unVar;
        this.i1 = new u51(this);
        k63 k63Var = k63.h;
        this.k1 = new um(this, 0L, 350L, k63Var);
        this.l1 = new um(this, 0L, 350L, k63Var);
        this.m1 = new um(this, 0L, 350L, k63Var);
        this.p1 = new rc1(this, (byte) 0);
        this.e1 = runnable;
        unVar.w(pl.M(14.0f));
        unVar.N = pl.q.x;
        unVar.u(-1);
        boolean z = this instanceof sg8;
        if (z) {
            unVar.t(qf6.M0(2131748068, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            unVar.t(qf6.M0(2131748067, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.T0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(wtb.f0(1090519039, 1, pl.M(18.0f)));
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
        addView(imageView, sye.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.V0 = imageView2;
        pc1 pc1Var = new pc1(5);
        this.W0 = pc1Var;
        imageView2.setImageDrawable(pc1Var);
        imageView2.setBackground(wtb.f0(1090519039, 1, pl.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, sye.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        gk5 gk5Var = new gk5(context, z ? 1 : 3);
        this.d1 = gk5Var;
        gk5Var.r(12.0f);
        gk5Var.setPadding(pl.M(12.0f), pl.M(z ? 8.0f : f4), pl.M(12.0f), pl.M(z ? f4 : 8.0f));
        gk5Var.o(1.0f, -21.0f);
        gk5Var.q(true);
        addView(gk5Var, sye.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.Z0 = imageView3;
        pc pcVar = new pc(context);
        this.Y0 = pcVar;
        imageView3.setImageDrawable(pcVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(wtb.f0(1090519039, 1, pl.M(16.0f)));
        addView(imageView3, sye.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(qf6.M0(2131755003, null));
        d5f.a(imageView3);
        this.f.getEditText().addTextChangedListener(new b7(this, b));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new s91(this, (byte) 4));
        imageView2.setOnClickListener(new sc1((Object) this, (Object) zVar, (byte) 0));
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
        imageView.setTranslationX(z ? 0.0f : pl.M(-8.0f));
        kc1 kc1Var = this.f;
        kc1Var.getEditText().setTranslationX(pl.W1(this.o0, getEditTextLeft() + pl.M(-26.0f), pl.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kc1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = pl.M(32 + i);
        kc1Var.setLayoutParams(marginLayoutParams);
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
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : pl.M(8.0f)).withEndAction(new tc1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : pl.M(8.0f));
        }
        kc1 kc1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kc1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = pl.M(32 + i);
        kc1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.s1 != z) {
            if (z) {
                ah7.s1(this.V).Q1().b();
            }
            this.s1 = z;
            ImageView imageView = this.Z0;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(k63.h).setDuration(420L).withEndAction(new tc1(this, z, (byte) 1)).start();
            if (!z) {
                gk5 gk5Var = this.a1;
                if (gk5Var != null) {
                    gk5Var.f(true);
                    this.a1 = null;
                    return;
                }
                return;
            }
            pc pcVar = this.Y0;
            Objects.requireNonNull(pcVar);
            imageView.postDelayed(new oc(pcVar, (byte) 1), 220L);
            gk5 gk5Var2 = this.a1;
            if (gk5Var2 != null) {
                gk5Var2.f(true);
                this.a1 = null;
            }
            if (ah7.e1().getInt("aihintshown", 0) < 3) {
                gk5 gk5Var3 = new gk5(getContext(), 3);
                this.a1 = gk5Var3;
                gk5Var3.q(true);
                this.a1.u(qf6.M0(2131754989, null));
                this.a1.p(1.0f, ((-imageView.getWidth()) / 2.0f) + pl.M(4.0f));
                addView(this.a1, sye.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                gk5 gk5Var4 = this.a1;
                gk5Var4.r0 = new y31(this, gk5Var3, (byte) 14);
                gk5Var4.d = 4000L;
                gk5Var4.w();
                ah7.e1().edit().putInt("aihintshown", ah7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(stb stbVar) {
        this.a = stbVar;
        this.h.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.U5, false), PorterDuff.Mode.SRC_IN));
        int M = pl.M(16.0f);
        int i = wtb.qg;
        ShapeDrawable K = wtb.K(M, wtb.v0(i, stbVar));
        qo2 qo2Var = this.n;
        qo2Var.a = K;
        qo2Var.invalidateSelf();
        this.W0.g(-1, wtb.v0(i, stbVar), -1);
    }

    @Override // qc1
    public final int a() {
        return 0;
    }

    @Override // qc1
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

    @Override // qc1
    public final void d(boolean z) {
        if (!z) {
            this.V0.setVisibility(this.U0 ? 0 : 8);
            this.T0.setVisibility(this.S0 ? 0 : 8);
        }
        gk5 gk5Var = this.d1;
        if (gk5Var != null) {
            gk5Var.f(true);
        }
    }

    @Override // qc1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.A0;
        ImageView imageView = this.Z0;
        if (imageView != null) {
            imageView.setTranslationX(-pl.M((1.0f - this.o0) * 4.0f));
            if (this instanceof sg8) {
                f2 = rectF.bottom - pl.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.k1.e(false, this.f.getEditText().getLineCount())) + 4.0f) * pl.M(3.0f) * i) + f2);
        }
        float f3 = this.l1.f(this.n1, !G());
        float d = this.m1.d(this.o1);
        if (f3 > 0.0f) {
            float a = this.i1.a(0.03f);
            int M = pl.M((1.0f - this.o0) * 4.0f);
            boolean z = this instanceof sg8;
            un unVar = this.h1;
            RectF rectF2 = this.f1;
            if (z) {
                f = 1.0f;
                rectF2.set(pl.M(7.0f) + M, rectF.bottom + pl.M(10.0f), ep9.u(unVar.c(), pl.M(11.0f), d, pl.M(44.0f) + M), rectF.bottom + pl.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(pl.M(7.0f) + M, rectF.top - pl.M(42.0f), ep9.u(unVar.c(), pl.M(11.0f), d, pl.M(44.0f) + M), rectF.top - pl.M(10.0f));
            }
            if (f3 < f) {
                canvas.saveLayerAlpha(rectF2, (int) (f3 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            jm0 jm0Var = this.h0;
            if (jm0Var != null) {
                if (this.j1 == null) {
                    hm0 c = jm0Var.c(this, null, false);
                    c.q(h0e.i(this.a));
                    c.r(pl.M(5.0f));
                    c.s(pl.M(16.0f));
                    this.j1 = c;
                }
                Rect rect = pl.Q;
                rectF2.round(rect);
                rect.inset(-pl.M(5.0f), -pl.M(5.0f));
                this.j1.setBounds(rect);
                this.j1.draw(canvas);
            }
            int M2 = (int) (rectF2.left + pl.M(9.0f));
            int centerY = (int) (rectF2.centerY() - pl.M(10.0f));
            int M3 = (int) (rectF2.left + pl.M(29.0f));
            int centerY2 = (int) (rectF2.centerY() + pl.M(10.0f));
            Drawable drawable = this.g1;
            drawable.setBounds(M2, centerY, M3, centerY2);
            drawable.draw(canvas);
            unVar.o(rectF2.left + pl.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            unVar.C = (int) (d * 255.0f);
            unVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // qc1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.f1;
        um umVar = this.l1;
        u51 u51Var = this.i1;
        if (action == 0) {
            u51Var.c(umVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (u51Var.i && (umVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                u51Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && u51Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.h1.t(qf6.M0(this instanceof sg8 ? 2131748068 : 2131748067, null), true, true);
            }
            u51Var.c(false);
            return true;
        }
        return u51Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // qc1
    public final boolean f(View view) {
        return view != this.d1;
    }

    @Override // qc1
    public int getCaptionDefaultLimit() {
        return ah7.s1(this.V).n4.q1.f();
    }

    @Override // qc1
    public int getCaptionLimit() {
        return ygc.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // qc1
    public int getCaptionPremiumLimit() {
        return ah7.s1(this.V).n4.r1.f();
    }

    @Override // qc1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // qc1
    public int getEditTextLeft() {
        if (this.S0) {
            return pl.M(31.0f);
        }
        return 0;
    }

    @Override // qc1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // qc1
    public final void r(int i) {
        this.d1.setTranslationY(((-Math.min(pl.M(34.0f), i)) - pl.M(10.0f)) * (this instanceof sg8 ? -1.0f : 1.0f));
    }

    @Override // qc1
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

    public void setOnTimerChange(qic qicVar) {
        this.r1 = qicVar;
    }

    @Override // qc1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.b1 = i;
        this.W0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.b1 > 0, true);
        gk5 gk5Var = this.d1;
        if (gk5Var != null) {
            gk5Var.f(true);
        }
    }

    @Override // qc1
    public final void t() {
        Runnable runnable = this.e1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // qc1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.V0.setAlpha(f2);
        this.T0.setAlpha(f2);
    }

    @Override // qc1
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
        rc1 rc1Var = this.p1;
        pl.r(rc1Var);
        if (ah7.s1(this.V).a4.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = e21.a;
            z = false;
        } else {
            z = true;
        }
        this.o1 = z;
        if (z) {
            SharedPreferences sharedPreferences = ah7.s1(this.V).a4;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            pl.f3(rc1Var, 5000L);
        }
    }
}

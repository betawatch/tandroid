package org.telegram.ui.Components.Premium;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.RelativeSizeSpan;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class LimitPreviewView extends LinearLayout implements e8c {
    public static final /* synthetic */ int s0 = 0;
    public ViewGroup H;
    public c29 I;
    public int J;
    public boolean K;
    public boolean L;
    public final ir0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final kp R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final h8c W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final xg6 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public yg6 i0;
    public final sp3 j0;
    public final sp3 k0;
    public boolean l0;
    public ValueAnimator m0;
    public int n;
    public boolean n0;
    public Runnable o0;
    public boolean p0;
    public int q0;
    public final int r;
    public boolean r0;
    public float s;
    public final kp w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, h8c h8cVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = h8cVar;
        this.a = qhf.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, cn.M(16.0f), 0, 0);
            xg6 xg6Var = new xg6(this, context);
            this.e = xg6Var;
            j(i2, false);
            xg6Var.setPadding(cn.M(19.0f), cn.M(6.0f), cn.M(19.0f), cn.M(14.0f));
            addView(xg6Var, mgf.p(-2, -2, 0.0f, 3));
        }
        sp3 sp3Var = new sp3(this, context, true);
        this.j0 = sp3Var;
        kp kpVar = new kp(context, false, false, false);
        this.R = kpVar;
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        kpVar.setText(xo6.M0(2131748617, null));
        kpVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(cn.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        n9c.X(textView, l8c.A6, h8cVar);
        if (xo6.a0) {
            sp3Var.addView(kpVar, mgf.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            sp3Var.addView(textView, mgf.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            sp3Var.addView(kpVar, mgf.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            sp3Var.addView(textView, mgf.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        sp3 sp3Var2 = new sp3(this, context, false);
        this.k0 = sp3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(cn.o());
        textView2.setText(xo6.M0(2131748615, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        kp kpVar2 = new kp(context, false, false, false);
        this.w = kpVar2;
        kpVar2.setTextSize(cn.M(14.0f));
        kpVar2.setTypeface(cn.o());
        kpVar2.setText(String.format("%d", Integer.valueOf(i3)));
        kpVar2.setGravity(21);
        setPremiumCountColor(true);
        if (xo6.a0) {
            sp3Var2.addView(textView2, mgf.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            sp3Var2.addView(kpVar2, mgf.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            sp3Var2.addView(textView2, mgf.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            sp3Var2.addView(kpVar2, mgf.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        ir0 ir0Var = new ir0(this, context, h8cVar);
        this.M = ir0Var;
        ir0Var.addView(sp3Var, mgf.c(30.0f, -1));
        ir0Var.addView(sp3Var2, mgf.c(30.0f, -1));
        addView(ir0Var, mgf.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        this.n = f >= 1.0f ? this.M.getMeasuredWidth() : 0;
        float M = cn.M(14.0f);
        float max = Math.max(this.n, (getMeasuredWidth() - (r0 << 1)) * f) + M;
        xg6 xg6Var = this.e;
        xg6Var.setTranslationX(Utilities.i(max - (xg6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - r0) - xg6Var.getMeasuredWidth(), M));
        if (xg6Var.s != f) {
            xg6Var.s = f;
            xg6Var.w = true;
            xg6Var.invalidate();
        }
        xg6Var.setPivotX(xg6Var.getMeasuredWidth() * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultTextColor(boolean z) {
        this.r0 = !z;
        this.R.setTextColor(z ? -1 : l8c.u0(l8c.A6, this.W));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPremiumCountColor(boolean z) {
        this.p0 = !z;
        this.w.setTextColor(z ? -1 : l8c.u0(l8c.A6, this.W));
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(l8c.u0(i, this.W));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        cn.r(this.o0);
        this.o0 = null;
        int i = l8c.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        ir0 ir0Var = this.M;
        kp kpVar = this.w;
        kp kpVar2 = this.R;
        final byte b = 1;
        if (i2 == i3) {
            if (tl_starsRating2.stars <= 0) {
                this.a = 0.0f;
                kpVar2.setText("");
                kpVar.setText(xo6.M0(2131744623, null));
                setRatingPaintColorKey(l8c.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                if (tl_starsRating2.next_level_stars == 0) {
                    this.a = 1.0f;
                    kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(i3 - 1)));
                    kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j = tl_starsRating2.current_level_stars;
                    this.a = qhf.a((r10 - j) / (r5 - j), 0.0f, 1.0f);
                    kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating2.level)));
                    kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            ir0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating2.stars, (int) tl_starsRating2.next_level_stars);
            return;
        }
        if (i3 > i2) {
            if (tl_starsRating.stars <= 0) {
                this.P = true;
            }
            this.a = 1.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            ir0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = kpVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).start();
            kpVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(m93Var).start();
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            final byte b2 = 0;
            Runnable runnable = new Runnable(this) { // from class: tg6
                public final /* synthetic */ LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    TL_stars.Tl_starsRating tl_starsRating3 = tl_starsRating2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b3) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(tl_starsRating3);
                            break;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(tl_starsRating3);
                            break;
                    }
                }
            };
            this.o0 = runnable;
            cn.h3(runnable, 600L);
            return;
        }
        if (i3 < i2) {
            setRatingPaintColorKey(i);
            this.P = false;
            if (tl_starsRating.stars <= 0) {
                this.P = true;
            }
            this.a = 0.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            ir0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = kpVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            m93 m93Var2 = m93.h;
            duration2.setInterpolator(m93Var2).start();
            kpVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(m93Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            Runnable runnable2 = new Runnable(this) { // from class: tg6
                public final /* synthetic */ LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TL_stars.Tl_starsRating tl_starsRating3 = tl_starsRating2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b3) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(tl_starsRating3);
                            break;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(tl_starsRating3);
                            break;
                    }
                }
            };
            this.o0 = runnable2;
            cn.h3(runnable2, 600L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.I == null) {
            boolean z = this.f;
            float f = this.h;
            if (z) {
                float f2 = f + 0.016f;
                this.h = f2;
                if (f2 > 3.0f) {
                    this.f = false;
                }
            } else {
                float f3 = f - 0.016f;
                this.h = f3;
                if (f3 < 1.0f) {
                    this.f = true;
                }
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final boolean e() {
        return this.i0 != null;
    }

    public final void f(TL_stars.Tl_starsRating tl_starsRating) {
        boolean z;
        this.o0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.P = false;
            setRatingPaintColorKey(l8c.xi);
            long j = tl_starsRating.stars;
            kp kpVar = this.w;
            kp kpVar2 = this.R;
            if (j <= 0) {
                this.a = 0.0f;
                kpVar2.setText("");
                kpVar.setText(xo6.M0(2131744623, null));
                setRatingPaintColorKey(l8c.fk);
                this.P = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = qhf.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
                    kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(0.0f);
                    xg6 xg6Var = this.e;
                    xg6Var.setScaleX(0.6f);
                    xg6Var.setScaleY(0.6f);
                    xg6Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    m93 m93Var = m93.h;
                    duration.setInterpolator(m93Var).start();
                    kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(m93Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level - 1)));
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(0.0f);
            xg6 xg6Var2 = this.e;
            xg6Var2.setScaleX(0.6f);
            xg6Var2.setScaleY(0.6f);
            xg6Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            m93 m93Var2 = m93.h;
            duration2.setInterpolator(m93Var2).start();
            kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(m93Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        }
    }

    public final void g(TL_stars.Tl_starsRating tl_starsRating) {
        boolean z;
        this.o0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.P = false;
            setRatingPaintColorKey(l8c.xi);
            long j = tl_starsRating.stars;
            kp kpVar = this.w;
            kp kpVar2 = this.R;
            if (j <= 0) {
                this.a = 0.5f;
                kpVar2.setText("");
                kpVar.setText(xo6.M0(2131744623, null));
                setRatingPaintColorKey(l8c.fk);
                this.P = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = qhf.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
                    kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(1.0f);
                    xg6 xg6Var = this.e;
                    xg6Var.setScaleX(0.6f);
                    xg6Var.setScaleY(0.6f);
                    xg6Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    m93 m93Var = m93.h;
                    duration.setInterpolator(m93Var).start();
                    kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(m93Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level - 1)));
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(1.0f);
            xg6 xg6Var2 = this.e;
            xg6Var2.setScaleX(0.6f);
            xg6Var2.setScaleY(0.6f);
            xg6Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            m93 m93Var2 = m93.h;
            duration2.setInterpolator(m93Var2).start();
            kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(m93Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        }
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        kp kpVar = this.R;
        kp kpVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            kpVar.setText(xo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            kpVar2.setText(xo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = qhf.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            kpVar.setText(xo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level)));
            kpVar2.setText(xo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) kpVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(tL_premium_boostsStatus.boosts, false);
        this.T = true;
    }

    public final void i(int i, int i2) {
        boolean z = false;
        if (i < 0) {
            j(i, false);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(new pr2(this.r, 0), 0, 1, 0);
        byte b = 2;
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) (i > 1200 ? xo6.S(null, i) : xo6.E(i, ',')));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        spannableStringBuilder.append((CharSequence) (i2 > 1200 ? xo6.S(null, i2) : xo6.E(i2, ',')));
        spannableStringBuilder.setSpan(new nm(b, j38.z2, z), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        xg6 xg6Var = this.e;
        xg6Var.f = spannableStringBuilder;
        xg6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        pr2 pr2Var;
        byte b = 0;
        if (i < 0) {
            pr2Var = new pr2(R.drawable.warning_sign, 0);
        } else {
            pr2Var = new pr2(this.r, 0);
            float f = this.s;
            pr2Var.L = f;
            pr2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b2 = 1;
        spannableStringBuilder.append((CharSequence) "d").setSpan(pr2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) xo6.E(i, ','));
        }
        xg6 xg6Var = this.e;
        if (z) {
            SpannableStringBuilder spannableStringBuilder2 = xg6Var.f;
            xg6Var.f = spannableStringBuilder;
            TextPaint textPaint = xg6Var.c;
            ArrayList arrayList = xg6Var.h;
            if (xg6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xg6Var.f);
                int length = xg6Var.f.length() - 1;
                int i2 = 0;
                while (length >= 0) {
                    char charAt = length < spannableStringBuilder2.length() ? spannableStringBuilder2.charAt(length) : ' ';
                    if (charAt != xg6Var.f.charAt(length) && Character.isDigit(xg6Var.f.charAt(length))) {
                        wg6 wg6Var = new wg6();
                        arrayList.add(wg6Var);
                        wg6Var.e = xg6Var.d.getSecondaryHorizontal(length);
                        wg6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(charAt);
                        int i4 = (int) xg6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = wg6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(xg6Var.f.charAt(length)), textPaint, (int) xg6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new d33(b2), length, length + 1, 0);
                        i2 = i3;
                    }
                    length--;
                }
                xg6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, cn.M(12.0f) + ((int) xg6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    xg6Var.r = true;
                    wg6 wg6Var2 = (wg6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    wg6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new ug6(xg6Var, wg6Var2, b));
                    wg6Var2.f.addListener(new vg6(xg6Var, wg6Var2, b2));
                    wg6Var2.f.setInterpolator(m93.g);
                    wg6Var2.f.setDuration(250L);
                    wg6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    wg6Var2.f.start();
                }
            }
        } else {
            xg6Var.f = spannableStringBuilder;
        }
        xg6Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.Q = true;
        setRatingPaintColorKey(l8c.xi);
        this.a = cn.B1(j, starGiftUpgradePrice.upgrade_stars, starGiftUpgradePrice2.upgrade_stars);
        this.R.setText(xo6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = xo6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        kp kpVar = this.w;
        kpVar.setText(H);
        ((FrameLayout.LayoutParams) kpVar.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        j((int) j, false);
        this.T = true;
        this.U = true;
        this.V = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ab  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        final float f4;
        float measuredWidth;
        float f5;
        boolean z2;
        float f6;
        boolean z3;
        TextPaint textPaint;
        super.onLayout(z, i, i2, i3, i4);
        boolean z4 = this.d0;
        float f7 = 0.5f;
        xg6 xg6Var = this.e;
        if (!z4 && !this.a0 && (this.d || xg6Var == null || !this.L || this.N)) {
            if (this.T) {
                if (this.b0 || this.c0) {
                    return;
                }
                xg6Var.setAlpha(1.0f);
                xg6Var.setScaleX(1.0f);
                xg6Var.setScaleY(1.0f);
                return;
            }
            if (!this.N) {
                if (xg6Var != null) {
                    xg6Var.setAlpha(0.0f);
                    return;
                }
                return;
            }
            float measuredWidth2 = (((getMeasuredWidth() - (r0 << 1)) * 0.5f) + cn.M(14.0f)) - (xg6Var.getMeasuredWidth() / 2.0f);
            if (this.d) {
                xg6Var.setAlpha(1.0f);
                xg6Var.setScaleX(1.0f);
                xg6Var.setScaleY(1.0f);
            } else if (this.L) {
                this.d = true;
                xg6Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator()).start();
            } else {
                xg6Var.setAlpha(0.0f);
                xg6Var.setScaleX(0.0f);
                xg6Var.setScaleY(0.0f);
            }
            xg6Var.setTranslationX(measuredWidth2);
            return;
        }
        int M = cn.M(14.0f);
        int i5 = 0;
        boolean z5 = this.a0 || this.d0;
        this.d0 = false;
        this.a0 = false;
        float translationX = z5 ? xg6Var.getTranslationX() : 0.0f;
        float f8 = M;
        int i6 = M << 1;
        float max = (Math.max(this.n, (getMeasuredWidth() - i6) * this.y) + f8) - (xg6Var.getMeasuredWidth() / 2.0f);
        if (this.U) {
            float f9 = xg6Var.s;
            measuredWidth = Utilities.i(max, (getMeasuredWidth() - M) - xg6Var.getMeasuredWidth(), f8);
            int i7 = this.n;
            if (i7 <= 0) {
                f4 = measuredWidth;
                f2 = f9;
                f3 = 0.0f;
            } else if (i7 >= getMeasuredWidth() - i6) {
                f = f9;
                f4 = measuredWidth;
                f2 = f;
                f3 = 1.0f;
            } else {
                f3 = Utilities.i((this.n - (measuredWidth - f8)) / xg6Var.getMeasuredWidth(), 1.0f, 0.0f);
                f4 = measuredWidth;
                f2 = f9;
            }
        } else {
            if (max < f8) {
                f = 0.0f;
                f7 = 0.0f;
            } else {
                f8 = max;
                f = 0.5f;
            }
            if (f8 > (getMeasuredWidth() - M) - xg6Var.getMeasuredWidth()) {
                measuredWidth = (getMeasuredWidth() - M) - xg6Var.getMeasuredWidth();
                f4 = measuredWidth;
                f2 = f;
                f3 = 1.0f;
            } else {
                f2 = f;
                f3 = f7;
                f4 = f8;
            }
        }
        final boolean z6 = this.b0;
        final boolean z7 = this.c0;
        if (!z6 && !z7) {
            xg6Var.setAlpha(1.0f);
        }
        xg6Var.setTranslationX(translationX);
        xg6Var.setPivotX(xg6Var.getMeasuredWidth() / 2.0f);
        xg6Var.setPivotY(xg6Var.getMeasuredHeight());
        if (!z5) {
            xg6Var.setScaleX(0.0f);
            xg6Var.setScaleY(0.0f);
            TextPaint textPaint2 = xg6Var.c;
            ArrayList arrayList = xg6Var.h;
            arrayList.clear();
            LimitPreviewView limitPreviewView = xg6Var.H;
            if (!limitPreviewView.T || limitPreviewView.b != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xg6Var.f);
                int i8 = 0;
                boolean z8 = true;
                while (i8 < xg6Var.f.length()) {
                    if (Character.isDigit(xg6Var.f.charAt(i8))) {
                        wg6 wg6Var = new wg6();
                        arrayList.add(wg6Var);
                        f6 = f2;
                        wg6Var.e = xg6Var.d.getSecondaryHorizontal(i8);
                        wg6Var.d = z8;
                        if (i5 >= 1) {
                            z8 = !z8;
                            i5 = 0;
                        }
                        i5++;
                        int charAt = xg6Var.f.charAt(i8) - '0';
                        int i9 = charAt == 0 ? 10 : charAt;
                        z3 = z5;
                        int i10 = 1;
                        while (i10 <= i9) {
                            int i11 = i9;
                            TextPaint textPaint3 = textPaint2;
                            wg6Var.b.add(new StaticLayout(String.valueOf(i10 == 10 ? 0 : i10), textPaint3, (int) xg6Var.e, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
                            i10++;
                            textPaint2 = textPaint3;
                            i9 = i11;
                        }
                        textPaint = textPaint2;
                        spannableStringBuilder.setSpan(new d33((byte) 1), i8, i8 + 1, 0);
                    } else {
                        f6 = f2;
                        z3 = z5;
                        textPaint = textPaint2;
                    }
                    i8++;
                    textPaint2 = textPaint;
                    f2 = f6;
                    z5 = z3;
                }
                f5 = f2;
                z2 = z5;
                xg6Var.n = new StaticLayout(spannableStringBuilder, textPaint2, cn.M(12.0f) + ((int) xg6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    xg6Var.r = true;
                    wg6 wg6Var2 = (wg6) arrayList.get(i12);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    wg6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new ug6(xg6Var, wg6Var2, (byte) 1));
                    wg6Var2.f.addListener(new vg6(xg6Var, wg6Var2, (byte) 0));
                    wg6Var2.f.setInterpolator(m93.g);
                    wg6Var2.f.setDuration(750L);
                    wg6Var2.f.setStartDelay(((arrayList.size() - 1) - i12) * 60);
                    wg6Var2.f.start();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.m0 = ofFloat2;
                final float f10 = this.n;
                if (z2) {
                    this.n = this.e0;
                }
                final boolean z9 = !this.n0;
                this.n0 = true;
                final float f11 = f3;
                final float f12 = translationX;
                final float f13 = f5;
                final boolean z10 = z2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sg6
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i13 = LimitPreviewView.s0;
                        LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                        xg6 xg6Var2 = limitPreviewView2.e;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float min = Math.min(1.0f, floatValue);
                        if (floatValue > 1.0f && z9) {
                            if (!limitPreviewView2.K) {
                                limitPreviewView2.K = true;
                                try {
                                    xg6Var2.performHapticFeedback(3);
                                } catch (Exception unused) {
                                }
                            }
                            xg6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                        } else if (!limitPreviewView2.n0) {
                            xg6Var2.setRotation(limitPreviewView2.f0);
                        }
                        if (valueAnimator == limitPreviewView2.m0) {
                            xg6Var2.setTranslationX(cn.V1(f12, f4, min));
                            float V1 = cn.V1(f13, f11, min);
                            if (xg6Var2.s != V1) {
                                xg6Var2.s = V1;
                                xg6Var2.w = true;
                                xg6Var2.invalidate();
                            }
                            xg6Var2.setPivotX(xg6Var2.getMeasuredWidth() * V1);
                        }
                        float min2 = Math.min(1.0f, 2.0f * min);
                        if (z10) {
                            limitPreviewView2.n = (int) cn.V1(limitPreviewView2.e0, f10, min);
                            limitPreviewView2.M.invalidate();
                        } else {
                            xg6Var2.setScaleX(min2);
                            xg6Var2.setScaleY(min2);
                        }
                        if (z6) {
                            xg6Var2.setScaleX(cn.V1(0.6f, 1.0f, floatValue));
                            xg6Var2.setScaleY(cn.V1(0.6f, 1.0f, floatValue));
                            xg6Var2.setAlpha(floatValue);
                        } else if (z7) {
                            float f14 = 1.0f - floatValue;
                            xg6Var2.setScaleX(cn.V1(0.6f, 1.0f, f14));
                            xg6Var2.setScaleY(cn.V1(0.6f, 1.0f, f14));
                            xg6Var2.setAlpha(f14);
                        }
                    }
                });
                this.m0.addListener(new yp4((byte) 9, this, z9));
                this.m0.setInterpolator(new OvershootInterpolator());
                if (this.d0) {
                    ValueAnimator valueAnimator = this.m0;
                    if (z7) {
                        valueAnimator.setInterpolator(m93.i);
                        this.m0.setDuration(320L);
                    } else if (z6) {
                        valueAnimator.setInterpolator(m93.h);
                        this.m0.setDuration(500L);
                    } else {
                        valueAnimator.setDuration(1000L);
                        this.m0.setStartDelay(200L);
                    }
                } else {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new nh4((Object) this, (byte) 29));
                    ofFloat3.setDuration(500L);
                    ofFloat3.start();
                    this.m0.setDuration(600L);
                }
                this.m0.start();
                this.d = true;
            }
        }
        f5 = f2;
        z2 = z5;
        ValueAnimator ofFloat22 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.m0 = ofFloat22;
        final float f102 = this.n;
        if (z2) {
        }
        final boolean z92 = !this.n0;
        this.n0 = true;
        final float f112 = f3;
        final float f122 = translationX;
        final float f132 = f5;
        final boolean z102 = z2;
        ofFloat22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sg6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i13 = LimitPreviewView.s0;
                LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                xg6 xg6Var2 = limitPreviewView2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float min = Math.min(1.0f, floatValue);
                if (floatValue > 1.0f && z92) {
                    if (!limitPreviewView2.K) {
                        limitPreviewView2.K = true;
                        try {
                            xg6Var2.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    xg6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                } else if (!limitPreviewView2.n0) {
                    xg6Var2.setRotation(limitPreviewView2.f0);
                }
                if (valueAnimator2 == limitPreviewView2.m0) {
                    xg6Var2.setTranslationX(cn.V1(f122, f4, min));
                    float V1 = cn.V1(f132, f112, min);
                    if (xg6Var2.s != V1) {
                        xg6Var2.s = V1;
                        xg6Var2.w = true;
                        xg6Var2.invalidate();
                    }
                    xg6Var2.setPivotX(xg6Var2.getMeasuredWidth() * V1);
                }
                float min2 = Math.min(1.0f, 2.0f * min);
                if (z102) {
                    limitPreviewView2.n = (int) cn.V1(limitPreviewView2.e0, f102, min);
                    limitPreviewView2.M.invalidate();
                } else {
                    xg6Var2.setScaleX(min2);
                    xg6Var2.setScaleY(min2);
                }
                if (z6) {
                    xg6Var2.setScaleX(cn.V1(0.6f, 1.0f, floatValue));
                    xg6Var2.setScaleY(cn.V1(0.6f, 1.0f, floatValue));
                    xg6Var2.setAlpha(floatValue);
                } else if (z7) {
                    float f14 = 1.0f - floatValue;
                    xg6Var2.setScaleX(cn.V1(0.6f, 1.0f, f14));
                    xg6Var2.setScaleY(cn.V1(0.6f, 1.0f, f14));
                    xg6Var2.setAlpha(f14);
                }
            }
        });
        this.m0.addListener(new yp4((byte) 9, this, z92));
        this.m0.setInterpolator(new OvershootInterpolator());
        if (this.d0) {
        }
        this.m0.start();
        this.d = true;
    }

    public void setBagePosition(float f) {
        this.y = qhf.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(yg6 yg6Var) {
        this.i0 = yg6Var;
    }

    public void setHideNegativeValues(boolean z) {
        this.l0 = z;
    }

    public void setIconScale(float f) {
        this.s = f;
    }

    public void setParentViewForGradien(ViewGroup viewGroup) {
        this.H = viewGroup;
    }

    public void setStarRating(TL_stars.Tl_starsRating tl_starsRating) {
        this.P = false;
        setRatingPaintColorKey(l8c.xi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        kp kpVar = this.R;
        kp kpVar2 = this.w;
        if (j2 <= 0) {
            this.a = 0.5f;
            kpVar.setText("");
            kpVar2.setText(xo6.M0(2131744623, null));
            setRatingPaintColorKey(l8c.fk);
            this.P = true;
        } else {
            if (tl_starsRating.next_level_stars == 0) {
                this.a = 1.0f;
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level - 1)));
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = qhf.a((j2 - j) / (r12 - j), 0.0f, 1.0f);
                kpVar.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level)));
                kpVar2.setText(xo6.a0(null, null, 2131744624, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) kpVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        this.T = true;
        this.U = true;
        this.V = true;
    }

    public void setStaticGradinet(c29 c29Var) {
        this.I = c29Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = qhf.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.d0 = true;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
        }
        kp kpVar = this.w;
        ((FrameLayout.LayoutParams) kpVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        this.R.setText("0");
        kpVar.setText(String.valueOf(i2));
        j(i, false);
        this.T = true;
        this.U = true;
    }

    public void setType(int i) {
        kp kpVar = this.w;
        int i2 = this.r;
        xg6 xg6Var = this.e;
        if (i == 6) {
            if (xg6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new pr2(i2, 0), 0, 1, 0);
                spannableStringBuilder.append((CharSequence) (hwc.h(hwc.w0).p() ? "4 GB" : "2 GB"));
                xg6Var.f = spannableStringBuilder;
            }
            kpVar.setText("4 GB");
            return;
        }
        if (i == 11) {
            if (xg6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new pr2(i2, 0), 0, 1, 0);
                xg6Var.f = spannableStringBuilder2;
            }
            kpVar.setText("");
        }
    }

    @Override // e8c
    public final void updateColors() {
        kp kpVar;
        kp kpVar2;
        h8c h8cVar = this.W;
        try {
            if (this.r0 && (kpVar2 = this.R) != null) {
                kpVar2.setTextColor(l8c.u0(l8c.A6, h8cVar));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            if (this.p0 && (kpVar = this.w) != null) {
                kpVar.setTextColor(l8c.u0(l8c.A6, h8cVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(l8c.u0(i, h8cVar));
                ir0 ir0Var = this.M;
                if (ir0Var != null) {
                    ir0Var.invalidate();
                }
                xg6 xg6Var = this.e;
                if (xg6Var != null) {
                    xg6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, h8c h8cVar) {
        this(context, i, i2, i3, 0.5f, h8cVar);
    }
}

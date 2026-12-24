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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class LimitPreviewView extends LinearLayout implements h0c {
    public static final /* synthetic */ int p0 = 0;
    public ViewGroup E;
    public ov8 F;
    public int G;
    public boolean H;
    public boolean I;
    public final qp0 J;
    public boolean K;
    public final Paint L;
    public boolean M;
    public boolean N;
    public final jo O;
    public final TextView P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final k0c T;
    public boolean U;
    public boolean V;
    public boolean W;
    public float a;
    public boolean a0;
    public int b;
    public int b0;
    public int c;
    public float c0;
    public boolean d;
    public boolean d0;
    public final wa6 e;
    public boolean e0;
    public boolean f;
    public xa6 f0;
    public final zl3 g0;
    public float h;
    public final zl3 h0;
    public boolean i0;
    public ValueAnimator j0;
    public boolean k0;
    public Runnable l0;
    public boolean m0;
    public int n;
    public int n0;
    public boolean o0;
    public final int r;
    public float s;
    public final jo w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, k0c k0cVar) {
        super(context);
        this.s = 1.0f;
        this.I = true;
        this.L = new Paint(1);
        this.e0 = true;
        this.n0 = -1;
        this.T = k0cVar;
        this.a = u7f.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, bm.M(16.0f), 0, 0);
            wa6 wa6Var = new wa6(this, context);
            this.e = wa6Var;
            j(i2, false);
            wa6Var.setPadding(bm.M(19.0f), bm.M(6.0f), bm.M(19.0f), bm.M(14.0f));
            addView(wa6Var, o6f.p(-2, -2, 0.0f, 3));
        }
        zl3 zl3Var = new zl3(this, context, true);
        this.g0 = zl3Var;
        jo joVar = new jo(context, false, false, false);
        this.O = joVar;
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setText(wi6.M0(2131748650, null));
        joVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(bm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        r1c.X(textView, p0c.A6, k0cVar);
        if (wi6.a0) {
            zl3Var.addView(joVar, o6f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            zl3Var.addView(textView, o6f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            zl3Var.addView(joVar, o6f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            zl3Var.addView(textView, o6f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        zl3 zl3Var2 = new zl3(this, context, false);
        this.h0 = zl3Var2;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTypeface(bm.o());
        textView2.setText(wi6.M0(2131748648, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        jo joVar2 = new jo(context, false, false, false);
        this.w = joVar2;
        joVar2.setTextSize(bm.M(14.0f));
        joVar2.setTypeface(bm.o());
        joVar2.setText(String.format("%d", Integer.valueOf(i3)));
        joVar2.setGravity(21);
        setPremiumCountColor(true);
        if (wi6.a0) {
            zl3Var2.addView(textView2, o6f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            zl3Var2.addView(joVar2, o6f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            zl3Var2.addView(textView2, o6f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            zl3Var2.addView(joVar2, o6f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        qp0 qp0Var = new qp0(this, context, k0cVar);
        this.J = qp0Var;
        qp0Var.addView(zl3Var, o6f.c(30.0f, -1));
        qp0Var.addView(zl3Var2, o6f.c(30.0f, -1));
        addView(qp0Var, o6f.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        this.n = f >= 1.0f ? this.J.getMeasuredWidth() : 0;
        float M = bm.M(14.0f);
        float max = Math.max(this.n, (getMeasuredWidth() - (r0 << 1)) * f) + M;
        wa6 wa6Var = this.e;
        wa6Var.setTranslationX(Utilities.i(max - (wa6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - r0) - wa6Var.getMeasuredWidth(), M));
        if (wa6Var.s != f) {
            wa6Var.s = f;
            wa6Var.w = true;
            wa6Var.invalidate();
        }
        wa6Var.setPivotX(wa6Var.getMeasuredWidth() * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultTextColor(boolean z) {
        this.o0 = !z;
        this.O.setTextColor(z ? -1 : p0c.u0(p0c.A6, this.T));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPremiumCountColor(boolean z) {
        this.m0 = !z;
        this.w.setTextColor(z ? -1 : p0c.u0(p0c.A6, this.T));
    }

    private void setRatingPaintColorKey(int i) {
        this.n0 = i;
        this.L.setColor(p0c.u0(i, this.T));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        bm.r(this.l0);
        this.l0 = null;
        int i = p0c.xi;
        setRatingPaintColorKey(i);
        this.M = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        qp0 qp0Var = this.J;
        jo joVar = this.w;
        jo joVar2 = this.O;
        final byte b = 1;
        if (i2 == i3) {
            if (tl_starsRating2.stars <= 0) {
                this.a = 0.0f;
                joVar2.setText("");
                joVar.setText(wi6.M0(2131744654, null));
                setRatingPaintColorKey(p0c.fk);
                this.M = true;
                z = false;
            } else {
                z = false;
                if (tl_starsRating2.next_level_stars == 0) {
                    this.a = 1.0f;
                    joVar2.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(i3 - 1)));
                    joVar.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j = tl_starsRating2.current_level_stars;
                    this.a = u7f.a((r10 - j) / (r5 - j), 0.0f, 1.0f);
                    joVar2.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating2.level)));
                    joVar.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.U = true;
            boolean z2 = z;
            this.V = z2;
            this.W = z2;
            this.b0 = this.n;
            qp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            i((int) tl_starsRating2.stars, (int) tl_starsRating2.next_level_stars);
            return;
        }
        if (i3 > i2) {
            if (tl_starsRating.stars <= 0) {
                this.M = true;
            }
            this.a = 1.0f;
            this.U = true;
            this.V = false;
            this.W = true;
            this.b0 = this.n;
            qp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = joVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).start();
            joVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(a73Var).start();
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            final byte b2 = 0;
            Runnable runnable = new Runnable(this) { // from class: sa6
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
                            int i4 = LimitPreviewView.p0;
                            limitPreviewView.f(tl_starsRating3);
                            break;
                        default:
                            int i5 = LimitPreviewView.p0;
                            limitPreviewView.g(tl_starsRating3);
                            break;
                    }
                }
            };
            this.l0 = runnable;
            bm.h3(runnable, 600L);
            return;
        }
        if (i3 < i2) {
            setRatingPaintColorKey(i);
            this.M = false;
            if (tl_starsRating.stars <= 0) {
                this.M = true;
            }
            this.a = 0.0f;
            this.U = true;
            this.V = false;
            this.W = true;
            this.b0 = this.n;
            qp0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = joVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            a73 a73Var2 = a73.h;
            duration2.setInterpolator(a73Var2).start();
            joVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(a73Var2).start();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            Runnable runnable2 = new Runnable(this) { // from class: sa6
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
                            int i4 = LimitPreviewView.p0;
                            limitPreviewView.f(tl_starsRating3);
                            break;
                        default:
                            int i5 = LimitPreviewView.p0;
                            limitPreviewView.g(tl_starsRating3);
                            break;
                    }
                }
            };
            this.l0 = runnable2;
            bm.h3(runnable2, 600L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.F == null) {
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
        return this.f0 != null;
    }

    public final void f(TL_stars.Tl_starsRating tl_starsRating) {
        boolean z;
        this.l0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.M = false;
            setRatingPaintColorKey(p0c.xi);
            long j = tl_starsRating.stars;
            jo joVar = this.w;
            jo joVar2 = this.O;
            if (j <= 0) {
                this.a = 0.0f;
                joVar2.setText("");
                joVar.setText(wi6.M0(2131744654, null));
                setRatingPaintColorKey(p0c.fk);
                this.M = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = u7f.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    joVar2.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level)));
                    joVar.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(0.0f);
                    wa6 wa6Var = this.e;
                    wa6Var.setScaleX(0.6f);
                    wa6Var.setScaleY(0.6f);
                    wa6Var.setAlpha(0.0f);
                    this.U = true;
                    this.V = true;
                    this.W = z;
                    this.b0 = this.n;
                    this.J.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    a73 a73Var = a73.h;
                    duration.setInterpolator(a73Var).start();
                    joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(a73Var).start();
                    setPremiumCountColor(this.M);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                joVar2.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level - 1)));
                joVar.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(0.0f);
            wa6 wa6Var2 = this.e;
            wa6Var2.setScaleX(0.6f);
            wa6Var2.setScaleY(0.6f);
            wa6Var2.setAlpha(0.0f);
            this.U = true;
            this.V = true;
            this.W = z;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            a73 a73Var2 = a73.h;
            duration2.setInterpolator(a73Var2).start();
            joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(a73Var2).start();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        }
    }

    public final void g(TL_stars.Tl_starsRating tl_starsRating) {
        boolean z;
        this.l0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.M = false;
            setRatingPaintColorKey(p0c.xi);
            long j = tl_starsRating.stars;
            jo joVar = this.w;
            jo joVar2 = this.O;
            if (j <= 0) {
                this.a = 0.5f;
                joVar2.setText("");
                joVar.setText(wi6.M0(2131744654, null));
                setRatingPaintColorKey(p0c.fk);
                this.M = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = u7f.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    joVar2.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level)));
                    joVar.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(1.0f);
                    wa6 wa6Var = this.e;
                    wa6Var.setScaleX(0.6f);
                    wa6Var.setScaleY(0.6f);
                    wa6Var.setAlpha(0.0f);
                    this.U = true;
                    this.V = true;
                    this.W = z;
                    this.b0 = this.n;
                    this.J.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    a73 a73Var = a73.h;
                    duration.setInterpolator(a73Var).start();
                    joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(a73Var).start();
                    setPremiumCountColor(this.M);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                joVar2.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level - 1)));
                joVar.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(1.0f);
            wa6 wa6Var2 = this.e;
            wa6Var2.setScaleX(0.6f);
            wa6Var2.setScaleY(0.6f);
            wa6Var2.setAlpha(0.0f);
            this.U = true;
            this.V = true;
            this.W = z;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            a73 a73Var2 = a73.h;
            duration2.setInterpolator(a73Var2).start();
            joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(a73Var2).start();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        }
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        jo joVar = this.O;
        jo joVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            joVar.setText(wi6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            joVar2.setText(wi6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = u7f.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            joVar.setText(wi6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level)));
            joVar2.setText(wi6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) joVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(tL_premium_boostsStatus.boosts, false);
        this.Q = true;
    }

    public final void i(int i, int i2) {
        boolean z = false;
        if (i < 0) {
            j(i, false);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(new gp2(this.r, 0), 0, 1, 0);
        byte b = 2;
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) (i > 1200 ? wi6.S(null, i) : wi6.E(i, ',')));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        spannableStringBuilder.append((CharSequence) (i2 > 1200 ? wi6.S(null, i2) : wi6.E(i2, ',')));
        spannableStringBuilder.setSpan(new ml(b, xw7.z2, z), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        wa6 wa6Var = this.e;
        wa6Var.f = spannableStringBuilder;
        wa6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        gp2 gp2Var;
        byte b = 0;
        if (i < 0) {
            gp2Var = new gp2(R.drawable.warning_sign, 0);
        } else {
            gp2Var = new gp2(this.r, 0);
            float f = this.s;
            gp2Var.I = f;
            gp2Var.J = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b2 = 1;
        spannableStringBuilder.append((CharSequence) "d").setSpan(gp2Var, 0, 1, 0);
        if (i >= 0 || !this.i0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) wi6.E(i, ','));
        }
        wa6 wa6Var = this.e;
        if (z) {
            SpannableStringBuilder spannableStringBuilder2 = wa6Var.f;
            wa6Var.f = spannableStringBuilder;
            TextPaint textPaint = wa6Var.c;
            ArrayList arrayList = wa6Var.h;
            if (wa6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(wa6Var.f);
                int length = wa6Var.f.length() - 1;
                int i2 = 0;
                while (length >= 0) {
                    char charAt = length < spannableStringBuilder2.length() ? spannableStringBuilder2.charAt(length) : ' ';
                    if (charAt != wa6Var.f.charAt(length) && Character.isDigit(wa6Var.f.charAt(length))) {
                        va6 va6Var = new va6();
                        arrayList.add(va6Var);
                        va6Var.e = wa6Var.d.getSecondaryHorizontal(length);
                        va6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(charAt);
                        int i4 = (int) wa6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = va6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(wa6Var.f.charAt(length)), textPaint, (int) wa6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new t03(b2), length, length + 1, 0);
                        i2 = i3;
                    }
                    length--;
                }
                wa6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, bm.M(12.0f) + ((int) wa6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    wa6Var.r = true;
                    va6 va6Var2 = (va6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    va6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new ta6(wa6Var, va6Var2, b));
                    va6Var2.f.addListener(new ua6(wa6Var, va6Var2, b2));
                    va6Var2.f.setInterpolator(a73.g);
                    va6Var2.f.setDuration(250L);
                    va6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    va6Var2.f.start();
                }
            }
        } else {
            wa6Var.f = spannableStringBuilder;
        }
        wa6Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.N = true;
        setRatingPaintColorKey(p0c.xi);
        this.a = bm.B1(j, starGiftUpgradePrice.upgrade_stars, starGiftUpgradePrice2.upgrade_stars);
        this.O.setText(wi6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = wi6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        jo joVar = this.w;
        joVar.setText(H);
        ((FrameLayout.LayoutParams) joVar.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        j((int) j, false);
        this.Q = true;
        this.R = true;
        this.S = true;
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
        boolean z4 = this.a0;
        float f7 = 0.5f;
        wa6 wa6Var = this.e;
        if (!z4 && !this.U && (this.d || wa6Var == null || !this.I || this.K)) {
            if (this.Q) {
                if (this.V || this.W) {
                    return;
                }
                wa6Var.setAlpha(1.0f);
                wa6Var.setScaleX(1.0f);
                wa6Var.setScaleY(1.0f);
                return;
            }
            if (!this.K) {
                if (wa6Var != null) {
                    wa6Var.setAlpha(0.0f);
                    return;
                }
                return;
            }
            float measuredWidth2 = (((getMeasuredWidth() - (r0 << 1)) * 0.5f) + bm.M(14.0f)) - (wa6Var.getMeasuredWidth() / 2.0f);
            if (this.d) {
                wa6Var.setAlpha(1.0f);
                wa6Var.setScaleX(1.0f);
                wa6Var.setScaleY(1.0f);
            } else if (this.I) {
                this.d = true;
                wa6Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator()).start();
            } else {
                wa6Var.setAlpha(0.0f);
                wa6Var.setScaleX(0.0f);
                wa6Var.setScaleY(0.0f);
            }
            wa6Var.setTranslationX(measuredWidth2);
            return;
        }
        int M = bm.M(14.0f);
        int i5 = 0;
        boolean z5 = this.U || this.a0;
        this.a0 = false;
        this.U = false;
        float translationX = z5 ? wa6Var.getTranslationX() : 0.0f;
        float f8 = M;
        int i6 = M << 1;
        float max = (Math.max(this.n, (getMeasuredWidth() - i6) * this.y) + f8) - (wa6Var.getMeasuredWidth() / 2.0f);
        if (this.R) {
            float f9 = wa6Var.s;
            measuredWidth = Utilities.i(max, (getMeasuredWidth() - M) - wa6Var.getMeasuredWidth(), f8);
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
                f3 = Utilities.i((this.n - (measuredWidth - f8)) / wa6Var.getMeasuredWidth(), 1.0f, 0.0f);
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
            if (f8 > (getMeasuredWidth() - M) - wa6Var.getMeasuredWidth()) {
                measuredWidth = (getMeasuredWidth() - M) - wa6Var.getMeasuredWidth();
                f4 = measuredWidth;
                f2 = f;
                f3 = 1.0f;
            } else {
                f2 = f;
                f3 = f7;
                f4 = f8;
            }
        }
        final boolean z6 = this.V;
        final boolean z7 = this.W;
        if (!z6 && !z7) {
            wa6Var.setAlpha(1.0f);
        }
        wa6Var.setTranslationX(translationX);
        wa6Var.setPivotX(wa6Var.getMeasuredWidth() / 2.0f);
        wa6Var.setPivotY(wa6Var.getMeasuredHeight());
        if (!z5) {
            wa6Var.setScaleX(0.0f);
            wa6Var.setScaleY(0.0f);
            TextPaint textPaint2 = wa6Var.c;
            ArrayList arrayList = wa6Var.h;
            arrayList.clear();
            LimitPreviewView limitPreviewView = wa6Var.E;
            if (!limitPreviewView.Q || limitPreviewView.b != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wa6Var.f);
                int i8 = 0;
                boolean z8 = true;
                while (i8 < wa6Var.f.length()) {
                    if (Character.isDigit(wa6Var.f.charAt(i8))) {
                        va6 va6Var = new va6();
                        arrayList.add(va6Var);
                        f6 = f2;
                        va6Var.e = wa6Var.d.getSecondaryHorizontal(i8);
                        va6Var.d = z8;
                        if (i5 >= 1) {
                            z8 = !z8;
                            i5 = 0;
                        }
                        i5++;
                        int charAt = wa6Var.f.charAt(i8) - '0';
                        int i9 = charAt == 0 ? 10 : charAt;
                        z3 = z5;
                        int i10 = 1;
                        while (i10 <= i9) {
                            int i11 = i9;
                            TextPaint textPaint3 = textPaint2;
                            va6Var.b.add(new StaticLayout(String.valueOf(i10 == 10 ? 0 : i10), textPaint3, (int) wa6Var.e, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
                            i10++;
                            textPaint2 = textPaint3;
                            i9 = i11;
                        }
                        textPaint = textPaint2;
                        spannableStringBuilder.setSpan(new t03((byte) 1), i8, i8 + 1, 0);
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
                wa6Var.n = new StaticLayout(spannableStringBuilder, textPaint2, bm.M(12.0f) + ((int) wa6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    wa6Var.r = true;
                    va6 va6Var2 = (va6) arrayList.get(i12);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    va6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new ta6(wa6Var, va6Var2, (byte) 1));
                    va6Var2.f.addListener(new ua6(wa6Var, va6Var2, (byte) 0));
                    va6Var2.f.setInterpolator(a73.g);
                    va6Var2.f.setDuration(750L);
                    va6Var2.f.setStartDelay(((arrayList.size() - 1) - i12) * 60);
                    va6Var2.f.start();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.j0 = ofFloat2;
                final float f10 = this.n;
                if (z2) {
                    this.n = this.b0;
                }
                final boolean z9 = !this.k0;
                this.k0 = true;
                final float f11 = f3;
                final float f12 = translationX;
                final float f13 = f5;
                final boolean z10 = z2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ra6
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i13 = LimitPreviewView.p0;
                        LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                        wa6 wa6Var2 = limitPreviewView2.e;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float min = Math.min(1.0f, floatValue);
                        if (floatValue > 1.0f && z9) {
                            if (!limitPreviewView2.H) {
                                limitPreviewView2.H = true;
                                try {
                                    wa6Var2.performHapticFeedback(3);
                                } catch (Exception unused) {
                                }
                            }
                            wa6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.c0);
                        } else if (!limitPreviewView2.k0) {
                            wa6Var2.setRotation(limitPreviewView2.c0);
                        }
                        if (valueAnimator == limitPreviewView2.j0) {
                            wa6Var2.setTranslationX(bm.V1(f12, f4, min));
                            float V1 = bm.V1(f13, f11, min);
                            if (wa6Var2.s != V1) {
                                wa6Var2.s = V1;
                                wa6Var2.w = true;
                                wa6Var2.invalidate();
                            }
                            wa6Var2.setPivotX(wa6Var2.getMeasuredWidth() * V1);
                        }
                        float min2 = Math.min(1.0f, 2.0f * min);
                        if (z10) {
                            limitPreviewView2.n = (int) bm.V1(limitPreviewView2.b0, f10, min);
                            limitPreviewView2.J.invalidate();
                        } else {
                            wa6Var2.setScaleX(min2);
                            wa6Var2.setScaleY(min2);
                        }
                        if (z6) {
                            wa6Var2.setScaleX(bm.V1(0.6f, 1.0f, floatValue));
                            wa6Var2.setScaleY(bm.V1(0.6f, 1.0f, floatValue));
                            wa6Var2.setAlpha(floatValue);
                        } else if (z7) {
                            float f14 = 1.0f - floatValue;
                            wa6Var2.setScaleX(bm.V1(0.6f, 1.0f, f14));
                            wa6Var2.setScaleY(bm.V1(0.6f, 1.0f, f14));
                            wa6Var2.setAlpha(f14);
                        }
                    }
                });
                this.j0.addListener(new xk4((byte) 9, this, z9));
                this.j0.setInterpolator(new OvershootInterpolator());
                if (this.a0) {
                    ValueAnimator valueAnimator = this.j0;
                    if (z7) {
                        valueAnimator.setInterpolator(a73.i);
                        this.j0.setDuration(320L);
                    } else if (z6) {
                        valueAnimator.setInterpolator(a73.h);
                        this.j0.setDuration(500L);
                    } else {
                        valueAnimator.setDuration(1000L);
                        this.j0.setStartDelay(200L);
                    }
                } else {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new kd4((Object) this, (byte) 27));
                    ofFloat3.setDuration(500L);
                    ofFloat3.start();
                    this.j0.setDuration(600L);
                }
                this.j0.start();
                this.d = true;
            }
        }
        f5 = f2;
        z2 = z5;
        ValueAnimator ofFloat22 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.j0 = ofFloat22;
        final float f102 = this.n;
        if (z2) {
        }
        final boolean z92 = !this.k0;
        this.k0 = true;
        final float f112 = f3;
        final float f122 = translationX;
        final float f132 = f5;
        final boolean z102 = z2;
        ofFloat22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ra6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i13 = LimitPreviewView.p0;
                LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                wa6 wa6Var2 = limitPreviewView2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float min = Math.min(1.0f, floatValue);
                if (floatValue > 1.0f && z92) {
                    if (!limitPreviewView2.H) {
                        limitPreviewView2.H = true;
                        try {
                            wa6Var2.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    wa6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.c0);
                } else if (!limitPreviewView2.k0) {
                    wa6Var2.setRotation(limitPreviewView2.c0);
                }
                if (valueAnimator2 == limitPreviewView2.j0) {
                    wa6Var2.setTranslationX(bm.V1(f122, f4, min));
                    float V1 = bm.V1(f132, f112, min);
                    if (wa6Var2.s != V1) {
                        wa6Var2.s = V1;
                        wa6Var2.w = true;
                        wa6Var2.invalidate();
                    }
                    wa6Var2.setPivotX(wa6Var2.getMeasuredWidth() * V1);
                }
                float min2 = Math.min(1.0f, 2.0f * min);
                if (z102) {
                    limitPreviewView2.n = (int) bm.V1(limitPreviewView2.b0, f102, min);
                    limitPreviewView2.J.invalidate();
                } else {
                    wa6Var2.setScaleX(min2);
                    wa6Var2.setScaleY(min2);
                }
                if (z6) {
                    wa6Var2.setScaleX(bm.V1(0.6f, 1.0f, floatValue));
                    wa6Var2.setScaleY(bm.V1(0.6f, 1.0f, floatValue));
                    wa6Var2.setAlpha(floatValue);
                } else if (z7) {
                    float f14 = 1.0f - floatValue;
                    wa6Var2.setScaleX(bm.V1(0.6f, 1.0f, f14));
                    wa6Var2.setScaleY(bm.V1(0.6f, 1.0f, f14));
                    wa6Var2.setAlpha(f14);
                }
            }
        });
        this.j0.addListener(new xk4((byte) 9, this, z92));
        this.j0.setInterpolator(new OvershootInterpolator());
        if (this.a0) {
        }
        this.j0.start();
        this.d = true;
    }

    public void setBagePosition(float f) {
        this.y = u7f.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(xa6 xa6Var) {
        this.f0 = xa6Var;
    }

    public void setHideNegativeValues(boolean z) {
        this.i0 = z;
    }

    public void setIconScale(float f) {
        this.s = f;
    }

    public void setParentViewForGradien(ViewGroup viewGroup) {
        this.E = viewGroup;
    }

    public void setStarRating(TL_stars.Tl_starsRating tl_starsRating) {
        this.M = false;
        setRatingPaintColorKey(p0c.xi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        jo joVar = this.O;
        jo joVar2 = this.w;
        if (j2 <= 0) {
            this.a = 0.5f;
            joVar.setText("");
            joVar2.setText(wi6.M0(2131744654, null));
            setRatingPaintColorKey(p0c.fk);
            this.M = true;
        } else {
            if (tl_starsRating.next_level_stars == 0) {
                this.a = 1.0f;
                joVar.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level - 1)));
                joVar2.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = u7f.a((j2 - j) / (r12 - j), 0.0f, 1.0f);
                joVar.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level)));
                joVar2.setText(wi6.a0(null, null, 2131744655, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) joVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        setPremiumCountColor(this.M);
        setDefaultTextColor(true);
        i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        this.Q = true;
        this.R = true;
        this.S = true;
    }

    public void setStaticGradinet(ov8 ov8Var) {
        this.F = ov8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = u7f.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.a0 = true;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
        }
        jo joVar = this.w;
        ((FrameLayout.LayoutParams) joVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        this.O.setText("0");
        joVar.setText(String.valueOf(i2));
        j(i, false);
        this.Q = true;
        this.R = true;
    }

    public void setType(int i) {
        jo joVar = this.w;
        int i2 = this.r;
        wa6 wa6Var = this.e;
        if (i == 6) {
            if (wa6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new gp2(i2, 0), 0, 1, 0);
                spannableStringBuilder.append((CharSequence) (znc.h(znc.t0).p() ? "4 GB" : "2 GB"));
                wa6Var.f = spannableStringBuilder;
            }
            joVar.setText("4 GB");
            return;
        }
        if (i == 11) {
            if (wa6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new gp2(i2, 0), 0, 1, 0);
                wa6Var.f = spannableStringBuilder2;
            }
            joVar.setText("");
        }
    }

    @Override // h0c
    public final void updateColors() {
        jo joVar;
        jo joVar2;
        k0c k0cVar = this.T;
        try {
            if (this.o0 && (joVar2 = this.O) != null) {
                joVar2.setTextColor(p0c.u0(p0c.A6, k0cVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            if (this.m0 && (joVar = this.w) != null) {
                joVar.setTextColor(p0c.u0(p0c.A6, k0cVar));
            }
            int i = this.n0;
            if (i >= 0) {
                this.L.setColor(p0c.u0(i, k0cVar));
                qp0 qp0Var = this.J;
                if (qp0Var != null) {
                    qp0Var.invalidate();
                }
                wa6 wa6Var = this.e;
                if (wa6Var != null) {
                    wa6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, k0c k0cVar) {
        this(context, i, i2, i3, 0.5f, k0cVar);
    }
}

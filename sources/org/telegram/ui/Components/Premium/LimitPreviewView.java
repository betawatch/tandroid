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
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class LimitPreviewView extends LinearLayout implements ypd {
    public static final /* synthetic */ int s0 = 0;
    public ViewGroup H;
    public z09 I;
    public int J;
    public boolean K;
    public boolean L;
    public final dr0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final ip R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final bqd W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final og6 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public pg6 i0;
    public final kp3 j0;
    public final kp3 k0;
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
    public final ip w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, bqd bqdVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = bqdVar;
        this.a = lzg.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, an.M(16.0f), 0, 0);
            og6 og6Var = new og6(this, context);
            this.e = og6Var;
            j(i2, false);
            og6Var.setPadding(an.M(19.0f), an.M(6.0f), an.M(19.0f), an.M(14.0f));
            addView(og6Var, hyg.p(-2, -2, 0.0f, 3));
        }
        kp3 kp3Var = new kp3(this, context, true);
        this.j0 = kp3Var;
        ip ipVar = new ip(context, false, false, false);
        this.R = ipVar;
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        ipVar.setText(oo6.M0(2131748620, null));
        ipVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(an.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        hrd.X(textView, fqd.A6, bqdVar);
        if (oo6.a0) {
            kp3Var.addView(ipVar, hyg.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            kp3Var.addView(textView, hyg.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            kp3Var.addView(ipVar, hyg.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            kp3Var.addView(textView, hyg.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        kp3 kp3Var2 = new kp3(this, context, false);
        this.k0 = kp3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(an.o());
        textView2.setText(oo6.M0(2131748618, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        ip ipVar2 = new ip(context, false, false, false);
        this.w = ipVar2;
        ipVar2.setTextSize(an.M(14.0f));
        ipVar2.setTypeface(an.o());
        ipVar2.setText(String.format("%d", Integer.valueOf(i3)));
        ipVar2.setGravity(21);
        setPremiumCountColor(true);
        if (oo6.a0) {
            kp3Var2.addView(textView2, hyg.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            kp3Var2.addView(ipVar2, hyg.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            kp3Var2.addView(textView2, hyg.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            kp3Var2.addView(ipVar2, hyg.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        dr0 dr0Var = new dr0(this, context, bqdVar);
        this.M = dr0Var;
        dr0Var.addView(kp3Var, hyg.c(30.0f, -1));
        dr0Var.addView(kp3Var2, hyg.c(30.0f, -1));
        addView(dr0Var, hyg.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        this.n = f >= 1.0f ? this.M.getMeasuredWidth() : 0;
        float M = an.M(14.0f);
        float max = Math.max(this.n, (getMeasuredWidth() - (r0 << 1)) * f) + M;
        og6 og6Var = this.e;
        og6Var.setTranslationX(Utilities.i(max - (og6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - r0) - og6Var.getMeasuredWidth(), M));
        if (og6Var.s != f) {
            og6Var.s = f;
            og6Var.w = true;
            og6Var.invalidate();
        }
        og6Var.setPivotX(og6Var.getMeasuredWidth() * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultTextColor(boolean z) {
        this.r0 = !z;
        this.R.setTextColor(z ? -1 : fqd.u0(fqd.A6, this.W));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPremiumCountColor(boolean z) {
        this.p0 = !z;
        this.w.setTextColor(z ? -1 : fqd.u0(fqd.A6, this.W));
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(fqd.u0(i, this.W));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        an.r(this.o0);
        this.o0 = null;
        int i = fqd.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        dr0 dr0Var = this.M;
        ip ipVar = this.w;
        ip ipVar2 = this.R;
        final byte b = 1;
        if (i2 == i3) {
            if (tl_starsRating2.stars <= 0) {
                this.a = 0.0f;
                ipVar2.setText("");
                ipVar.setText(oo6.M0(2131744626, null));
                setRatingPaintColorKey(fqd.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                if (tl_starsRating2.next_level_stars == 0) {
                    this.a = 1.0f;
                    ipVar2.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(i3 - 1)));
                    ipVar.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j = tl_starsRating2.current_level_stars;
                    this.a = lzg.a((r10 - j) / (r5 - j), 0.0f, 1.0f);
                    ipVar2.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating2.level)));
                    ipVar.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            dr0Var.requestLayout();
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
            dr0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = ipVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            c93 c93Var = c93.h;
            duration.setInterpolator(c93Var).start();
            ipVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(c93Var).start();
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            final byte b2 = 0;
            Runnable runnable = new Runnable(this) { // from class: kg6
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
            an.i3(runnable, 600L);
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
            dr0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = ipVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            c93 c93Var2 = c93.h;
            duration2.setInterpolator(c93Var2).start();
            ipVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(c93Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            Runnable runnable2 = new Runnable(this) { // from class: kg6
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
            an.i3(runnable2, 600L);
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
            setRatingPaintColorKey(fqd.xi);
            long j = tl_starsRating.stars;
            ip ipVar = this.w;
            ip ipVar2 = this.R;
            if (j <= 0) {
                this.a = 0.0f;
                ipVar2.setText("");
                ipVar.setText(oo6.M0(2131744626, null));
                setRatingPaintColorKey(fqd.fk);
                this.P = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = lzg.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    ipVar2.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
                    ipVar.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(0.0f);
                    og6 og6Var = this.e;
                    og6Var.setScaleX(0.6f);
                    og6Var.setScaleY(0.6f);
                    og6Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    c93 c93Var = c93.h;
                    duration.setInterpolator(c93Var).start();
                    ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(c93Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                ipVar2.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level - 1)));
                ipVar.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(0.0f);
            og6 og6Var2 = this.e;
            og6Var2.setScaleX(0.6f);
            og6Var2.setScaleY(0.6f);
            og6Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            c93 c93Var2 = c93.h;
            duration2.setInterpolator(c93Var2).start();
            ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(c93Var2).start();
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
            setRatingPaintColorKey(fqd.xi);
            long j = tl_starsRating.stars;
            ip ipVar = this.w;
            ip ipVar2 = this.R;
            if (j <= 0) {
                this.a = 0.5f;
                ipVar2.setText("");
                ipVar.setText(oo6.M0(2131744626, null));
                setRatingPaintColorKey(fqd.fk);
                this.P = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = lzg.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    ipVar2.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
                    ipVar.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(1.0f);
                    og6 og6Var = this.e;
                    og6Var.setScaleX(0.6f);
                    og6Var.setScaleY(0.6f);
                    og6Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    c93 c93Var = c93.h;
                    duration.setInterpolator(c93Var).start();
                    ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(c93Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                ipVar2.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level - 1)));
                ipVar.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(1.0f);
            og6 og6Var2 = this.e;
            og6Var2.setScaleX(0.6f);
            og6Var2.setScaleY(0.6f);
            og6Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            c93 c93Var2 = c93.h;
            duration2.setInterpolator(c93Var2).start();
            ipVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(c93Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        }
    }

    public final void h(goc gocVar, boolean z) {
        int i;
        int i2 = gocVar.current_level_boosts;
        int i3 = gocVar.boosts;
        ip ipVar = this.R;
        ip ipVar2 = this.w;
        if ((i2 == i3 && z) || (i = gocVar.next_level_boosts) == 0) {
            this.a = 1.0f;
            ipVar.setText(oo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(gocVar.level - 1)));
            ipVar2.setText(oo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(gocVar.level)));
        } else {
            this.a = lzg.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            ipVar.setText(oo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(gocVar.level)));
            ipVar2.setText(oo6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(gocVar.level + 1)));
        }
        ((FrameLayout.LayoutParams) ipVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(gocVar.boosts, false);
        this.T = true;
    }

    public final void i(int i, int i2) {
        boolean z = false;
        if (i < 0) {
            j(i, false);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(new gr2(this.r, 0), 0, 1, 0);
        byte b = 2;
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) (i > 1200 ? oo6.S(null, i) : oo6.E(i, ',')));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        spannableStringBuilder.append((CharSequence) (i2 > 1200 ? oo6.S(null, i2) : oo6.E(i2, ',')));
        spannableStringBuilder.setSpan(new lm(b, q28.z2, z), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        og6 og6Var = this.e;
        og6Var.f = spannableStringBuilder;
        og6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        gr2 gr2Var;
        byte b = 0;
        if (i < 0) {
            gr2Var = new gr2(R.drawable.warning_sign, 0);
        } else {
            gr2Var = new gr2(this.r, 0);
            float f = this.s;
            gr2Var.L = f;
            gr2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b2 = 1;
        spannableStringBuilder.append((CharSequence) "d").setSpan(gr2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) oo6.E(i, ','));
        }
        og6 og6Var = this.e;
        if (z) {
            SpannableStringBuilder spannableStringBuilder2 = og6Var.f;
            og6Var.f = spannableStringBuilder;
            TextPaint textPaint = og6Var.c;
            ArrayList arrayList = og6Var.h;
            if (og6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(og6Var.f);
                int length = og6Var.f.length() - 1;
                int i2 = 0;
                while (length >= 0) {
                    char charAt = length < spannableStringBuilder2.length() ? spannableStringBuilder2.charAt(length) : ' ';
                    if (charAt != og6Var.f.charAt(length) && Character.isDigit(og6Var.f.charAt(length))) {
                        ng6 ng6Var = new ng6();
                        arrayList.add(ng6Var);
                        ng6Var.e = og6Var.d.getSecondaryHorizontal(length);
                        ng6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(charAt);
                        int i4 = (int) og6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = ng6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(og6Var.f.charAt(length)), textPaint, (int) og6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new u23(b2), length, length + 1, 0);
                        i2 = i3;
                    }
                    length--;
                }
                og6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, an.M(12.0f) + ((int) og6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    og6Var.r = true;
                    ng6 ng6Var2 = (ng6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ng6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new lg6(og6Var, ng6Var2, b));
                    ng6Var2.f.addListener(new mg6(og6Var, ng6Var2, b2));
                    ng6Var2.f.setInterpolator(c93.g);
                    ng6Var2.f.setDuration(250L);
                    ng6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    ng6Var2.f.start();
                }
            }
        } else {
            og6Var.f = spannableStringBuilder;
        }
        og6Var.requestLayout();
    }

    public final void k(y7c y7cVar, long j, y7c y7cVar2) {
        this.Q = true;
        setRatingPaintColorKey(fqd.xi);
        this.a = an.B1(j, y7cVar.upgrade_stars, y7cVar2.upgrade_stars);
        this.R.setText(oo6.H(',', "Stars", (int) y7cVar.upgrade_stars));
        String H = oo6.H(',', "Stars", (int) y7cVar2.upgrade_stars);
        ip ipVar = this.w;
        ipVar.setText(H);
        ((FrameLayout.LayoutParams) ipVar.getLayoutParams()).gravity = 5;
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02aa  */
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
        og6 og6Var = this.e;
        if (!z4 && !this.a0 && (this.d || og6Var == null || !this.L || this.N)) {
            if (this.T) {
                if (this.b0 || this.c0) {
                    return;
                }
                og6Var.setAlpha(1.0f);
                og6Var.setScaleX(1.0f);
                og6Var.setScaleY(1.0f);
                return;
            }
            if (!this.N) {
                if (og6Var != null) {
                    og6Var.setAlpha(0.0f);
                    return;
                }
                return;
            }
            float measuredWidth2 = (((getMeasuredWidth() - (r0 << 1)) * 0.5f) + an.M(14.0f)) - (og6Var.getMeasuredWidth() / 2.0f);
            if (this.d) {
                og6Var.setAlpha(1.0f);
                og6Var.setScaleX(1.0f);
                og6Var.setScaleY(1.0f);
            } else if (this.L) {
                this.d = true;
                og6Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator()).start();
            } else {
                og6Var.setAlpha(0.0f);
                og6Var.setScaleX(0.0f);
                og6Var.setScaleY(0.0f);
            }
            og6Var.setTranslationX(measuredWidth2);
            return;
        }
        int M = an.M(14.0f);
        int i5 = 0;
        boolean z5 = this.a0 || this.d0;
        this.d0 = false;
        this.a0 = false;
        float translationX = z5 ? og6Var.getTranslationX() : 0.0f;
        float f8 = M;
        int i6 = M << 1;
        float max = (Math.max(this.n, (getMeasuredWidth() - i6) * this.y) + f8) - (og6Var.getMeasuredWidth() / 2.0f);
        if (this.U) {
            float f9 = og6Var.s;
            measuredWidth = Utilities.i(max, (getMeasuredWidth() - M) - og6Var.getMeasuredWidth(), f8);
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
                f3 = Utilities.i((this.n - (measuredWidth - f8)) / og6Var.getMeasuredWidth(), 1.0f, 0.0f);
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
            if (f8 > (getMeasuredWidth() - M) - og6Var.getMeasuredWidth()) {
                measuredWidth = (getMeasuredWidth() - M) - og6Var.getMeasuredWidth();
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
            og6Var.setAlpha(1.0f);
        }
        og6Var.setTranslationX(translationX);
        og6Var.setPivotX(og6Var.getMeasuredWidth() / 2.0f);
        og6Var.setPivotY(og6Var.getMeasuredHeight());
        if (!z5) {
            og6Var.setScaleX(0.0f);
            og6Var.setScaleY(0.0f);
            TextPaint textPaint2 = og6Var.c;
            ArrayList arrayList = og6Var.h;
            arrayList.clear();
            LimitPreviewView limitPreviewView = og6Var.H;
            if (!limitPreviewView.T || limitPreviewView.b != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(og6Var.f);
                boolean z8 = true;
                int i8 = 0;
                while (i8 < og6Var.f.length()) {
                    if (Character.isDigit(og6Var.f.charAt(i8))) {
                        ng6 ng6Var = new ng6();
                        arrayList.add(ng6Var);
                        f6 = f2;
                        ng6Var.e = og6Var.d.getSecondaryHorizontal(i8);
                        ng6Var.d = z8;
                        if (i5 >= 1) {
                            z8 = !z8;
                            i5 = 0;
                        }
                        i5++;
                        int charAt = og6Var.f.charAt(i8) - '0';
                        int i9 = charAt == 0 ? 10 : charAt;
                        z3 = z5;
                        int i10 = 1;
                        while (i10 <= i9) {
                            int i11 = i9;
                            TextPaint textPaint3 = textPaint2;
                            ng6Var.b.add(new StaticLayout(String.valueOf(i10 == 10 ? 0 : i10), textPaint3, (int) og6Var.e, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
                            i10++;
                            textPaint2 = textPaint3;
                            i9 = i11;
                        }
                        textPaint = textPaint2;
                        spannableStringBuilder.setSpan(new u23((byte) 1), i8, i8 + 1, 0);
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
                og6Var.n = new StaticLayout(spannableStringBuilder, textPaint2, an.M(12.0f) + ((int) og6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    og6Var.r = true;
                    ng6 ng6Var2 = (ng6) arrayList.get(i12);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ng6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new lg6(og6Var, ng6Var2, (byte) 1));
                    ng6Var2.f.addListener(new mg6(og6Var, ng6Var2, (byte) 0));
                    ng6Var2.f.setInterpolator(c93.g);
                    ng6Var2.f.setDuration(750L);
                    ng6Var2.f.setStartDelay(((arrayList.size() - 1) - i12) * 60);
                    ng6Var2.f.start();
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
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ig6
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i13 = LimitPreviewView.s0;
                        LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                        og6 og6Var2 = limitPreviewView2.e;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float min = Math.min(1.0f, floatValue);
                        if (floatValue > 1.0f && z9) {
                            if (!limitPreviewView2.K) {
                                limitPreviewView2.K = true;
                                try {
                                    og6Var2.performHapticFeedback(3);
                                } catch (Exception unused) {
                                }
                            }
                            og6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                        } else if (!limitPreviewView2.n0) {
                            og6Var2.setRotation(limitPreviewView2.f0);
                        }
                        if (valueAnimator == limitPreviewView2.m0) {
                            og6Var2.setTranslationX(an.V1(f12, f4, min));
                            float V1 = an.V1(f13, f11, min);
                            if (og6Var2.s != V1) {
                                og6Var2.s = V1;
                                og6Var2.w = true;
                                og6Var2.invalidate();
                            }
                            og6Var2.setPivotX(og6Var2.getMeasuredWidth() * V1);
                        }
                        float min2 = Math.min(1.0f, 2.0f * min);
                        if (z10) {
                            limitPreviewView2.n = (int) an.V1(limitPreviewView2.e0, f10, min);
                            limitPreviewView2.M.invalidate();
                        } else {
                            og6Var2.setScaleX(min2);
                            og6Var2.setScaleY(min2);
                        }
                        if (z6) {
                            og6Var2.setScaleX(an.V1(0.6f, 1.0f, floatValue));
                            og6Var2.setScaleY(an.V1(0.6f, 1.0f, floatValue));
                            og6Var2.setAlpha(floatValue);
                        } else if (z7) {
                            float f14 = 1.0f - floatValue;
                            og6Var2.setScaleX(an.V1(0.6f, 1.0f, f14));
                            og6Var2.setScaleY(an.V1(0.6f, 1.0f, f14));
                            og6Var2.setAlpha(f14);
                        }
                    }
                });
                this.m0.addListener(new op4((byte) 9, this, z9));
                this.m0.setInterpolator(new OvershootInterpolator());
                if (this.d0) {
                    ValueAnimator valueAnimator = this.m0;
                    if (z7) {
                        valueAnimator.setInterpolator(c93.i);
                        this.m0.setDuration(320L);
                    } else if (z6) {
                        valueAnimator.setInterpolator(c93.h);
                        this.m0.setDuration(500L);
                    } else {
                        valueAnimator.setDuration(1000L);
                        this.m0.setStartDelay(200L);
                    }
                } else {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new jg6(this, (byte) 0));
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
        ofFloat22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ig6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i13 = LimitPreviewView.s0;
                LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                og6 og6Var2 = limitPreviewView2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float min = Math.min(1.0f, floatValue);
                if (floatValue > 1.0f && z92) {
                    if (!limitPreviewView2.K) {
                        limitPreviewView2.K = true;
                        try {
                            og6Var2.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    og6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                } else if (!limitPreviewView2.n0) {
                    og6Var2.setRotation(limitPreviewView2.f0);
                }
                if (valueAnimator2 == limitPreviewView2.m0) {
                    og6Var2.setTranslationX(an.V1(f122, f4, min));
                    float V1 = an.V1(f132, f112, min);
                    if (og6Var2.s != V1) {
                        og6Var2.s = V1;
                        og6Var2.w = true;
                        og6Var2.invalidate();
                    }
                    og6Var2.setPivotX(og6Var2.getMeasuredWidth() * V1);
                }
                float min2 = Math.min(1.0f, 2.0f * min);
                if (z102) {
                    limitPreviewView2.n = (int) an.V1(limitPreviewView2.e0, f102, min);
                    limitPreviewView2.M.invalidate();
                } else {
                    og6Var2.setScaleX(min2);
                    og6Var2.setScaleY(min2);
                }
                if (z6) {
                    og6Var2.setScaleX(an.V1(0.6f, 1.0f, floatValue));
                    og6Var2.setScaleY(an.V1(0.6f, 1.0f, floatValue));
                    og6Var2.setAlpha(floatValue);
                } else if (z7) {
                    float f14 = 1.0f - floatValue;
                    og6Var2.setScaleX(an.V1(0.6f, 1.0f, f14));
                    og6Var2.setScaleY(an.V1(0.6f, 1.0f, f14));
                    og6Var2.setAlpha(f14);
                }
            }
        });
        this.m0.addListener(new op4((byte) 9, this, z92));
        this.m0.setInterpolator(new OvershootInterpolator());
        if (this.d0) {
        }
        this.m0.start();
        this.d = true;
    }

    public void setBagePosition(float f) {
        this.y = lzg.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(pg6 pg6Var) {
        this.i0 = pg6Var;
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
        setRatingPaintColorKey(fqd.xi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        ip ipVar = this.R;
        ip ipVar2 = this.w;
        if (j2 <= 0) {
            this.a = 0.5f;
            ipVar.setText("");
            ipVar2.setText(oo6.M0(2131744626, null));
            setRatingPaintColorKey(fqd.fk);
            this.P = true;
        } else {
            if (tl_starsRating.next_level_stars == 0) {
                this.a = 1.0f;
                ipVar.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level - 1)));
                ipVar2.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = lzg.a((j2 - j) / (r12 - j), 0.0f, 1.0f);
                ipVar.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level)));
                ipVar2.setText(oo6.a0(null, null, 2131744627, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) ipVar2.getLayoutParams()).gravity = 5;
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

    public void setStaticGradinet(z09 z09Var) {
        this.I = z09Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = lzg.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.d0 = true;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
        }
        ip ipVar = this.w;
        ((FrameLayout.LayoutParams) ipVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        this.R.setText("0");
        ipVar.setText(String.valueOf(i2));
        j(i, false);
        this.T = true;
        this.U = true;
    }

    public void setType(int i) {
        ip ipVar = this.w;
        int i2 = this.r;
        og6 og6Var = this.e;
        if (i == 6) {
            if (og6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new gr2(i2, 0), 0, 1, 0);
                spannableStringBuilder.append((CharSequence) (aee.h(aee.w0).p() ? "4 GB" : "2 GB"));
                og6Var.f = spannableStringBuilder;
            }
            ipVar.setText("4 GB");
            return;
        }
        if (i == 11) {
            if (og6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new gr2(i2, 0), 0, 1, 0);
                og6Var.f = spannableStringBuilder2;
            }
            ipVar.setText("");
        }
    }

    @Override // ypd
    public final void updateColors() {
        ip ipVar;
        ip ipVar2;
        bqd bqdVar = this.W;
        try {
            if (this.r0 && (ipVar2 = this.R) != null) {
                ipVar2.setTextColor(fqd.u0(fqd.A6, bqdVar));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            if (this.p0 && (ipVar = this.w) != null) {
                ipVar.setTextColor(fqd.u0(fqd.A6, bqdVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(fqd.u0(i, bqdVar));
                dr0 dr0Var = this.M;
                if (dr0Var != null) {
                    dr0Var.invalidate();
                }
                og6 og6Var = this.e;
                if (og6Var != null) {
                    og6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, bqd bqdVar) {
        this(context, i, i2, i3, 0.5f, bqdVar);
    }
}

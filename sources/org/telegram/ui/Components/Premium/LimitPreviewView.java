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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class LimitPreviewView extends LinearLayout implements c6c {
    public static final /* synthetic */ int s0 = 0;
    public ViewGroup H;
    public p09 I;
    public int J;
    public boolean K;
    public boolean L;
    public final iq0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final ko R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final f6c W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final of6 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public pf6 i0;
    public final no3 j0;
    public final no3 k0;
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
    public final ko w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, f6c f6cVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = f6cVar;
        this.a = dff.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, cm.M(16.0f), 0, 0);
            of6 of6Var = new of6(this, context);
            this.e = of6Var;
            j(i2, false);
            of6Var.setPadding(cm.M(19.0f), cm.M(6.0f), cm.M(19.0f), cm.M(14.0f));
            addView(of6Var, zdf.p(-2, -2, 0.0f, 3));
        }
        no3 no3Var = new no3(this, context, true);
        this.j0 = no3Var;
        ko koVar = new ko(context, false, false, false);
        this.R = koVar;
        koVar.setTextSize(cm.M(14.0f));
        koVar.setTypeface(cm.o());
        koVar.setText(on6.M0(2131748663, null));
        koVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(cm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        m7c.X(textView, j6c.A6, f6cVar);
        if (on6.a0) {
            no3Var.addView(koVar, zdf.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            no3Var.addView(textView, zdf.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            no3Var.addView(koVar, zdf.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            no3Var.addView(textView, zdf.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        no3 no3Var2 = new no3(this, context, false);
        this.k0 = no3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(cm.o());
        textView2.setText(on6.M0(2131748661, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        ko koVar2 = new ko(context, false, false, false);
        this.w = koVar2;
        koVar2.setTextSize(cm.M(14.0f));
        koVar2.setTypeface(cm.o());
        koVar2.setText(String.format("%d", Integer.valueOf(i3)));
        koVar2.setGravity(21);
        setPremiumCountColor(true);
        if (on6.a0) {
            no3Var2.addView(textView2, zdf.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            no3Var2.addView(koVar2, zdf.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            no3Var2.addView(textView2, zdf.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            no3Var2.addView(koVar2, zdf.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        iq0 iq0Var = new iq0(this, context, f6cVar);
        this.M = iq0Var;
        iq0Var.addView(no3Var, zdf.c(30.0f, -1));
        iq0Var.addView(no3Var2, zdf.c(30.0f, -1));
        addView(iq0Var, zdf.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        this.n = f >= 1.0f ? this.M.getMeasuredWidth() : 0;
        float M = cm.M(14.0f);
        float max = Math.max(this.n, (getMeasuredWidth() - (r0 << 1)) * f) + M;
        of6 of6Var = this.e;
        of6Var.setTranslationX(Utilities.i(max - (of6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - r0) - of6Var.getMeasuredWidth(), M));
        if (of6Var.s != f) {
            of6Var.s = f;
            of6Var.w = true;
            of6Var.invalidate();
        }
        of6Var.setPivotX(of6Var.getMeasuredWidth() * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultTextColor(boolean z) {
        this.r0 = !z;
        this.R.setTextColor(z ? -1 : j6c.u0(j6c.A6, this.W));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPremiumCountColor(boolean z) {
        this.p0 = !z;
        this.w.setTextColor(z ? -1 : j6c.u0(j6c.A6, this.W));
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(j6c.u0(i, this.W));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        cm.r(this.o0);
        this.o0 = null;
        int i = j6c.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        iq0 iq0Var = this.M;
        ko koVar = this.w;
        ko koVar2 = this.R;
        final byte b = 1;
        if (i2 == i3) {
            if (tl_starsRating2.stars <= 0) {
                this.a = 0.0f;
                koVar2.setText("");
                koVar.setText(on6.M0(2131744697, null));
                setRatingPaintColorKey(j6c.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                if (tl_starsRating2.next_level_stars == 0) {
                    this.a = 1.0f;
                    koVar2.setText(on6.a0(null, null, 2131744698, Integer.valueOf(i3 - 1)));
                    koVar.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j = tl_starsRating2.current_level_stars;
                    this.a = dff.a((r10 - j) / (r5 - j), 0.0f, 1.0f);
                    koVar2.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating2.level)));
                    koVar.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            iq0Var.requestLayout();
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
            iq0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = koVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).start();
            koVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(i83Var).start();
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            final byte b2 = 0;
            Runnable runnable = new Runnable(this) { // from class: kf6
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
            cm.g3(runnable, 600L);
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
            iq0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = koVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            i83 i83Var2 = i83.h;
            duration2.setInterpolator(i83Var2).start();
            koVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(i83Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            Runnable runnable2 = new Runnable(this) { // from class: kf6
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
            cm.g3(runnable2, 600L);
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
            setRatingPaintColorKey(j6c.xi);
            long j = tl_starsRating.stars;
            ko koVar = this.w;
            ko koVar2 = this.R;
            if (j <= 0) {
                this.a = 0.0f;
                koVar2.setText("");
                koVar.setText(on6.M0(2131744697, null));
                setRatingPaintColorKey(j6c.fk);
                this.P = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = dff.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    koVar2.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level)));
                    koVar.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(0.0f);
                    of6 of6Var = this.e;
                    of6Var.setScaleX(0.6f);
                    of6Var.setScaleY(0.6f);
                    of6Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = koVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    i83 i83Var = i83.h;
                    duration.setInterpolator(i83Var).start();
                    koVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i83Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                koVar2.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level - 1)));
                koVar.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(0.0f);
            of6 of6Var2 = this.e;
            of6Var2.setScaleX(0.6f);
            of6Var2.setScaleY(0.6f);
            of6Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = koVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            i83 i83Var2 = i83.h;
            duration2.setInterpolator(i83Var2).start();
            koVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i83Var2).start();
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
            setRatingPaintColorKey(j6c.xi);
            long j = tl_starsRating.stars;
            ko koVar = this.w;
            ko koVar2 = this.R;
            if (j <= 0) {
                this.a = 0.5f;
                koVar2.setText("");
                koVar.setText(on6.M0(2131744697, null));
                setRatingPaintColorKey(j6c.fk);
                this.P = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = dff.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    koVar2.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level)));
                    koVar.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(1.0f);
                    of6 of6Var = this.e;
                    of6Var.setScaleX(0.6f);
                    of6Var.setScaleY(0.6f);
                    of6Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = koVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    i83 i83Var = i83.h;
                    duration.setInterpolator(i83Var).start();
                    koVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i83Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                koVar2.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level - 1)));
                koVar.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(1.0f);
            of6 of6Var2 = this.e;
            of6Var2.setScaleX(0.6f);
            of6Var2.setScaleY(0.6f);
            of6Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = koVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            i83 i83Var2 = i83.h;
            duration2.setInterpolator(i83Var2).start();
            koVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i83Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        }
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        ko koVar = this.R;
        ko koVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            koVar.setText(on6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            koVar2.setText(on6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = dff.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            koVar.setText(on6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level)));
            koVar2.setText(on6.a0("BoostsLevel", null, 2131753147, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) koVar2.getLayoutParams()).gravity = 5;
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new mq2(this.r, 0), 0, 1, 0);
        byte b = 2;
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) (i > 1200 ? on6.S(null, i) : on6.E(i, ',')));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        spannableStringBuilder.append((CharSequence) (i2 > 1200 ? on6.S(null, i2) : on6.E(i2, ',')));
        spannableStringBuilder.setSpan(new nl(b, v18.z2, z), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        of6 of6Var = this.e;
        of6Var.f = spannableStringBuilder;
        of6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        mq2 mq2Var;
        byte b = 0;
        if (i < 0) {
            mq2Var = new mq2(R.drawable.warning_sign, 0);
        } else {
            mq2Var = new mq2(this.r, 0);
            float f = this.s;
            mq2Var.L = f;
            mq2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b2 = 1;
        spannableStringBuilder.append((CharSequence) "d").setSpan(mq2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) on6.E(i, ','));
        }
        of6 of6Var = this.e;
        if (z) {
            SpannableStringBuilder spannableStringBuilder2 = of6Var.f;
            of6Var.f = spannableStringBuilder;
            TextPaint textPaint = of6Var.c;
            ArrayList arrayList = of6Var.h;
            if (of6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(of6Var.f);
                int length = of6Var.f.length() - 1;
                int i2 = 0;
                while (length >= 0) {
                    char charAt = length < spannableStringBuilder2.length() ? spannableStringBuilder2.charAt(length) : ' ';
                    if (charAt != of6Var.f.charAt(length) && Character.isDigit(of6Var.f.charAt(length))) {
                        nf6 nf6Var = new nf6();
                        arrayList.add(nf6Var);
                        nf6Var.e = of6Var.d.getSecondaryHorizontal(length);
                        nf6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(charAt);
                        int i4 = (int) of6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = nf6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(of6Var.f.charAt(length)), textPaint, (int) of6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new b23(b2), length, length + 1, 0);
                        i2 = i3;
                    }
                    length--;
                }
                of6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, cm.M(12.0f) + ((int) of6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    of6Var.r = true;
                    nf6 nf6Var2 = (nf6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    nf6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new lf6(of6Var, nf6Var2, b));
                    nf6Var2.f.addListener(new mf6(of6Var, nf6Var2, b2));
                    nf6Var2.f.setInterpolator(i83.g);
                    nf6Var2.f.setDuration(250L);
                    nf6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    nf6Var2.f.start();
                }
            }
        } else {
            of6Var.f = spannableStringBuilder;
        }
        of6Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.Q = true;
        setRatingPaintColorKey(j6c.xi);
        this.a = cm.A1(j, starGiftUpgradePrice.upgrade_stars, starGiftUpgradePrice2.upgrade_stars);
        this.R.setText(on6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = on6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        ko koVar = this.w;
        koVar.setText(H);
        ((FrameLayout.LayoutParams) koVar.getLayoutParams()).gravity = 5;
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
        of6 of6Var = this.e;
        if (!z4 && !this.a0 && (this.d || of6Var == null || !this.L || this.N)) {
            if (this.T) {
                if (this.b0 || this.c0) {
                    return;
                }
                of6Var.setAlpha(1.0f);
                of6Var.setScaleX(1.0f);
                of6Var.setScaleY(1.0f);
                return;
            }
            if (!this.N) {
                if (of6Var != null) {
                    of6Var.setAlpha(0.0f);
                    return;
                }
                return;
            }
            float measuredWidth2 = (((getMeasuredWidth() - (r0 << 1)) * 0.5f) + cm.M(14.0f)) - (of6Var.getMeasuredWidth() / 2.0f);
            if (this.d) {
                of6Var.setAlpha(1.0f);
                of6Var.setScaleX(1.0f);
                of6Var.setScaleY(1.0f);
            } else if (this.L) {
                this.d = true;
                of6Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator()).start();
            } else {
                of6Var.setAlpha(0.0f);
                of6Var.setScaleX(0.0f);
                of6Var.setScaleY(0.0f);
            }
            of6Var.setTranslationX(measuredWidth2);
            return;
        }
        int M = cm.M(14.0f);
        int i5 = 0;
        boolean z5 = this.a0 || this.d0;
        this.d0 = false;
        this.a0 = false;
        float translationX = z5 ? of6Var.getTranslationX() : 0.0f;
        float f8 = M;
        int i6 = M << 1;
        float max = (Math.max(this.n, (getMeasuredWidth() - i6) * this.y) + f8) - (of6Var.getMeasuredWidth() / 2.0f);
        if (this.U) {
            float f9 = of6Var.s;
            measuredWidth = Utilities.i(max, (getMeasuredWidth() - M) - of6Var.getMeasuredWidth(), f8);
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
                f3 = Utilities.i((this.n - (measuredWidth - f8)) / of6Var.getMeasuredWidth(), 1.0f, 0.0f);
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
            if (f8 > (getMeasuredWidth() - M) - of6Var.getMeasuredWidth()) {
                measuredWidth = (getMeasuredWidth() - M) - of6Var.getMeasuredWidth();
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
            of6Var.setAlpha(1.0f);
        }
        of6Var.setTranslationX(translationX);
        of6Var.setPivotX(of6Var.getMeasuredWidth() / 2.0f);
        of6Var.setPivotY(of6Var.getMeasuredHeight());
        if (!z5) {
            of6Var.setScaleX(0.0f);
            of6Var.setScaleY(0.0f);
            TextPaint textPaint2 = of6Var.c;
            ArrayList arrayList = of6Var.h;
            arrayList.clear();
            LimitPreviewView limitPreviewView = of6Var.H;
            if (!limitPreviewView.T || limitPreviewView.b != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6Var.f);
                int i8 = 0;
                boolean z8 = true;
                while (i8 < of6Var.f.length()) {
                    if (Character.isDigit(of6Var.f.charAt(i8))) {
                        nf6 nf6Var = new nf6();
                        arrayList.add(nf6Var);
                        f6 = f2;
                        nf6Var.e = of6Var.d.getSecondaryHorizontal(i8);
                        nf6Var.d = z8;
                        if (i5 >= 1) {
                            z8 = !z8;
                            i5 = 0;
                        }
                        i5++;
                        int charAt = of6Var.f.charAt(i8) - '0';
                        int i9 = charAt == 0 ? 10 : charAt;
                        z3 = z5;
                        int i10 = 1;
                        while (i10 <= i9) {
                            int i11 = i9;
                            TextPaint textPaint3 = textPaint2;
                            nf6Var.b.add(new StaticLayout(String.valueOf(i10 == 10 ? 0 : i10), textPaint3, (int) of6Var.e, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
                            i10++;
                            textPaint2 = textPaint3;
                            i9 = i11;
                        }
                        textPaint = textPaint2;
                        spannableStringBuilder.setSpan(new b23((byte) 1), i8, i8 + 1, 0);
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
                of6Var.n = new StaticLayout(spannableStringBuilder, textPaint2, cm.M(12.0f) + ((int) of6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    of6Var.r = true;
                    nf6 nf6Var2 = (nf6) arrayList.get(i12);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    nf6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new lf6(of6Var, nf6Var2, (byte) 1));
                    nf6Var2.f.addListener(new mf6(of6Var, nf6Var2, (byte) 0));
                    nf6Var2.f.setInterpolator(i83.g);
                    nf6Var2.f.setDuration(750L);
                    nf6Var2.f.setStartDelay(((arrayList.size() - 1) - i12) * 60);
                    nf6Var2.f.start();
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
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jf6
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i13 = LimitPreviewView.s0;
                        LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                        of6 of6Var2 = limitPreviewView2.e;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float min = Math.min(1.0f, floatValue);
                        if (floatValue > 1.0f && z9) {
                            if (!limitPreviewView2.K) {
                                limitPreviewView2.K = true;
                                try {
                                    of6Var2.performHapticFeedback(3);
                                } catch (Exception unused) {
                                }
                            }
                            of6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                        } else if (!limitPreviewView2.n0) {
                            of6Var2.setRotation(limitPreviewView2.f0);
                        }
                        if (valueAnimator == limitPreviewView2.m0) {
                            of6Var2.setTranslationX(cm.U1(f12, f4, min));
                            float U1 = cm.U1(f13, f11, min);
                            if (of6Var2.s != U1) {
                                of6Var2.s = U1;
                                of6Var2.w = true;
                                of6Var2.invalidate();
                            }
                            of6Var2.setPivotX(of6Var2.getMeasuredWidth() * U1);
                        }
                        float min2 = Math.min(1.0f, 2.0f * min);
                        if (z10) {
                            limitPreviewView2.n = (int) cm.U1(limitPreviewView2.e0, f10, min);
                            limitPreviewView2.M.invalidate();
                        } else {
                            of6Var2.setScaleX(min2);
                            of6Var2.setScaleY(min2);
                        }
                        if (z6) {
                            of6Var2.setScaleX(cm.U1(0.6f, 1.0f, floatValue));
                            of6Var2.setScaleY(cm.U1(0.6f, 1.0f, floatValue));
                            of6Var2.setAlpha(floatValue);
                        } else if (z7) {
                            float f14 = 1.0f - floatValue;
                            of6Var2.setScaleX(cm.U1(0.6f, 1.0f, f14));
                            of6Var2.setScaleY(cm.U1(0.6f, 1.0f, f14));
                            of6Var2.setAlpha(f14);
                        }
                    }
                });
                this.m0.addListener(new ro4((byte) 9, this, z9));
                this.m0.setInterpolator(new OvershootInterpolator());
                if (this.d0) {
                    ValueAnimator valueAnimator = this.m0;
                    if (z7) {
                        valueAnimator.setInterpolator(i83.i);
                        this.m0.setDuration(320L);
                    } else if (z6) {
                        valueAnimator.setInterpolator(i83.h);
                        this.m0.setDuration(500L);
                    } else {
                        valueAnimator.setDuration(1000L);
                        this.m0.setStartDelay(200L);
                    }
                } else {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new kg4((Object) this, (byte) 28));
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
        ofFloat22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jf6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i13 = LimitPreviewView.s0;
                LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                of6 of6Var2 = limitPreviewView2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float min = Math.min(1.0f, floatValue);
                if (floatValue > 1.0f && z92) {
                    if (!limitPreviewView2.K) {
                        limitPreviewView2.K = true;
                        try {
                            of6Var2.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    of6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                } else if (!limitPreviewView2.n0) {
                    of6Var2.setRotation(limitPreviewView2.f0);
                }
                if (valueAnimator2 == limitPreviewView2.m0) {
                    of6Var2.setTranslationX(cm.U1(f122, f4, min));
                    float U1 = cm.U1(f132, f112, min);
                    if (of6Var2.s != U1) {
                        of6Var2.s = U1;
                        of6Var2.w = true;
                        of6Var2.invalidate();
                    }
                    of6Var2.setPivotX(of6Var2.getMeasuredWidth() * U1);
                }
                float min2 = Math.min(1.0f, 2.0f * min);
                if (z102) {
                    limitPreviewView2.n = (int) cm.U1(limitPreviewView2.e0, f102, min);
                    limitPreviewView2.M.invalidate();
                } else {
                    of6Var2.setScaleX(min2);
                    of6Var2.setScaleY(min2);
                }
                if (z6) {
                    of6Var2.setScaleX(cm.U1(0.6f, 1.0f, floatValue));
                    of6Var2.setScaleY(cm.U1(0.6f, 1.0f, floatValue));
                    of6Var2.setAlpha(floatValue);
                } else if (z7) {
                    float f14 = 1.0f - floatValue;
                    of6Var2.setScaleX(cm.U1(0.6f, 1.0f, f14));
                    of6Var2.setScaleY(cm.U1(0.6f, 1.0f, f14));
                    of6Var2.setAlpha(f14);
                }
            }
        });
        this.m0.addListener(new ro4((byte) 9, this, z92));
        this.m0.setInterpolator(new OvershootInterpolator());
        if (this.d0) {
        }
        this.m0.start();
        this.d = true;
    }

    public void setBagePosition(float f) {
        this.y = dff.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(pf6 pf6Var) {
        this.i0 = pf6Var;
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
        setRatingPaintColorKey(j6c.xi);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        ko koVar = this.R;
        ko koVar2 = this.w;
        if (j2 <= 0) {
            this.a = 0.5f;
            koVar.setText("");
            koVar2.setText(on6.M0(2131744697, null));
            setRatingPaintColorKey(j6c.fk);
            this.P = true;
        } else {
            if (tl_starsRating.next_level_stars == 0) {
                this.a = 1.0f;
                koVar.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level - 1)));
                koVar2.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = dff.a((j2 - j) / (r12 - j), 0.0f, 1.0f);
                koVar.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level)));
                koVar2.setText(on6.a0(null, null, 2131744698, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) koVar2.getLayoutParams()).gravity = 5;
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

    public void setStaticGradinet(p09 p09Var) {
        this.I = p09Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = dff.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.d0 = true;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
        }
        ko koVar = this.w;
        ((FrameLayout.LayoutParams) koVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        this.R.setText("0");
        koVar.setText(String.valueOf(i2));
        j(i, false);
        this.T = true;
        this.U = true;
    }

    public void setType(int i) {
        ko koVar = this.w;
        int i2 = this.r;
        of6 of6Var = this.e;
        if (i == 6) {
            if (of6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new mq2(i2, 0), 0, 1, 0);
                spannableStringBuilder.append((CharSequence) (ztc.h(ztc.w0).p() ? "4 GB" : "2 GB"));
                of6Var.f = spannableStringBuilder;
            }
            koVar.setText("4 GB");
            return;
        }
        if (i == 11) {
            if (of6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new mq2(i2, 0), 0, 1, 0);
                of6Var.f = spannableStringBuilder2;
            }
            koVar.setText("");
        }
    }

    @Override // c6c
    public final void updateColors() {
        ko koVar;
        ko koVar2;
        f6c f6cVar = this.W;
        try {
            if (this.r0 && (koVar2 = this.R) != null) {
                koVar2.setTextColor(j6c.u0(j6c.A6, f6cVar));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            if (this.p0 && (koVar = this.w) != null) {
                koVar.setTextColor(j6c.u0(j6c.A6, f6cVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(j6c.u0(i, f6cVar));
                iq0 iq0Var = this.M;
                if (iq0Var != null) {
                    iq0Var.invalidate();
                }
                of6 of6Var = this.e;
                if (of6Var != null) {
                    of6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, f6c f6cVar) {
        this(context, i, i2, i3, 0.5f, f6cVar);
    }
}

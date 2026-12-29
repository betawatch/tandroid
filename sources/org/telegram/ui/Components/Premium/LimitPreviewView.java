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
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class LimitPreviewView extends LinearLayout implements rle {
    public static final /* synthetic */ int s0 = 0;
    public ViewGroup H;
    public gv8 I;
    public int J;
    public boolean K;
    public boolean L;
    public final fq0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final vo R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final ule W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final sa6 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public ta6 i0;
    public final mm3 j0;
    public final mm3 k0;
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
    public final vo w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, ule uleVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = uleVar;
        this.a = mvh.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, nm.M(16.0f), 0, 0);
            sa6 sa6Var = new sa6(this, context);
            this.e = sa6Var;
            j(i2, false);
            sa6Var.setPadding(nm.M(19.0f), nm.M(6.0f), nm.M(19.0f), nm.M(14.0f));
            addView(sa6Var, euh.p(-2, -2, 0.0f, 3));
        }
        mm3 mm3Var = new mm3(this, context, true);
        this.j0 = mm3Var;
        vo voVar = new vo(context, false, false, false);
        this.R = voVar;
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.o());
        voVar.setText(fj6.M0(2131748617, null));
        voVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(nm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        ane.X(textView, yle.A6, uleVar);
        if (fj6.a0) {
            mm3Var.addView(voVar, euh.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            mm3Var.addView(textView, euh.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            mm3Var.addView(voVar, euh.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            mm3Var.addView(textView, euh.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        mm3 mm3Var2 = new mm3(this, context, false);
        this.k0 = mm3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(nm.o());
        textView2.setText(fj6.M0(2131748615, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        vo voVar2 = new vo(context, false, false, false);
        this.w = voVar2;
        voVar2.setTextSize(nm.M(14.0f));
        voVar2.setTypeface(nm.o());
        voVar2.setText(String.format("%d", Integer.valueOf(i3)));
        voVar2.setGravity(21);
        setPremiumCountColor(true);
        if (fj6.a0) {
            mm3Var2.addView(textView2, euh.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            mm3Var2.addView(voVar2, euh.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            mm3Var2.addView(textView2, euh.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            mm3Var2.addView(voVar2, euh.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        fq0 fq0Var = new fq0(this, context, uleVar);
        this.M = fq0Var;
        fq0Var.addView(mm3Var, euh.c(30.0f, -1));
        fq0Var.addView(mm3Var2, euh.c(30.0f, -1));
        addView(fq0Var, euh.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        this.n = f >= 1.0f ? this.M.getMeasuredWidth() : 0;
        float M = nm.M(14.0f);
        float max = Math.max(this.n, (getMeasuredWidth() - (r0 << 1)) * f) + M;
        sa6 sa6Var = this.e;
        sa6Var.setTranslationX(Utilities.i(max - (sa6Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - r0) - sa6Var.getMeasuredWidth(), M));
        if (sa6Var.s != f) {
            sa6Var.s = f;
            sa6Var.w = true;
            sa6Var.invalidate();
        }
        sa6Var.setPivotX(sa6Var.getMeasuredWidth() * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultTextColor(boolean z) {
        this.r0 = !z;
        this.R.setTextColor(z ? -1 : yle.u0(yle.A6, this.W));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPremiumCountColor(boolean z) {
        this.p0 = !z;
        this.w.setTextColor(z ? -1 : yle.u0(yle.A6, this.W));
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(yle.u0(i, this.W));
    }

    public final void d(gtc gtcVar, final gtc gtcVar2) {
        boolean z;
        nm.r(this.o0);
        this.o0 = null;
        int i = yle.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = gtcVar.level;
        int i3 = gtcVar2.level;
        fq0 fq0Var = this.M;
        vo voVar = this.w;
        vo voVar2 = this.R;
        final byte b = 1;
        if (i2 == i3) {
            if (gtcVar2.stars <= 0) {
                this.a = 0.0f;
                voVar2.setText("");
                voVar.setText(fj6.M0(2131744593, null));
                setRatingPaintColorKey(yle.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                if (gtcVar2.next_level_stars == 0) {
                    this.a = 1.0f;
                    voVar2.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(i3 - 1)));
                    voVar.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar2.level)));
                } else {
                    long j = gtcVar2.current_level_stars;
                    this.a = mvh.a((r10 - j) / (r5 - j), 0.0f, 1.0f);
                    voVar2.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar2.level)));
                    voVar.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            fq0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) gtcVar2.stars, (int) gtcVar2.next_level_stars);
            return;
        }
        if (i3 > i2) {
            if (gtcVar.stars <= 0) {
                this.P = true;
            }
            this.a = 1.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            fq0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = voVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).start();
            voVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(i63Var).start();
            i((int) gtcVar.stars, (int) gtcVar.next_level_stars);
            final byte b2 = 0;
            Runnable runnable = new Runnable(this) { // from class: oa6
                public final /* synthetic */ LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    gtc gtcVar3 = gtcVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b3) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(gtcVar3);
                            break;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(gtcVar3);
                            break;
                    }
                }
            };
            this.o0 = runnable;
            nm.i3(runnable, 600L);
            return;
        }
        if (i3 < i2) {
            setRatingPaintColorKey(i);
            this.P = false;
            if (gtcVar.stars <= 0) {
                this.P = true;
            }
            this.a = 0.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            fq0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = voVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            i63 i63Var2 = i63.h;
            duration2.setInterpolator(i63Var2).start();
            voVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(i63Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) gtcVar.stars, (int) gtcVar.next_level_stars);
            Runnable runnable2 = new Runnable(this) { // from class: oa6
                public final /* synthetic */ LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    gtc gtcVar3 = gtcVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b3) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(gtcVar3);
                            break;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(gtcVar3);
                            break;
                    }
                }
            };
            this.o0 = runnable2;
            nm.i3(runnable2, 600L);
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

    public final void f(gtc gtcVar) {
        boolean z;
        this.o0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.P = false;
            setRatingPaintColorKey(yle.xi);
            long j = gtcVar.stars;
            vo voVar = this.w;
            vo voVar2 = this.R;
            if (j <= 0) {
                this.a = 0.0f;
                voVar2.setText("");
                voVar.setText(fj6.M0(2131744593, null));
                setRatingPaintColorKey(yle.fk);
                this.P = true;
            } else {
                if (gtcVar.next_level_stars != 0) {
                    long j2 = gtcVar.current_level_stars;
                    z = false;
                    this.a = mvh.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    voVar2.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level)));
                    voVar.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level + 1)));
                    setArrowX(0.0f);
                    sa6 sa6Var = this.e;
                    sa6Var.setScaleX(0.6f);
                    sa6Var.setScaleY(0.6f);
                    sa6Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    i63 i63Var = i63.h;
                    duration.setInterpolator(i63Var).start();
                    voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i63Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) gtcVar.stars, (int) gtcVar.next_level_stars);
                }
                this.a = 1.0f;
                voVar2.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level - 1)));
                voVar.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level)));
            }
            z = false;
            setArrowX(0.0f);
            sa6 sa6Var2 = this.e;
            sa6Var2.setScaleX(0.6f);
            sa6Var2.setScaleY(0.6f);
            sa6Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            i63 i63Var2 = i63.h;
            duration2.setInterpolator(i63Var2).start();
            voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i63Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) gtcVar.stars, (int) gtcVar.next_level_stars);
        }
    }

    public final void g(gtc gtcVar) {
        boolean z;
        this.o0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.P = false;
            setRatingPaintColorKey(yle.xi);
            long j = gtcVar.stars;
            vo voVar = this.w;
            vo voVar2 = this.R;
            if (j <= 0) {
                this.a = 0.5f;
                voVar2.setText("");
                voVar.setText(fj6.M0(2131744593, null));
                setRatingPaintColorKey(yle.fk);
                this.P = true;
            } else {
                if (gtcVar.next_level_stars != 0) {
                    long j2 = gtcVar.current_level_stars;
                    z = false;
                    this.a = mvh.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    voVar2.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level)));
                    voVar.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level + 1)));
                    setArrowX(1.0f);
                    sa6 sa6Var = this.e;
                    sa6Var.setScaleX(0.6f);
                    sa6Var.setScaleY(0.6f);
                    sa6Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    i63 i63Var = i63.h;
                    duration.setInterpolator(i63Var).start();
                    voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i63Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) gtcVar.stars, (int) gtcVar.next_level_stars);
                }
                this.a = 1.0f;
                voVar2.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level - 1)));
                voVar.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level)));
            }
            z = false;
            setArrowX(1.0f);
            sa6 sa6Var2 = this.e;
            sa6Var2.setScaleX(0.6f);
            sa6Var2.setScaleY(0.6f);
            sa6Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            i63 i63Var2 = i63.h;
            duration2.setInterpolator(i63Var2).start();
            voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i63Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) gtcVar.stars, (int) gtcVar.next_level_stars);
        }
    }

    public final void h(ujd ujdVar, boolean z) {
        int i;
        int i2 = ujdVar.current_level_boosts;
        int i3 = ujdVar.boosts;
        vo voVar = this.R;
        vo voVar2 = this.w;
        if ((i2 == i3 && z) || (i = ujdVar.next_level_boosts) == 0) {
            this.a = 1.0f;
            voVar.setText(fj6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(ujdVar.level - 1)));
            voVar2.setText(fj6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(ujdVar.level)));
        } else {
            this.a = mvh.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            voVar.setText(fj6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(ujdVar.level)));
            voVar2.setText(fj6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(ujdVar.level + 1)));
        }
        ((FrameLayout.LayoutParams) voVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(ujdVar.boosts, false);
        this.T = true;
    }

    public final void i(int i, int i2) {
        boolean z = false;
        if (i < 0) {
            j(i, false);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(new to2(this.r, 0), 0, 1, 0);
        byte b = 2;
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) (i > 1200 ? fj6.S(null, i) : fj6.E(i, ',')));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        spannableStringBuilder.append((CharSequence) (i2 > 1200 ? fj6.S(null, i2) : fj6.E(i2, ',')));
        spannableStringBuilder.setSpan(new yl(b, ex7.z2, z), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        sa6 sa6Var = this.e;
        sa6Var.f = spannableStringBuilder;
        sa6Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        to2 to2Var;
        byte b = 0;
        if (i < 0) {
            to2Var = new to2(R.drawable.warning_sign, 0);
        } else {
            to2Var = new to2(this.r, 0);
            float f = this.s;
            to2Var.L = f;
            to2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b2 = 1;
        spannableStringBuilder.append((CharSequence) "d").setSpan(to2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) fj6.E(i, ','));
        }
        sa6 sa6Var = this.e;
        if (z) {
            SpannableStringBuilder spannableStringBuilder2 = sa6Var.f;
            sa6Var.f = spannableStringBuilder;
            TextPaint textPaint = sa6Var.c;
            ArrayList arrayList = sa6Var.h;
            if (sa6Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(sa6Var.f);
                int length = sa6Var.f.length() - 1;
                int i2 = 0;
                while (length >= 0) {
                    char charAt = length < spannableStringBuilder2.length() ? spannableStringBuilder2.charAt(length) : ' ';
                    if (charAt != sa6Var.f.charAt(length) && Character.isDigit(sa6Var.f.charAt(length))) {
                        ra6 ra6Var = new ra6();
                        arrayList.add(ra6Var);
                        ra6Var.e = sa6Var.d.getSecondaryHorizontal(length);
                        ra6Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(charAt);
                        int i4 = (int) sa6Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = ra6Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(sa6Var.f.charAt(length)), textPaint, (int) sa6Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new c03(b2), length, length + 1, 0);
                        i2 = i3;
                    }
                    length--;
                }
                sa6Var.n = new StaticLayout(spannableStringBuilder3, textPaint, nm.M(12.0f) + ((int) sa6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    sa6Var.r = true;
                    ra6 ra6Var2 = (ra6) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ra6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new pa6(sa6Var, ra6Var2, b));
                    ra6Var2.f.addListener(new qa6(sa6Var, ra6Var2, b2));
                    ra6Var2.f.setInterpolator(i63.g);
                    ra6Var2.f.setDuration(250L);
                    ra6Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    ra6Var2.f.start();
                }
            }
        } else {
            sa6Var.f = spannableStringBuilder;
        }
        sa6Var.requestLayout();
    }

    public final void k(btc btcVar, long j, btc btcVar2) {
        this.Q = true;
        setRatingPaintColorKey(yle.xi);
        this.a = nm.B1(j, btcVar.upgrade_stars, btcVar2.upgrade_stars);
        this.R.setText(fj6.H(',', "Stars", (int) btcVar.upgrade_stars));
        String H = fj6.H(',', "Stars", (int) btcVar2.upgrade_stars);
        vo voVar = this.w;
        voVar.setText(H);
        ((FrameLayout.LayoutParams) voVar.getLayoutParams()).gravity = 5;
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
        sa6 sa6Var = this.e;
        if (!z4 && !this.a0 && (this.d || sa6Var == null || !this.L || this.N)) {
            if (this.T) {
                if (this.b0 || this.c0) {
                    return;
                }
                sa6Var.setAlpha(1.0f);
                sa6Var.setScaleX(1.0f);
                sa6Var.setScaleY(1.0f);
                return;
            }
            if (!this.N) {
                if (sa6Var != null) {
                    sa6Var.setAlpha(0.0f);
                    return;
                }
                return;
            }
            float measuredWidth2 = (((getMeasuredWidth() - (r0 << 1)) * 0.5f) + nm.M(14.0f)) - (sa6Var.getMeasuredWidth() / 2.0f);
            if (this.d) {
                sa6Var.setAlpha(1.0f);
                sa6Var.setScaleX(1.0f);
                sa6Var.setScaleY(1.0f);
            } else if (this.L) {
                this.d = true;
                sa6Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator()).start();
            } else {
                sa6Var.setAlpha(0.0f);
                sa6Var.setScaleX(0.0f);
                sa6Var.setScaleY(0.0f);
            }
            sa6Var.setTranslationX(measuredWidth2);
            return;
        }
        int M = nm.M(14.0f);
        int i5 = 0;
        boolean z5 = this.a0 || this.d0;
        this.d0 = false;
        this.a0 = false;
        float translationX = z5 ? sa6Var.getTranslationX() : 0.0f;
        float f8 = M;
        int i6 = M << 1;
        float max = (Math.max(this.n, (getMeasuredWidth() - i6) * this.y) + f8) - (sa6Var.getMeasuredWidth() / 2.0f);
        if (this.U) {
            float f9 = sa6Var.s;
            measuredWidth = Utilities.i(max, (getMeasuredWidth() - M) - sa6Var.getMeasuredWidth(), f8);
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
                f3 = Utilities.i((this.n - (measuredWidth - f8)) / sa6Var.getMeasuredWidth(), 1.0f, 0.0f);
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
            if (f8 > (getMeasuredWidth() - M) - sa6Var.getMeasuredWidth()) {
                measuredWidth = (getMeasuredWidth() - M) - sa6Var.getMeasuredWidth();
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
            sa6Var.setAlpha(1.0f);
        }
        sa6Var.setTranslationX(translationX);
        sa6Var.setPivotX(sa6Var.getMeasuredWidth() / 2.0f);
        sa6Var.setPivotY(sa6Var.getMeasuredHeight());
        if (!z5) {
            sa6Var.setScaleX(0.0f);
            sa6Var.setScaleY(0.0f);
            TextPaint textPaint2 = sa6Var.c;
            ArrayList arrayList = sa6Var.h;
            arrayList.clear();
            LimitPreviewView limitPreviewView = sa6Var.H;
            if (!limitPreviewView.T || limitPreviewView.b != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sa6Var.f);
                boolean z8 = true;
                int i8 = 0;
                while (i8 < sa6Var.f.length()) {
                    if (Character.isDigit(sa6Var.f.charAt(i8))) {
                        ra6 ra6Var = new ra6();
                        arrayList.add(ra6Var);
                        f6 = f2;
                        ra6Var.e = sa6Var.d.getSecondaryHorizontal(i8);
                        ra6Var.d = z8;
                        if (i5 >= 1) {
                            z8 = !z8;
                            i5 = 0;
                        }
                        i5++;
                        int charAt = sa6Var.f.charAt(i8) - '0';
                        int i9 = charAt == 0 ? 10 : charAt;
                        z3 = z5;
                        int i10 = 1;
                        while (i10 <= i9) {
                            int i11 = i9;
                            TextPaint textPaint3 = textPaint2;
                            ra6Var.b.add(new StaticLayout(String.valueOf(i10 == 10 ? 0 : i10), textPaint3, (int) sa6Var.e, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
                            i10++;
                            textPaint2 = textPaint3;
                            i9 = i11;
                        }
                        textPaint = textPaint2;
                        spannableStringBuilder.setSpan(new c03((byte) 1), i8, i8 + 1, 0);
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
                sa6Var.n = new StaticLayout(spannableStringBuilder, textPaint2, nm.M(12.0f) + ((int) sa6Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    sa6Var.r = true;
                    ra6 ra6Var2 = (ra6) arrayList.get(i12);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ra6Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new pa6(sa6Var, ra6Var2, (byte) 1));
                    ra6Var2.f.addListener(new qa6(sa6Var, ra6Var2, (byte) 0));
                    ra6Var2.f.setInterpolator(i63.g);
                    ra6Var2.f.setDuration(750L);
                    ra6Var2.f.setStartDelay(((arrayList.size() - 1) - i12) * 60);
                    ra6Var2.f.start();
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
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ma6
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i13 = LimitPreviewView.s0;
                        LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                        sa6 sa6Var2 = limitPreviewView2.e;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float min = Math.min(1.0f, floatValue);
                        if (floatValue > 1.0f && z9) {
                            if (!limitPreviewView2.K) {
                                limitPreviewView2.K = true;
                                try {
                                    sa6Var2.performHapticFeedback(3);
                                } catch (Exception unused) {
                                }
                            }
                            sa6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                        } else if (!limitPreviewView2.n0) {
                            sa6Var2.setRotation(limitPreviewView2.f0);
                        }
                        if (valueAnimator == limitPreviewView2.m0) {
                            sa6Var2.setTranslationX(nm.V1(f12, f4, min));
                            float V1 = nm.V1(f13, f11, min);
                            if (sa6Var2.s != V1) {
                                sa6Var2.s = V1;
                                sa6Var2.w = true;
                                sa6Var2.invalidate();
                            }
                            sa6Var2.setPivotX(sa6Var2.getMeasuredWidth() * V1);
                        }
                        float min2 = Math.min(1.0f, 2.0f * min);
                        if (z10) {
                            limitPreviewView2.n = (int) nm.V1(limitPreviewView2.e0, f10, min);
                            limitPreviewView2.M.invalidate();
                        } else {
                            sa6Var2.setScaleX(min2);
                            sa6Var2.setScaleY(min2);
                        }
                        if (z6) {
                            sa6Var2.setScaleX(nm.V1(0.6f, 1.0f, floatValue));
                            sa6Var2.setScaleY(nm.V1(0.6f, 1.0f, floatValue));
                            sa6Var2.setAlpha(floatValue);
                        } else if (z7) {
                            float f14 = 1.0f - floatValue;
                            sa6Var2.setScaleX(nm.V1(0.6f, 1.0f, f14));
                            sa6Var2.setScaleY(nm.V1(0.6f, 1.0f, f14));
                            sa6Var2.setAlpha(f14);
                        }
                    }
                });
                this.m0.addListener(new wl4(this, z9, (byte) 9));
                this.m0.setInterpolator(new OvershootInterpolator());
                if (this.d0) {
                    ValueAnimator valueAnimator = this.m0;
                    if (z7) {
                        valueAnimator.setInterpolator(i63.i);
                        this.m0.setDuration(320L);
                    } else if (z6) {
                        valueAnimator.setInterpolator(i63.h);
                        this.m0.setDuration(500L);
                    } else {
                        valueAnimator.setDuration(1000L);
                        this.m0.setStartDelay(200L);
                    }
                } else {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new na6(this, (byte) 0));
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
        ofFloat22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ma6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i13 = LimitPreviewView.s0;
                LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                sa6 sa6Var2 = limitPreviewView2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float min = Math.min(1.0f, floatValue);
                if (floatValue > 1.0f && z92) {
                    if (!limitPreviewView2.K) {
                        limitPreviewView2.K = true;
                        try {
                            sa6Var2.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    sa6Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                } else if (!limitPreviewView2.n0) {
                    sa6Var2.setRotation(limitPreviewView2.f0);
                }
                if (valueAnimator2 == limitPreviewView2.m0) {
                    sa6Var2.setTranslationX(nm.V1(f122, f4, min));
                    float V1 = nm.V1(f132, f112, min);
                    if (sa6Var2.s != V1) {
                        sa6Var2.s = V1;
                        sa6Var2.w = true;
                        sa6Var2.invalidate();
                    }
                    sa6Var2.setPivotX(sa6Var2.getMeasuredWidth() * V1);
                }
                float min2 = Math.min(1.0f, 2.0f * min);
                if (z102) {
                    limitPreviewView2.n = (int) nm.V1(limitPreviewView2.e0, f102, min);
                    limitPreviewView2.M.invalidate();
                } else {
                    sa6Var2.setScaleX(min2);
                    sa6Var2.setScaleY(min2);
                }
                if (z6) {
                    sa6Var2.setScaleX(nm.V1(0.6f, 1.0f, floatValue));
                    sa6Var2.setScaleY(nm.V1(0.6f, 1.0f, floatValue));
                    sa6Var2.setAlpha(floatValue);
                } else if (z7) {
                    float f14 = 1.0f - floatValue;
                    sa6Var2.setScaleX(nm.V1(0.6f, 1.0f, f14));
                    sa6Var2.setScaleY(nm.V1(0.6f, 1.0f, f14));
                    sa6Var2.setAlpha(f14);
                }
            }
        });
        this.m0.addListener(new wl4(this, z92, (byte) 9));
        this.m0.setInterpolator(new OvershootInterpolator());
        if (this.d0) {
        }
        this.m0.start();
        this.d = true;
    }

    public void setBagePosition(float f) {
        this.y = mvh.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(ta6 ta6Var) {
        this.i0 = ta6Var;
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

    public void setStarRating(gtc gtcVar) {
        this.P = false;
        setRatingPaintColorKey(yle.xi);
        long j = gtcVar.current_level_stars;
        long j2 = gtcVar.stars;
        vo voVar = this.R;
        vo voVar2 = this.w;
        if (j2 <= 0) {
            this.a = 0.5f;
            voVar.setText("");
            voVar2.setText(fj6.M0(2131744593, null));
            setRatingPaintColorKey(yle.fk);
            this.P = true;
        } else {
            if (gtcVar.next_level_stars == 0) {
                this.a = 1.0f;
                voVar.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level - 1)));
                voVar2.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level)));
            } else {
                this.a = mvh.a((j2 - j) / (r12 - j), 0.0f, 1.0f);
                voVar.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level)));
                voVar2.setText(fj6.a0(null, null, 2131744594, Integer.valueOf(gtcVar.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) voVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) gtcVar.stars, (int) gtcVar.next_level_stars);
        this.T = true;
        this.U = true;
        this.V = true;
    }

    public void setStaticGradinet(gv8 gv8Var) {
        this.I = gv8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = mvh.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.d0 = true;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
        }
        vo voVar = this.w;
        ((FrameLayout.LayoutParams) voVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        this.R.setText("0");
        voVar.setText(String.valueOf(i2));
        j(i, false);
        this.T = true;
        this.U = true;
    }

    public void setType(int i) {
        vo voVar = this.w;
        int i2 = this.r;
        sa6 sa6Var = this.e;
        if (i == 6) {
            if (sa6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new to2(i2, 0), 0, 1, 0);
                spannableStringBuilder.append((CharSequence) (t9f.h(t9f.w0).p() ? "4 GB" : "2 GB"));
                sa6Var.f = spannableStringBuilder;
            }
            voVar.setText("4 GB");
            return;
        }
        if (i == 11) {
            if (sa6Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new to2(i2, 0), 0, 1, 0);
                sa6Var.f = spannableStringBuilder2;
            }
            voVar.setText("");
        }
    }

    @Override // rle
    public final void updateColors() {
        vo voVar;
        vo voVar2;
        ule uleVar = this.W;
        try {
            if (this.r0 && (voVar2 = this.R) != null) {
                voVar2.setTextColor(yle.u0(yle.A6, uleVar));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            if (this.p0 && (voVar = this.w) != null) {
                voVar.setTextColor(yle.u0(yle.A6, uleVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(yle.u0(i, uleVar));
                fq0 fq0Var = this.M;
                if (fq0Var != null) {
                    fq0Var.invalidate();
                }
                sa6 sa6Var = this.e;
                if (sa6Var != null) {
                    sa6Var.invalidate();
                }
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, ule uleVar) {
        this(context, i, i2, i3, 0.5f, uleVar);
    }
}

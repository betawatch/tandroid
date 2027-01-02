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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class LimitPreviewView extends LinearLayout implements xue {
    public static final /* synthetic */ int s0 = 0;
    public ViewGroup H;
    public jn8 I;
    public int J;
    public boolean K;
    public boolean L;
    public final up0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final xo R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final ave W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final c56 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public d56 i0;
    public final qj3 j0;
    public final qj3 k0;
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
    public final xo w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, ave aveVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = aveVar;
        this.a = s3i.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, pm.M(16.0f), 0, 0);
            c56 c56Var = new c56(this, context);
            this.e = c56Var;
            j(i2, false);
            c56Var.setPadding(pm.M(19.0f), pm.M(6.0f), pm.M(19.0f), pm.M(14.0f));
            addView(c56Var, f2i.p(-2, -2, 0.0f, 3));
        }
        qj3 qj3Var = new qj3(this, context, true);
        this.j0 = qj3Var;
        xo xoVar = new xo(context, false, false, false);
        this.R = xoVar;
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        xoVar.setText(md6.M0(2131748617, null));
        xoVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(pm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        fwe.X(textView, eve.A6, aveVar);
        if (md6.a0) {
            qj3Var.addView(xoVar, f2i.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            qj3Var.addView(textView, f2i.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            qj3Var.addView(xoVar, f2i.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            qj3Var.addView(textView, f2i.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        qj3 qj3Var2 = new qj3(this, context, false);
        this.k0 = qj3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(pm.o());
        textView2.setText(md6.M0(2131748615, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        xo xoVar2 = new xo(context, false, false, false);
        this.w = xoVar2;
        xoVar2.setTextSize(pm.M(14.0f));
        xoVar2.setTypeface(pm.o());
        xoVar2.setText(String.format("%d", Integer.valueOf(i3)));
        xoVar2.setGravity(21);
        setPremiumCountColor(true);
        if (md6.a0) {
            qj3Var2.addView(textView2, f2i.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            qj3Var2.addView(xoVar2, f2i.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            qj3Var2.addView(textView2, f2i.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            qj3Var2.addView(xoVar2, f2i.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        up0 up0Var = new up0(this, context, aveVar);
        this.M = up0Var;
        up0Var.addView(qj3Var, f2i.c(30.0f, -1));
        up0Var.addView(qj3Var2, f2i.c(30.0f, -1));
        addView(up0Var, f2i.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        this.n = f >= 1.0f ? this.M.getMeasuredWidth() : 0;
        float M = pm.M(14.0f);
        float max = Math.max(this.n, (getMeasuredWidth() - (r0 << 1)) * f) + M;
        c56 c56Var = this.e;
        c56Var.setTranslationX(Utilities.i(max - (c56Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - r0) - c56Var.getMeasuredWidth(), M));
        if (c56Var.s != f) {
            c56Var.s = f;
            c56Var.w = true;
            c56Var.invalidate();
        }
        c56Var.setPivotX(c56Var.getMeasuredWidth() * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultTextColor(boolean z) {
        this.r0 = !z;
        this.R.setTextColor(z ? -1 : eve.u0(eve.A6, this.W));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPremiumCountColor(boolean z) {
        this.p0 = !z;
        this.w.setTextColor(z ? -1 : eve.u0(eve.A6, this.W));
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(eve.u0(i, this.W));
    }

    public final void d(gyc gycVar, final gyc gycVar2) {
        boolean z;
        pm.r(this.o0);
        this.o0 = null;
        int i = eve.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = gycVar.level;
        int i3 = gycVar2.level;
        up0 up0Var = this.M;
        xo xoVar = this.w;
        xo xoVar2 = this.R;
        final byte b = 1;
        if (i2 == i3) {
            if (gycVar2.stars <= 0) {
                this.a = 0.0f;
                xoVar2.setText("");
                xoVar.setText(md6.M0(2131744590, null));
                setRatingPaintColorKey(eve.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                if (gycVar2.next_level_stars == 0) {
                    this.a = 1.0f;
                    xoVar2.setText(md6.a0(null, null, 2131744591, Integer.valueOf(i3 - 1)));
                    xoVar.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar2.level)));
                } else {
                    long j = gycVar2.current_level_stars;
                    this.a = s3i.a((r10 - j) / (r5 - j), 0.0f, 1.0f);
                    xoVar2.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar2.level)));
                    xoVar.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            up0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) gycVar2.stars, (int) gycVar2.next_level_stars);
            return;
        }
        if (i3 > i2) {
            if (gycVar.stars <= 0) {
                this.P = true;
            }
            this.a = 1.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            up0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = xoVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).start();
            xoVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(q33Var).start();
            i((int) gycVar.stars, (int) gycVar.next_level_stars);
            final byte b2 = 0;
            Runnable runnable = new Runnable(this) { // from class: y46
                public final /* synthetic */ LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    gyc gycVar3 = gycVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b3) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(gycVar3);
                            break;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(gycVar3);
                            break;
                    }
                }
            };
            this.o0 = runnable;
            pm.i3(runnable, 600L);
            return;
        }
        if (i3 < i2) {
            setRatingPaintColorKey(i);
            this.P = false;
            if (gycVar.stars <= 0) {
                this.P = true;
            }
            this.a = 0.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            up0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = xoVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            q33 q33Var2 = q33.h;
            duration2.setInterpolator(q33Var2).start();
            xoVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(q33Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) gycVar.stars, (int) gycVar.next_level_stars);
            Runnable runnable2 = new Runnable(this) { // from class: y46
                public final /* synthetic */ LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    gyc gycVar3 = gycVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b3) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(gycVar3);
                            break;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(gycVar3);
                            break;
                    }
                }
            };
            this.o0 = runnable2;
            pm.i3(runnable2, 600L);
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

    public final void f(gyc gycVar) {
        boolean z;
        this.o0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.P = false;
            setRatingPaintColorKey(eve.xi);
            long j = gycVar.stars;
            xo xoVar = this.w;
            xo xoVar2 = this.R;
            if (j <= 0) {
                this.a = 0.0f;
                xoVar2.setText("");
                xoVar.setText(md6.M0(2131744590, null));
                setRatingPaintColorKey(eve.fk);
                this.P = true;
            } else {
                if (gycVar.next_level_stars != 0) {
                    long j2 = gycVar.current_level_stars;
                    z = false;
                    this.a = s3i.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    xoVar2.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level)));
                    xoVar.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level + 1)));
                    setArrowX(0.0f);
                    c56 c56Var = this.e;
                    c56Var.setScaleX(0.6f);
                    c56Var.setScaleY(0.6f);
                    c56Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    q33 q33Var = q33.h;
                    duration.setInterpolator(q33Var).start();
                    xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(q33Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) gycVar.stars, (int) gycVar.next_level_stars);
                }
                this.a = 1.0f;
                xoVar2.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level - 1)));
                xoVar.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level)));
            }
            z = false;
            setArrowX(0.0f);
            c56 c56Var2 = this.e;
            c56Var2.setScaleX(0.6f);
            c56Var2.setScaleY(0.6f);
            c56Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            q33 q33Var2 = q33.h;
            duration2.setInterpolator(q33Var2).start();
            xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(q33Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) gycVar.stars, (int) gycVar.next_level_stars);
        }
    }

    public final void g(gyc gycVar) {
        boolean z;
        this.o0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.P = false;
            setRatingPaintColorKey(eve.xi);
            long j = gycVar.stars;
            xo xoVar = this.w;
            xo xoVar2 = this.R;
            if (j <= 0) {
                this.a = 0.5f;
                xoVar2.setText("");
                xoVar.setText(md6.M0(2131744590, null));
                setRatingPaintColorKey(eve.fk);
                this.P = true;
            } else {
                if (gycVar.next_level_stars != 0) {
                    long j2 = gycVar.current_level_stars;
                    z = false;
                    this.a = s3i.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    xoVar2.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level)));
                    xoVar.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level + 1)));
                    setArrowX(1.0f);
                    c56 c56Var = this.e;
                    c56Var.setScaleX(0.6f);
                    c56Var.setScaleY(0.6f);
                    c56Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    q33 q33Var = q33.h;
                    duration.setInterpolator(q33Var).start();
                    xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(q33Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) gycVar.stars, (int) gycVar.next_level_stars);
                }
                this.a = 1.0f;
                xoVar2.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level - 1)));
                xoVar.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level)));
            }
            z = false;
            setArrowX(1.0f);
            c56 c56Var2 = this.e;
            c56Var2.setScaleX(0.6f);
            c56Var2.setScaleY(0.6f);
            c56Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            q33 q33Var2 = q33.h;
            duration2.setInterpolator(q33Var2).start();
            xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(q33Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) gycVar.stars, (int) gycVar.next_level_stars);
        }
    }

    public final void h(usd usdVar, boolean z) {
        int i;
        int i2 = usdVar.current_level_boosts;
        int i3 = usdVar.boosts;
        xo xoVar = this.R;
        xo xoVar2 = this.w;
        if ((i2 == i3 && z) || (i = usdVar.next_level_boosts) == 0) {
            this.a = 1.0f;
            xoVar.setText(md6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(usdVar.level - 1)));
            xoVar2.setText(md6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(usdVar.level)));
        } else {
            this.a = s3i.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            xoVar.setText(md6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(usdVar.level)));
            xoVar2.setText(md6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(usdVar.level + 1)));
        }
        ((FrameLayout.LayoutParams) xoVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(usdVar.boosts, false);
        this.T = true;
    }

    public final void i(int i, int i2) {
        boolean z = false;
        if (i < 0) {
            j(i, false);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(new jm2(this.r, 0), 0, 1, 0);
        byte b = 2;
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) (i > 1200 ? md6.S(null, i) : md6.E(i, ',')));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        spannableStringBuilder.append((CharSequence) (i2 > 1200 ? md6.S(null, i2) : md6.E(i2, ',')));
        spannableStringBuilder.setSpan(new am(b, jq7.z2, z), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        c56 c56Var = this.e;
        c56Var.f = spannableStringBuilder;
        c56Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        jm2 jm2Var;
        byte b = 0;
        if (i < 0) {
            jm2Var = new jm2(R.drawable.warning_sign, 0);
        } else {
            jm2Var = new jm2(this.r, 0);
            float f = this.s;
            jm2Var.L = f;
            jm2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b2 = 1;
        spannableStringBuilder.append((CharSequence) "d").setSpan(jm2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) md6.E(i, ','));
        }
        c56 c56Var = this.e;
        if (z) {
            SpannableStringBuilder spannableStringBuilder2 = c56Var.f;
            c56Var.f = spannableStringBuilder;
            TextPaint textPaint = c56Var.c;
            ArrayList arrayList = c56Var.h;
            if (c56Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(c56Var.f);
                int length = c56Var.f.length() - 1;
                int i2 = 0;
                while (length >= 0) {
                    char charAt = length < spannableStringBuilder2.length() ? spannableStringBuilder2.charAt(length) : ' ';
                    if (charAt != c56Var.f.charAt(length) && Character.isDigit(c56Var.f.charAt(length))) {
                        b56 b56Var = new b56();
                        arrayList.add(b56Var);
                        b56Var.e = c56Var.d.getSecondaryHorizontal(length);
                        b56Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(charAt);
                        int i4 = (int) c56Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = b56Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(c56Var.f.charAt(length)), textPaint, (int) c56Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new nx2(b2), length, length + 1, 0);
                        i2 = i3;
                    }
                    length--;
                }
                c56Var.n = new StaticLayout(spannableStringBuilder3, textPaint, pm.M(12.0f) + ((int) c56Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    c56Var.r = true;
                    b56 b56Var2 = (b56) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    b56Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new z46(c56Var, b56Var2, b));
                    b56Var2.f.addListener(new a56(c56Var, b56Var2, b2));
                    b56Var2.f.setInterpolator(q33.g);
                    b56Var2.f.setDuration(250L);
                    b56Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    b56Var2.f.start();
                }
            }
        } else {
            c56Var.f = spannableStringBuilder;
        }
        c56Var.requestLayout();
    }

    public final void k(ixc ixcVar, long j, ixc ixcVar2) {
        this.Q = true;
        setRatingPaintColorKey(eve.xi);
        this.a = pm.B1(j, ixcVar.upgrade_stars, ixcVar2.upgrade_stars);
        this.R.setText(md6.H(',', "Stars", (int) ixcVar.upgrade_stars));
        String H = md6.H(',', "Stars", (int) ixcVar2.upgrade_stars);
        xo xoVar = this.w;
        xoVar.setText(H);
        ((FrameLayout.LayoutParams) xoVar.getLayoutParams()).gravity = 5;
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
        c56 c56Var = this.e;
        if (!z4 && !this.a0 && (this.d || c56Var == null || !this.L || this.N)) {
            if (this.T) {
                if (this.b0 || this.c0) {
                    return;
                }
                c56Var.setAlpha(1.0f);
                c56Var.setScaleX(1.0f);
                c56Var.setScaleY(1.0f);
                return;
            }
            if (!this.N) {
                if (c56Var != null) {
                    c56Var.setAlpha(0.0f);
                    return;
                }
                return;
            }
            float measuredWidth2 = (((getMeasuredWidth() - (r0 << 1)) * 0.5f) + pm.M(14.0f)) - (c56Var.getMeasuredWidth() / 2.0f);
            if (this.d) {
                c56Var.setAlpha(1.0f);
                c56Var.setScaleX(1.0f);
                c56Var.setScaleY(1.0f);
            } else if (this.L) {
                this.d = true;
                c56Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator()).start();
            } else {
                c56Var.setAlpha(0.0f);
                c56Var.setScaleX(0.0f);
                c56Var.setScaleY(0.0f);
            }
            c56Var.setTranslationX(measuredWidth2);
            return;
        }
        int M = pm.M(14.0f);
        int i5 = 0;
        boolean z5 = this.a0 || this.d0;
        this.d0 = false;
        this.a0 = false;
        float translationX = z5 ? c56Var.getTranslationX() : 0.0f;
        float f8 = M;
        int i6 = M << 1;
        float max = (Math.max(this.n, (getMeasuredWidth() - i6) * this.y) + f8) - (c56Var.getMeasuredWidth() / 2.0f);
        if (this.U) {
            float f9 = c56Var.s;
            measuredWidth = Utilities.i(max, (getMeasuredWidth() - M) - c56Var.getMeasuredWidth(), f8);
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
                f3 = Utilities.i((this.n - (measuredWidth - f8)) / c56Var.getMeasuredWidth(), 1.0f, 0.0f);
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
            if (f8 > (getMeasuredWidth() - M) - c56Var.getMeasuredWidth()) {
                measuredWidth = (getMeasuredWidth() - M) - c56Var.getMeasuredWidth();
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
            c56Var.setAlpha(1.0f);
        }
        c56Var.setTranslationX(translationX);
        c56Var.setPivotX(c56Var.getMeasuredWidth() / 2.0f);
        c56Var.setPivotY(c56Var.getMeasuredHeight());
        if (!z5) {
            c56Var.setScaleX(0.0f);
            c56Var.setScaleY(0.0f);
            TextPaint textPaint2 = c56Var.c;
            ArrayList arrayList = c56Var.h;
            arrayList.clear();
            LimitPreviewView limitPreviewView = c56Var.H;
            if (!limitPreviewView.T || limitPreviewView.b != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c56Var.f);
                boolean z8 = true;
                int i8 = 0;
                while (i8 < c56Var.f.length()) {
                    if (Character.isDigit(c56Var.f.charAt(i8))) {
                        b56 b56Var = new b56();
                        arrayList.add(b56Var);
                        f6 = f2;
                        b56Var.e = c56Var.d.getSecondaryHorizontal(i8);
                        b56Var.d = z8;
                        if (i5 >= 1) {
                            z8 = !z8;
                            i5 = 0;
                        }
                        i5++;
                        int charAt = c56Var.f.charAt(i8) - '0';
                        int i9 = charAt == 0 ? 10 : charAt;
                        z3 = z5;
                        int i10 = 1;
                        while (i10 <= i9) {
                            int i11 = i9;
                            TextPaint textPaint3 = textPaint2;
                            b56Var.b.add(new StaticLayout(String.valueOf(i10 == 10 ? 0 : i10), textPaint3, (int) c56Var.e, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
                            i10++;
                            textPaint2 = textPaint3;
                            i9 = i11;
                        }
                        textPaint = textPaint2;
                        spannableStringBuilder.setSpan(new nx2((byte) 1), i8, i8 + 1, 0);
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
                c56Var.n = new StaticLayout(spannableStringBuilder, textPaint2, pm.M(12.0f) + ((int) c56Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    c56Var.r = true;
                    b56 b56Var2 = (b56) arrayList.get(i12);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    b56Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new z46(c56Var, b56Var2, (byte) 1));
                    b56Var2.f.addListener(new a56(c56Var, b56Var2, (byte) 0));
                    b56Var2.f.setInterpolator(q33.g);
                    b56Var2.f.setDuration(750L);
                    b56Var2.f.setStartDelay(((arrayList.size() - 1) - i12) * 60);
                    b56Var2.f.start();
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
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: w46
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i13 = LimitPreviewView.s0;
                        LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                        c56 c56Var2 = limitPreviewView2.e;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float min = Math.min(1.0f, floatValue);
                        if (floatValue > 1.0f && z9) {
                            if (!limitPreviewView2.K) {
                                limitPreviewView2.K = true;
                                try {
                                    c56Var2.performHapticFeedback(3);
                                } catch (Exception unused) {
                                }
                            }
                            c56Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                        } else if (!limitPreviewView2.n0) {
                            c56Var2.setRotation(limitPreviewView2.f0);
                        }
                        if (valueAnimator == limitPreviewView2.m0) {
                            c56Var2.setTranslationX(pm.V1(f12, f4, min));
                            float V1 = pm.V1(f13, f11, min);
                            if (c56Var2.s != V1) {
                                c56Var2.s = V1;
                                c56Var2.w = true;
                                c56Var2.invalidate();
                            }
                            c56Var2.setPivotX(c56Var2.getMeasuredWidth() * V1);
                        }
                        float min2 = Math.min(1.0f, 2.0f * min);
                        if (z10) {
                            limitPreviewView2.n = (int) pm.V1(limitPreviewView2.e0, f10, min);
                            limitPreviewView2.M.invalidate();
                        } else {
                            c56Var2.setScaleX(min2);
                            c56Var2.setScaleY(min2);
                        }
                        if (z6) {
                            c56Var2.setScaleX(pm.V1(0.6f, 1.0f, floatValue));
                            c56Var2.setScaleY(pm.V1(0.6f, 1.0f, floatValue));
                            c56Var2.setAlpha(floatValue);
                        } else if (z7) {
                            float f14 = 1.0f - floatValue;
                            c56Var2.setScaleX(pm.V1(0.6f, 1.0f, f14));
                            c56Var2.setScaleY(pm.V1(0.6f, 1.0f, f14));
                            c56Var2.setAlpha(f14);
                        }
                    }
                });
                this.m0.addListener(new ph4(this, z9, (byte) 9));
                this.m0.setInterpolator(new OvershootInterpolator());
                if (this.d0) {
                    ValueAnimator valueAnimator = this.m0;
                    if (z7) {
                        valueAnimator.setInterpolator(q33.i);
                        this.m0.setDuration(320L);
                    } else if (z6) {
                        valueAnimator.setInterpolator(q33.h);
                        this.m0.setDuration(500L);
                    } else {
                        valueAnimator.setDuration(1000L);
                        this.m0.setStartDelay(200L);
                    }
                } else {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new x46(this, (byte) 0));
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
        ofFloat22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: w46
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i13 = LimitPreviewView.s0;
                LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                c56 c56Var2 = limitPreviewView2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float min = Math.min(1.0f, floatValue);
                if (floatValue > 1.0f && z92) {
                    if (!limitPreviewView2.K) {
                        limitPreviewView2.K = true;
                        try {
                            c56Var2.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    c56Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                } else if (!limitPreviewView2.n0) {
                    c56Var2.setRotation(limitPreviewView2.f0);
                }
                if (valueAnimator2 == limitPreviewView2.m0) {
                    c56Var2.setTranslationX(pm.V1(f122, f4, min));
                    float V1 = pm.V1(f132, f112, min);
                    if (c56Var2.s != V1) {
                        c56Var2.s = V1;
                        c56Var2.w = true;
                        c56Var2.invalidate();
                    }
                    c56Var2.setPivotX(c56Var2.getMeasuredWidth() * V1);
                }
                float min2 = Math.min(1.0f, 2.0f * min);
                if (z102) {
                    limitPreviewView2.n = (int) pm.V1(limitPreviewView2.e0, f102, min);
                    limitPreviewView2.M.invalidate();
                } else {
                    c56Var2.setScaleX(min2);
                    c56Var2.setScaleY(min2);
                }
                if (z6) {
                    c56Var2.setScaleX(pm.V1(0.6f, 1.0f, floatValue));
                    c56Var2.setScaleY(pm.V1(0.6f, 1.0f, floatValue));
                    c56Var2.setAlpha(floatValue);
                } else if (z7) {
                    float f14 = 1.0f - floatValue;
                    c56Var2.setScaleX(pm.V1(0.6f, 1.0f, f14));
                    c56Var2.setScaleY(pm.V1(0.6f, 1.0f, f14));
                    c56Var2.setAlpha(f14);
                }
            }
        });
        this.m0.addListener(new ph4(this, z92, (byte) 9));
        this.m0.setInterpolator(new OvershootInterpolator());
        if (this.d0) {
        }
        this.m0.start();
        this.d = true;
    }

    public void setBagePosition(float f) {
        this.y = s3i.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(d56 d56Var) {
        this.i0 = d56Var;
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

    public void setStarRating(gyc gycVar) {
        this.P = false;
        setRatingPaintColorKey(eve.xi);
        long j = gycVar.current_level_stars;
        long j2 = gycVar.stars;
        xo xoVar = this.R;
        xo xoVar2 = this.w;
        if (j2 <= 0) {
            this.a = 0.5f;
            xoVar.setText("");
            xoVar2.setText(md6.M0(2131744590, null));
            setRatingPaintColorKey(eve.fk);
            this.P = true;
        } else {
            if (gycVar.next_level_stars == 0) {
                this.a = 1.0f;
                xoVar.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level - 1)));
                xoVar2.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level)));
            } else {
                this.a = s3i.a((j2 - j) / (r12 - j), 0.0f, 1.0f);
                xoVar.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level)));
                xoVar2.setText(md6.a0(null, null, 2131744591, Integer.valueOf(gycVar.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) xoVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) gycVar.stars, (int) gycVar.next_level_stars);
        this.T = true;
        this.U = true;
        this.V = true;
    }

    public void setStaticGradinet(jn8 jn8Var) {
        this.I = jn8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = s3i.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.d0 = true;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
        }
        xo xoVar = this.w;
        ((FrameLayout.LayoutParams) xoVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        this.R.setText("0");
        xoVar.setText(String.valueOf(i2));
        j(i, false);
        this.T = true;
        this.U = true;
    }

    public void setType(int i) {
        xo xoVar = this.w;
        int i2 = this.r;
        c56 c56Var = this.e;
        if (i == 6) {
            if (c56Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new jm2(i2, 0), 0, 1, 0);
                spannableStringBuilder.append((CharSequence) (yhf.h(yhf.w0).p() ? "4 GB" : "2 GB"));
                c56Var.f = spannableStringBuilder;
            }
            xoVar.setText("4 GB");
            return;
        }
        if (i == 11) {
            if (c56Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new jm2(i2, 0), 0, 1, 0);
                c56Var.f = spannableStringBuilder2;
            }
            xoVar.setText("");
        }
    }

    @Override // xue
    public final void updateColors() {
        xo xoVar;
        xo xoVar2;
        ave aveVar = this.W;
        try {
            if (this.r0 && (xoVar2 = this.R) != null) {
                xoVar2.setTextColor(eve.u0(eve.A6, aveVar));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            if (this.p0 && (xoVar = this.w) != null) {
                xoVar.setTextColor(eve.u0(eve.A6, aveVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(eve.u0(i, aveVar));
                up0 up0Var = this.M;
                if (up0Var != null) {
                    up0Var.invalidate();
                }
                c56 c56Var = this.e;
                if (c56Var != null) {
                    c56Var.invalidate();
                }
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, ave aveVar) {
        this(context, i, i2, i3, 0.5f, aveVar);
    }
}

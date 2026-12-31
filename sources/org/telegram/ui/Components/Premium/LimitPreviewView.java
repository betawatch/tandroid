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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class LimitPreviewView extends LinearLayout implements tue {
    public static final /* synthetic */ int s0 = 0;
    public ViewGroup H;
    public jq8 I;
    public int J;
    public boolean K;
    public boolean L;
    public final xp0 M;
    public boolean N;
    public final Paint O;
    public boolean P;
    public boolean Q;
    public final xo R;
    public final TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final wue W;
    public float a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final h76 e;
    public int e0;
    public boolean f;
    public float f0;
    public boolean g0;
    public float h;
    public boolean h0;
    public i76 i0;
    public final wk3 j0;
    public final wk3 k0;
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

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, wue wueVar) {
        super(context);
        this.s = 1.0f;
        this.L = true;
        this.O = new Paint(1);
        this.h0 = true;
        this.q0 = -1;
        this.W = wueVar;
        this.a = o3i.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, pm.M(16.0f), 0, 0);
            h76 h76Var = new h76(this, context);
            this.e = h76Var;
            j(i2, false);
            h76Var.setPadding(pm.M(19.0f), pm.M(6.0f), pm.M(19.0f), pm.M(14.0f));
            addView(h76Var, g2i.p(-2, -2, 0.0f, 3));
        }
        wk3 wk3Var = new wk3(this, context, true);
        this.j0 = wk3Var;
        xo xoVar = new xo(context, false, false, false);
        this.R = xoVar;
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        xoVar.setText(rf6.M0(2131748617, null));
        xoVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(pm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        bwe.X(textView, ave.A6, wueVar);
        if (rf6.a0) {
            wk3Var.addView(xoVar, g2i.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            wk3Var.addView(textView, g2i.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            wk3Var.addView(xoVar, g2i.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            wk3Var.addView(textView, g2i.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        wk3 wk3Var2 = new wk3(this, context, false);
        this.k0 = wk3Var2;
        TextView textView2 = new TextView(context);
        this.S = textView2;
        textView2.setTypeface(pm.o());
        textView2.setText(rf6.M0(2131748615, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        xo xoVar2 = new xo(context, false, false, false);
        this.w = xoVar2;
        xoVar2.setTextSize(pm.M(14.0f));
        xoVar2.setTypeface(pm.o());
        xoVar2.setText(String.format("%d", Integer.valueOf(i3)));
        xoVar2.setGravity(21);
        setPremiumCountColor(true);
        if (rf6.a0) {
            wk3Var2.addView(textView2, g2i.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            wk3Var2.addView(xoVar2, g2i.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            wk3Var2.addView(textView2, g2i.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            wk3Var2.addView(xoVar2, g2i.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        xp0 xp0Var = new xp0(this, context, wueVar);
        this.M = xp0Var;
        xp0Var.addView(wk3Var, g2i.c(30.0f, -1));
        xp0Var.addView(wk3Var2, g2i.c(30.0f, -1));
        addView(xp0Var, g2i.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        this.n = f >= 1.0f ? this.M.getMeasuredWidth() : 0;
        float M = pm.M(14.0f);
        float max = Math.max(this.n, (getMeasuredWidth() - (r0 << 1)) * f) + M;
        h76 h76Var = this.e;
        h76Var.setTranslationX(Utilities.i(max - (h76Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - r0) - h76Var.getMeasuredWidth(), M));
        if (h76Var.s != f) {
            h76Var.s = f;
            h76Var.w = true;
            h76Var.invalidate();
        }
        h76Var.setPivotX(h76Var.getMeasuredWidth() * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultTextColor(boolean z) {
        this.r0 = !z;
        this.R.setTextColor(z ? -1 : ave.u0(ave.A6, this.W));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPremiumCountColor(boolean z) {
        this.p0 = !z;
        this.w.setTextColor(z ? -1 : ave.u0(ave.A6, this.W));
    }

    private void setRatingPaintColorKey(int i) {
        this.q0 = i;
        this.O.setColor(ave.u0(i, this.W));
    }

    public final void d(dyc dycVar, final dyc dycVar2) {
        boolean z;
        pm.r(this.o0);
        this.o0 = null;
        int i = ave.xi;
        setRatingPaintColorKey(i);
        this.P = false;
        int i2 = dycVar.level;
        int i3 = dycVar2.level;
        xp0 xp0Var = this.M;
        xo xoVar = this.w;
        xo xoVar2 = this.R;
        final byte b = 1;
        if (i2 == i3) {
            if (dycVar2.stars <= 0) {
                this.a = 0.0f;
                xoVar2.setText("");
                xoVar.setText(rf6.M0(2131744591, null));
                setRatingPaintColorKey(ave.fk);
                this.P = true;
                z = false;
            } else {
                z = false;
                if (dycVar2.next_level_stars == 0) {
                    this.a = 1.0f;
                    xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(i3 - 1)));
                    xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar2.level)));
                } else {
                    long j = dycVar2.current_level_stars;
                    this.a = o3i.a((r10 - j) / (r5 - j), 0.0f, 1.0f);
                    xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar2.level)));
                    xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar2.level + 1)));
                }
            }
            this.a0 = true;
            boolean z2 = z;
            this.b0 = z2;
            this.c0 = z2;
            this.e0 = this.n;
            xp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) dycVar2.stars, (int) dycVar2.next_level_stars);
            return;
        }
        if (i3 > i2) {
            if (dycVar.stars <= 0) {
                this.P = true;
            }
            this.a = 1.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            xp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = xoVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            xoVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(t43Var).start();
            i((int) dycVar.stars, (int) dycVar.next_level_stars);
            final byte b2 = 0;
            Runnable runnable = new Runnable(this) { // from class: d76
                public final /* synthetic */ LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    dyc dycVar3 = dycVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b3) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(dycVar3);
                            break;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(dycVar3);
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
            if (dycVar.stars <= 0) {
                this.P = true;
            }
            this.a = 0.0f;
            this.a0 = true;
            this.b0 = false;
            this.c0 = true;
            this.e0 = this.n;
            xp0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = xoVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            t43 t43Var2 = t43.h;
            duration2.setInterpolator(t43Var2).start();
            xoVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(t43Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) dycVar.stars, (int) dycVar.next_level_stars);
            Runnable runnable2 = new Runnable(this) { // from class: d76
                public final /* synthetic */ LimitPreviewView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    dyc dycVar3 = dycVar2;
                    LimitPreviewView limitPreviewView = this.b;
                    switch (b3) {
                        case 0:
                            int i4 = LimitPreviewView.s0;
                            limitPreviewView.f(dycVar3);
                            break;
                        default:
                            int i5 = LimitPreviewView.s0;
                            limitPreviewView.g(dycVar3);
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

    public final void f(dyc dycVar) {
        boolean z;
        this.o0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.P = false;
            setRatingPaintColorKey(ave.xi);
            long j = dycVar.stars;
            xo xoVar = this.w;
            xo xoVar2 = this.R;
            if (j <= 0) {
                this.a = 0.0f;
                xoVar2.setText("");
                xoVar.setText(rf6.M0(2131744591, null));
                setRatingPaintColorKey(ave.fk);
                this.P = true;
            } else {
                if (dycVar.next_level_stars != 0) {
                    long j2 = dycVar.current_level_stars;
                    z = false;
                    this.a = o3i.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
                    xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level + 1)));
                    setArrowX(0.0f);
                    h76 h76Var = this.e;
                    h76Var.setScaleX(0.6f);
                    h76Var.setScaleY(0.6f);
                    h76Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    t43 t43Var = t43.h;
                    duration.setInterpolator(t43Var).start();
                    xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) dycVar.stars, (int) dycVar.next_level_stars);
                }
                this.a = 1.0f;
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level - 1)));
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
            }
            z = false;
            setArrowX(0.0f);
            h76 h76Var2 = this.e;
            h76Var2.setScaleX(0.6f);
            h76Var2.setScaleY(0.6f);
            h76Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            t43 t43Var2 = t43.h;
            duration2.setInterpolator(t43Var2).start();
            xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) dycVar.stars, (int) dycVar.next_level_stars);
        }
    }

    public final void g(dyc dycVar) {
        boolean z;
        this.o0 = null;
        if (isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.P = false;
            setRatingPaintColorKey(ave.xi);
            long j = dycVar.stars;
            xo xoVar = this.w;
            xo xoVar2 = this.R;
            if (j <= 0) {
                this.a = 0.5f;
                xoVar2.setText("");
                xoVar.setText(rf6.M0(2131744591, null));
                setRatingPaintColorKey(ave.fk);
                this.P = true;
            } else {
                if (dycVar.next_level_stars != 0) {
                    long j2 = dycVar.current_level_stars;
                    z = false;
                    this.a = o3i.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
                    xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level + 1)));
                    setArrowX(1.0f);
                    h76 h76Var = this.e;
                    h76Var.setScaleX(0.6f);
                    h76Var.setScaleY(0.6f);
                    h76Var.setAlpha(0.0f);
                    this.a0 = true;
                    this.b0 = true;
                    this.c0 = z;
                    this.e0 = this.n;
                    this.M.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    t43 t43Var = t43.h;
                    duration.setInterpolator(t43Var).start();
                    xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43Var).start();
                    setPremiumCountColor(this.P);
                    setDefaultTextColor(true);
                    i((int) dycVar.stars, (int) dycVar.next_level_stars);
                }
                this.a = 1.0f;
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level - 1)));
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
            }
            z = false;
            setArrowX(1.0f);
            h76 h76Var2 = this.e;
            h76Var2.setScaleX(0.6f);
            h76Var2.setScaleY(0.6f);
            h76Var2.setAlpha(0.0f);
            this.a0 = true;
            this.b0 = true;
            this.c0 = z;
            this.e0 = this.n;
            this.M.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            t43 t43Var2 = t43.h;
            duration2.setInterpolator(t43Var2).start();
            xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t43Var2).start();
            setPremiumCountColor(this.P);
            setDefaultTextColor(true);
            i((int) dycVar.stars, (int) dycVar.next_level_stars);
        }
    }

    public final void h(osd osdVar, boolean z) {
        int i;
        int i2 = osdVar.current_level_boosts;
        int i3 = osdVar.boosts;
        xo xoVar = this.R;
        xo xoVar2 = this.w;
        if ((i2 == i3 && z) || (i = osdVar.next_level_boosts) == 0) {
            this.a = 1.0f;
            xoVar.setText(rf6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(osdVar.level - 1)));
            xoVar2.setText(rf6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(osdVar.level)));
        } else {
            this.a = o3i.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            xoVar.setText(rf6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(osdVar.level)));
            xoVar2.setText(rf6.a0("BoostsLevel", null, 2131753115, Integer.valueOf(osdVar.level + 1)));
        }
        ((FrameLayout.LayoutParams) xoVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(false);
        setDefaultTextColor(true);
        j(osdVar.boosts, false);
        this.T = true;
    }

    public final void i(int i, int i2) {
        boolean z = false;
        if (i < 0) {
            j(i, false);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d").setSpan(new fn2(this.r, 0), 0, 1, 0);
        byte b = 2;
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) (i > 1200 ? rf6.S(null, i) : rf6.E(i, ',')));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        spannableStringBuilder.append((CharSequence) (i2 > 1200 ? rf6.S(null, i2) : rf6.E(i2, ',')));
        spannableStringBuilder.setSpan(new am(b, ws7.z2, z), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        h76 h76Var = this.e;
        h76Var.f = spannableStringBuilder;
        h76Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        fn2 fn2Var;
        byte b = 0;
        if (i < 0) {
            fn2Var = new fn2(R.drawable.warning_sign, 0);
        } else {
            fn2Var = new fn2(this.r, 0);
            float f = this.s;
            fn2Var.L = f;
            fn2Var.M = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b2 = 1;
        spannableStringBuilder.append((CharSequence) "d").setSpan(fn2Var, 0, 1, 0);
        if (i >= 0 || !this.l0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) rf6.E(i, ','));
        }
        h76 h76Var = this.e;
        if (z) {
            SpannableStringBuilder spannableStringBuilder2 = h76Var.f;
            h76Var.f = spannableStringBuilder;
            TextPaint textPaint = h76Var.c;
            ArrayList arrayList = h76Var.h;
            if (h76Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(h76Var.f);
                int length = h76Var.f.length() - 1;
                int i2 = 0;
                while (length >= 0) {
                    char charAt = length < spannableStringBuilder2.length() ? spannableStringBuilder2.charAt(length) : ' ';
                    if (charAt != h76Var.f.charAt(length) && Character.isDigit(h76Var.f.charAt(length))) {
                        g76 g76Var = new g76();
                        arrayList.add(g76Var);
                        g76Var.e = h76Var.d.getSecondaryHorizontal(length);
                        g76Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(charAt);
                        int i4 = (int) h76Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = g76Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(h76Var.f.charAt(length)), textPaint, (int) h76Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new ny2(b2), length, length + 1, 0);
                        i2 = i3;
                    }
                    length--;
                }
                h76Var.n = new StaticLayout(spannableStringBuilder3, textPaint, pm.M(12.0f) + ((int) h76Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    h76Var.r = true;
                    g76 g76Var2 = (g76) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    g76Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new e76(h76Var, g76Var2, b));
                    g76Var2.f.addListener(new f76(h76Var, g76Var2, b2));
                    g76Var2.f.setInterpolator(t43.g);
                    g76Var2.f.setDuration(250L);
                    g76Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    g76Var2.f.start();
                }
            }
        } else {
            h76Var.f = spannableStringBuilder;
        }
        h76Var.requestLayout();
    }

    public final void k(lxc lxcVar, long j, lxc lxcVar2) {
        this.Q = true;
        setRatingPaintColorKey(ave.xi);
        this.a = pm.B1(j, lxcVar.upgrade_stars, lxcVar2.upgrade_stars);
        this.R.setText(rf6.H(',', "Stars", (int) lxcVar.upgrade_stars));
        String H = rf6.H(',', "Stars", (int) lxcVar2.upgrade_stars);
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
        h76 h76Var = this.e;
        if (!z4 && !this.a0 && (this.d || h76Var == null || !this.L || this.N)) {
            if (this.T) {
                if (this.b0 || this.c0) {
                    return;
                }
                h76Var.setAlpha(1.0f);
                h76Var.setScaleX(1.0f);
                h76Var.setScaleY(1.0f);
                return;
            }
            if (!this.N) {
                if (h76Var != null) {
                    h76Var.setAlpha(0.0f);
                    return;
                }
                return;
            }
            float measuredWidth2 = (((getMeasuredWidth() - (r0 << 1)) * 0.5f) + pm.M(14.0f)) - (h76Var.getMeasuredWidth() / 2.0f);
            if (this.d) {
                h76Var.setAlpha(1.0f);
                h76Var.setScaleX(1.0f);
                h76Var.setScaleY(1.0f);
            } else if (this.L) {
                this.d = true;
                h76Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator()).start();
            } else {
                h76Var.setAlpha(0.0f);
                h76Var.setScaleX(0.0f);
                h76Var.setScaleY(0.0f);
            }
            h76Var.setTranslationX(measuredWidth2);
            return;
        }
        int M = pm.M(14.0f);
        int i5 = 0;
        boolean z5 = this.a0 || this.d0;
        this.d0 = false;
        this.a0 = false;
        float translationX = z5 ? h76Var.getTranslationX() : 0.0f;
        float f8 = M;
        int i6 = M << 1;
        float max = (Math.max(this.n, (getMeasuredWidth() - i6) * this.y) + f8) - (h76Var.getMeasuredWidth() / 2.0f);
        if (this.U) {
            float f9 = h76Var.s;
            measuredWidth = Utilities.i(max, (getMeasuredWidth() - M) - h76Var.getMeasuredWidth(), f8);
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
                f3 = Utilities.i((this.n - (measuredWidth - f8)) / h76Var.getMeasuredWidth(), 1.0f, 0.0f);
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
            if (f8 > (getMeasuredWidth() - M) - h76Var.getMeasuredWidth()) {
                measuredWidth = (getMeasuredWidth() - M) - h76Var.getMeasuredWidth();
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
            h76Var.setAlpha(1.0f);
        }
        h76Var.setTranslationX(translationX);
        h76Var.setPivotX(h76Var.getMeasuredWidth() / 2.0f);
        h76Var.setPivotY(h76Var.getMeasuredHeight());
        if (!z5) {
            h76Var.setScaleX(0.0f);
            h76Var.setScaleY(0.0f);
            TextPaint textPaint2 = h76Var.c;
            ArrayList arrayList = h76Var.h;
            arrayList.clear();
            LimitPreviewView limitPreviewView = h76Var.H;
            if (!limitPreviewView.T || limitPreviewView.b != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h76Var.f);
                boolean z8 = true;
                int i8 = 0;
                while (i8 < h76Var.f.length()) {
                    if (Character.isDigit(h76Var.f.charAt(i8))) {
                        g76 g76Var = new g76();
                        arrayList.add(g76Var);
                        f6 = f2;
                        g76Var.e = h76Var.d.getSecondaryHorizontal(i8);
                        g76Var.d = z8;
                        if (i5 >= 1) {
                            z8 = !z8;
                            i5 = 0;
                        }
                        i5++;
                        int charAt = h76Var.f.charAt(i8) - '0';
                        int i9 = charAt == 0 ? 10 : charAt;
                        z3 = z5;
                        int i10 = 1;
                        while (i10 <= i9) {
                            int i11 = i9;
                            TextPaint textPaint3 = textPaint2;
                            g76Var.b.add(new StaticLayout(String.valueOf(i10 == 10 ? 0 : i10), textPaint3, (int) h76Var.e, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
                            i10++;
                            textPaint2 = textPaint3;
                            i9 = i11;
                        }
                        textPaint = textPaint2;
                        spannableStringBuilder.setSpan(new ny2((byte) 1), i8, i8 + 1, 0);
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
                h76Var.n = new StaticLayout(spannableStringBuilder, textPaint2, pm.M(12.0f) + ((int) h76Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    h76Var.r = true;
                    g76 g76Var2 = (g76) arrayList.get(i12);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    g76Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new e76(h76Var, g76Var2, (byte) 1));
                    g76Var2.f.addListener(new f76(h76Var, g76Var2, (byte) 0));
                    g76Var2.f.setInterpolator(t43.g);
                    g76Var2.f.setDuration(750L);
                    g76Var2.f.setStartDelay(((arrayList.size() - 1) - i12) * 60);
                    g76Var2.f.start();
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
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b76
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i13 = LimitPreviewView.s0;
                        LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                        h76 h76Var2 = limitPreviewView2.e;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float min = Math.min(1.0f, floatValue);
                        if (floatValue > 1.0f && z9) {
                            if (!limitPreviewView2.K) {
                                limitPreviewView2.K = true;
                                try {
                                    h76Var2.performHapticFeedback(3);
                                } catch (Exception unused) {
                                }
                            }
                            h76Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                        } else if (!limitPreviewView2.n0) {
                            h76Var2.setRotation(limitPreviewView2.f0);
                        }
                        if (valueAnimator == limitPreviewView2.m0) {
                            h76Var2.setTranslationX(pm.V1(f12, f4, min));
                            float V1 = pm.V1(f13, f11, min);
                            if (h76Var2.s != V1) {
                                h76Var2.s = V1;
                                h76Var2.w = true;
                                h76Var2.invalidate();
                            }
                            h76Var2.setPivotX(h76Var2.getMeasuredWidth() * V1);
                        }
                        float min2 = Math.min(1.0f, 2.0f * min);
                        if (z10) {
                            limitPreviewView2.n = (int) pm.V1(limitPreviewView2.e0, f10, min);
                            limitPreviewView2.M.invalidate();
                        } else {
                            h76Var2.setScaleX(min2);
                            h76Var2.setScaleY(min2);
                        }
                        if (z6) {
                            h76Var2.setScaleX(pm.V1(0.6f, 1.0f, floatValue));
                            h76Var2.setScaleY(pm.V1(0.6f, 1.0f, floatValue));
                            h76Var2.setAlpha(floatValue);
                        } else if (z7) {
                            float f14 = 1.0f - floatValue;
                            h76Var2.setScaleX(pm.V1(0.6f, 1.0f, f14));
                            h76Var2.setScaleY(pm.V1(0.6f, 1.0f, f14));
                            h76Var2.setAlpha(f14);
                        }
                    }
                });
                this.m0.addListener(new ij4(this, z9, (byte) 9));
                this.m0.setInterpolator(new OvershootInterpolator());
                if (this.d0) {
                    ValueAnimator valueAnimator = this.m0;
                    if (z7) {
                        valueAnimator.setInterpolator(t43.i);
                        this.m0.setDuration(320L);
                    } else if (z6) {
                        valueAnimator.setInterpolator(t43.h);
                        this.m0.setDuration(500L);
                    } else {
                        valueAnimator.setDuration(1000L);
                        this.m0.setStartDelay(200L);
                    }
                } else {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new c76(this, (byte) 0));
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
        ofFloat22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b76
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i13 = LimitPreviewView.s0;
                LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                h76 h76Var2 = limitPreviewView2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float min = Math.min(1.0f, floatValue);
                if (floatValue > 1.0f && z92) {
                    if (!limitPreviewView2.K) {
                        limitPreviewView2.K = true;
                        try {
                            h76Var2.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    h76Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.f0);
                } else if (!limitPreviewView2.n0) {
                    h76Var2.setRotation(limitPreviewView2.f0);
                }
                if (valueAnimator2 == limitPreviewView2.m0) {
                    h76Var2.setTranslationX(pm.V1(f122, f4, min));
                    float V1 = pm.V1(f132, f112, min);
                    if (h76Var2.s != V1) {
                        h76Var2.s = V1;
                        h76Var2.w = true;
                        h76Var2.invalidate();
                    }
                    h76Var2.setPivotX(h76Var2.getMeasuredWidth() * V1);
                }
                float min2 = Math.min(1.0f, 2.0f * min);
                if (z102) {
                    limitPreviewView2.n = (int) pm.V1(limitPreviewView2.e0, f102, min);
                    limitPreviewView2.M.invalidate();
                } else {
                    h76Var2.setScaleX(min2);
                    h76Var2.setScaleY(min2);
                }
                if (z6) {
                    h76Var2.setScaleX(pm.V1(0.6f, 1.0f, floatValue));
                    h76Var2.setScaleY(pm.V1(0.6f, 1.0f, floatValue));
                    h76Var2.setAlpha(floatValue);
                } else if (z7) {
                    float f14 = 1.0f - floatValue;
                    h76Var2.setScaleX(pm.V1(0.6f, 1.0f, f14));
                    h76Var2.setScaleY(pm.V1(0.6f, 1.0f, f14));
                    h76Var2.setAlpha(f14);
                }
            }
        });
        this.m0.addListener(new ij4(this, z92, (byte) 9));
        this.m0.setInterpolator(new OvershootInterpolator());
        if (this.d0) {
        }
        this.m0.start();
        this.d = true;
    }

    public void setBagePosition(float f) {
        this.y = o3i.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(i76 i76Var) {
        this.i0 = i76Var;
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

    public void setStarRating(dyc dycVar) {
        this.P = false;
        setRatingPaintColorKey(ave.xi);
        long j = dycVar.current_level_stars;
        long j2 = dycVar.stars;
        xo xoVar = this.R;
        xo xoVar2 = this.w;
        if (j2 <= 0) {
            this.a = 0.5f;
            xoVar.setText("");
            xoVar2.setText(rf6.M0(2131744591, null));
            setRatingPaintColorKey(ave.fk);
            this.P = true;
        } else {
            if (dycVar.next_level_stars == 0) {
                this.a = 1.0f;
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level - 1)));
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
            } else {
                this.a = o3i.a((j2 - j) / (r12 - j), 0.0f, 1.0f);
                xoVar.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level)));
                xoVar2.setText(rf6.a0(null, null, 2131744592, Integer.valueOf(dycVar.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) xoVar2.getLayoutParams()).gravity = 5;
        setType(17);
        this.x.setVisibility(8);
        this.S.setVisibility(8);
        setPremiumCountColor(this.P);
        setDefaultTextColor(true);
        i((int) dycVar.stars, (int) dycVar.next_level_stars);
        this.T = true;
        this.U = true;
        this.V = true;
    }

    public void setStaticGradinet(jq8 jq8Var) {
        this.I = jq8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = o3i.a(i / i2, 0.0f, 1.0f);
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
        h76 h76Var = this.e;
        if (i == 6) {
            if (h76Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new fn2(i2, 0), 0, 1, 0);
                spannableStringBuilder.append((CharSequence) (zhf.h(zhf.w0).p() ? "4 GB" : "2 GB"));
                h76Var.f = spannableStringBuilder;
            }
            xoVar.setText("4 GB");
            return;
        }
        if (i == 11) {
            if (h76Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new fn2(i2, 0), 0, 1, 0);
                h76Var.f = spannableStringBuilder2;
            }
            xoVar.setText("");
        }
    }

    @Override // tue
    public final void updateColors() {
        xo xoVar;
        xo xoVar2;
        wue wueVar = this.W;
        try {
            if (this.r0 && (xoVar2 = this.R) != null) {
                xoVar2.setTextColor(ave.u0(ave.A6, wueVar));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            if (this.p0 && (xoVar = this.w) != null) {
                xoVar.setTextColor(ave.u0(ave.A6, wueVar));
            }
            int i = this.q0;
            if (i >= 0) {
                this.O.setColor(ave.u0(i, wueVar));
                xp0 xp0Var = this.M;
                if (xp0Var != null) {
                    xp0Var.invalidate();
                }
                h76 h76Var = this.e;
                if (h76Var != null) {
                    h76Var.invalidate();
                }
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, wue wueVar) {
        this(context, i, i2, i3, 0.5f, wueVar);
    }
}

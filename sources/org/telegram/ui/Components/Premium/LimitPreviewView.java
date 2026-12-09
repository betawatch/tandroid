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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class LimitPreviewView extends LinearLayout implements fwb {
    public static final /* synthetic */ int p0 = 0;
    public ViewGroup E;
    public bt8 F;
    public int G;
    public boolean H;
    public boolean I;
    public final rp0 J;
    public boolean K;
    public final Paint L;
    public boolean M;
    public boolean N;
    public final io O;
    public final TextView P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final iwb T;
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
    public final l96 e;
    public boolean e0;
    public boolean f;
    public m96 f0;
    public final nl3 g0;
    public float h;
    public final nl3 h0;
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
    public final io w;
    public final TextView x;
    public float y;

    public LimitPreviewView(Context context, int i, int i2, int i3, float f, iwb iwbVar) {
        super(context);
        this.s = 1.0f;
        this.I = true;
        this.L = new Paint(1);
        this.e0 = true;
        this.n0 = -1;
        this.T = iwbVar;
        this.a = r2f.a(f, 0.1f, 0.9f);
        this.r = i;
        this.b = i2;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        if (i != 0) {
            setPadding(0, bm.M(16.0f), 0, 0);
            l96 l96Var = new l96(this, context);
            this.e = l96Var;
            j(i2, false);
            l96Var.setPadding(bm.M(19.0f), bm.M(6.0f), bm.M(19.0f), bm.M(14.0f));
            addView(l96Var, k1f.p(-2, -2, 0.0f, 3));
        }
        nl3 nl3Var = new nl3(this, context, true);
        this.g0 = nl3Var;
        io ioVar = new io(context, false, false, false);
        this.O = ioVar;
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setTypeface(bm.o());
        ioVar.setText(kh6.M0(2131748716, null));
        ioVar.setGravity(16);
        setDefaultTextColor(false);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTypeface(bm.o());
        textView.setText(String.format("%d", Integer.valueOf(i3)));
        textView.setGravity(16);
        lxb.X(textView, nwb.G6, iwbVar);
        if (kh6.a0) {
            nl3Var.addView(ioVar, k1f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            nl3Var.addView(textView, k1f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            nl3Var.addView(ioVar, k1f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            nl3Var.addView(textView, k1f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        nl3 nl3Var2 = new nl3(this, context, false);
        this.h0 = nl3Var2;
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setTypeface(bm.o());
        textView2.setText(kh6.M0(2131748714, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        io ioVar2 = new io(context, false, false, false);
        this.w = ioVar2;
        ioVar2.setTextSize(bm.M(14.0f));
        ioVar2.setTypeface(bm.o());
        ioVar2.setText(String.format("%d", Integer.valueOf(i3)));
        ioVar2.setGravity(21);
        setPremiumCountColor(true);
        if (kh6.a0) {
            nl3Var2.addView(textView2, k1f.d(-1, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
            nl3Var2.addView(ioVar2, k1f.d(-2, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
        } else {
            nl3Var2.addView(textView2, k1f.d(-1, 30.0f, 3, 12.0f, 0.0f, 12.0f, 0.0f));
            nl3Var2.addView(ioVar2, k1f.d(-2, 30.0f, 5, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        rp0 rp0Var = new rp0(this, context, iwbVar);
        this.J = rp0Var;
        rp0Var.addView(nl3Var, k1f.c(30.0f, -1));
        rp0Var.addView(nl3Var2, k1f.c(30.0f, -1));
        addView(rp0Var, k1f.q(-1, 30, 0.0f, 0, 14, i != 0 ? 12 : 0, 14, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGlobalXOffset() {
        return (((-getMeasuredWidth()) * 0.1f) * this.h) - (getMeasuredWidth() * 0.2f);
    }

    private void setArrowX(float f) {
        this.n = f >= 1.0f ? this.J.getMeasuredWidth() : 0;
        float M = bm.M(14.0f);
        float max = Math.max(this.n, (getMeasuredWidth() - (r0 << 1)) * f) + M;
        l96 l96Var = this.e;
        l96Var.setTranslationX(Utilities.i(max - (l96Var.getMeasuredWidth() / 2.0f), (getMeasuredWidth() - r0) - l96Var.getMeasuredWidth(), M));
        if (l96Var.s != f) {
            l96Var.s = f;
            l96Var.w = true;
            l96Var.invalidate();
        }
        l96Var.setPivotX(l96Var.getMeasuredWidth() * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultTextColor(boolean z) {
        this.o0 = !z;
        this.O.setTextColor(z ? -1 : nwb.w0(nwb.G6, this.T));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPremiumCountColor(boolean z) {
        this.m0 = !z;
        this.w.setTextColor(z ? -1 : nwb.w0(nwb.G6, this.T));
    }

    private void setRatingPaintColorKey(int i) {
        this.n0 = i;
        this.L.setColor(nwb.w0(i, this.T));
    }

    public final void d(TL_stars.Tl_starsRating tl_starsRating, final TL_stars.Tl_starsRating tl_starsRating2) {
        boolean z;
        bm.r(this.l0);
        this.l0 = null;
        int i = nwb.Di;
        setRatingPaintColorKey(i);
        this.M = false;
        int i2 = tl_starsRating.level;
        int i3 = tl_starsRating2.level;
        rp0 rp0Var = this.J;
        io ioVar = this.w;
        io ioVar2 = this.O;
        final byte b = 1;
        if (i2 == i3) {
            if (tl_starsRating2.stars <= 0) {
                this.a = 0.0f;
                ioVar2.setText("");
                ioVar.setText(kh6.M0(2131744763, null));
                setRatingPaintColorKey(nwb.lk);
                this.M = true;
                z = false;
            } else {
                z = false;
                if (tl_starsRating2.next_level_stars == 0) {
                    this.a = 1.0f;
                    ioVar2.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(i3 - 1)));
                    ioVar.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating2.level)));
                } else {
                    long j = tl_starsRating2.current_level_stars;
                    this.a = r2f.a((r10 - j) / (r5 - j), 0.0f, 1.0f);
                    ioVar2.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating2.level)));
                    ioVar.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating2.level + 1)));
                }
            }
            this.U = true;
            boolean z2 = z;
            this.V = z2;
            this.W = z2;
            this.b0 = this.n;
            rp0Var.requestLayout();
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
            rp0Var.requestLayout();
            requestLayout();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            ViewPropertyAnimator duration = ioVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).start();
            ioVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(t63Var).start();
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            final byte b2 = 0;
            Runnable runnable = new Runnable(this) { // from class: h96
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
            bm.g3(runnable, 600L);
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
            rp0Var.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = ioVar2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L);
            t63 t63Var2 = t63.h;
            duration2.setInterpolator(t63Var2).start();
            ioVar.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(320L).setInterpolator(t63Var2).start();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
            Runnable runnable2 = new Runnable(this) { // from class: h96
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
            bm.g3(runnable2, 600L);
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
            setRatingPaintColorKey(nwb.Di);
            long j = tl_starsRating.stars;
            io ioVar = this.w;
            io ioVar2 = this.O;
            if (j <= 0) {
                this.a = 0.0f;
                ioVar2.setText("");
                ioVar.setText(kh6.M0(2131744763, null));
                setRatingPaintColorKey(nwb.lk);
                this.M = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = r2f.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    ioVar2.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level)));
                    ioVar.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(0.0f);
                    l96 l96Var = this.e;
                    l96Var.setScaleX(0.6f);
                    l96Var.setScaleY(0.6f);
                    l96Var.setAlpha(0.0f);
                    this.U = true;
                    this.V = true;
                    this.W = z;
                    this.b0 = this.n;
                    this.J.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    t63 t63Var = t63.h;
                    duration.setInterpolator(t63Var).start();
                    ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t63Var).start();
                    setPremiumCountColor(this.M);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                ioVar2.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level - 1)));
                ioVar.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(0.0f);
            l96 l96Var2 = this.e;
            l96Var2.setScaleX(0.6f);
            l96Var2.setScaleY(0.6f);
            l96Var2.setAlpha(0.0f);
            this.U = true;
            this.V = true;
            this.W = z;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            t63 t63Var2 = t63.h;
            duration2.setInterpolator(t63Var2).start();
            ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t63Var2).start();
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
            setRatingPaintColorKey(nwb.Di);
            long j = tl_starsRating.stars;
            io ioVar = this.w;
            io ioVar2 = this.O;
            if (j <= 0) {
                this.a = 0.5f;
                ioVar2.setText("");
                ioVar.setText(kh6.M0(2131744763, null));
                setRatingPaintColorKey(nwb.lk);
                this.M = true;
            } else {
                if (tl_starsRating.next_level_stars != 0) {
                    long j2 = tl_starsRating.current_level_stars;
                    z = false;
                    this.a = r2f.a((j - j2) / (r14 - j2), 0.0f, 1.0f);
                    ioVar2.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level)));
                    ioVar.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level + 1)));
                    setArrowX(1.0f);
                    l96 l96Var = this.e;
                    l96Var.setScaleX(0.6f);
                    l96Var.setScaleY(0.6f);
                    l96Var.setAlpha(0.0f);
                    this.U = true;
                    this.V = true;
                    this.W = z;
                    this.b0 = this.n;
                    this.J.requestLayout();
                    requestLayout();
                    ViewPropertyAnimator duration = ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
                    t63 t63Var = t63.h;
                    duration.setInterpolator(t63Var).start();
                    ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t63Var).start();
                    setPremiumCountColor(this.M);
                    setDefaultTextColor(true);
                    i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
                }
                this.a = 1.0f;
                ioVar2.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level - 1)));
                ioVar.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level)));
            }
            z = false;
            setArrowX(1.0f);
            l96 l96Var2 = this.e;
            l96Var2.setScaleX(0.6f);
            l96Var2.setScaleY(0.6f);
            l96Var2.setAlpha(0.0f);
            this.U = true;
            this.V = true;
            this.W = z;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
            ViewPropertyAnimator duration2 = ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L);
            t63 t63Var2 = t63.h;
            duration2.setInterpolator(t63Var2).start();
            ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t63Var2).start();
            setPremiumCountColor(this.M);
            setDefaultTextColor(true);
            i((int) tl_starsRating.stars, (int) tl_starsRating.next_level_stars);
        }
    }

    public final void h(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, boolean z) {
        int i;
        int i2 = tL_premium_boostsStatus.current_level_boosts;
        int i3 = tL_premium_boostsStatus.boosts;
        io ioVar = this.O;
        io ioVar2 = this.w;
        if ((i2 == i3 && z) || (i = tL_premium_boostsStatus.next_level_boosts) == 0) {
            this.a = 1.0f;
            ioVar.setText(kh6.a0("BoostsLevel", null, 2131753146, Integer.valueOf(tL_premium_boostsStatus.level - 1)));
            ioVar2.setText(kh6.a0("BoostsLevel", null, 2131753146, Integer.valueOf(tL_premium_boostsStatus.level)));
        } else {
            this.a = r2f.a((i3 - i2) / (i - i2), 0.0f, 1.0f);
            ioVar.setText(kh6.a0("BoostsLevel", null, 2131753146, Integer.valueOf(tL_premium_boostsStatus.level)));
            ioVar2.setText(kh6.a0("BoostsLevel", null, 2131753146, Integer.valueOf(tL_premium_boostsStatus.level + 1)));
        }
        ((FrameLayout.LayoutParams) ioVar2.getLayoutParams()).gravity = 5;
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
        spannableStringBuilder.append((CharSequence) "d").setSpan(new wo2(this.r, 0), 0, 1, 0);
        byte b = 2;
        spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) (i > 1200 ? kh6.S(null, i) : kh6.E(i, ',')));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "\u200a/\u200a");
        spannableStringBuilder.append((CharSequence) (i2 > 1200 ? kh6.S(null, i2) : kh6.E(i2, ',')));
        spannableStringBuilder.setSpan(new ml(b, dv7.z2, z), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.65f), length, spannableStringBuilder.length(), 33);
        l96 l96Var = this.e;
        l96Var.f = spannableStringBuilder;
        l96Var.requestLayout();
    }

    public final void j(int i, boolean z) {
        wo2 wo2Var;
        byte b = 0;
        if (i < 0) {
            wo2Var = new wo2(R.drawable.warning_sign, 0);
        } else {
            wo2Var = new wo2(this.r, 0);
            float f = this.s;
            wo2Var.I = f;
            wo2Var.J = f;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b2 = 1;
        spannableStringBuilder.append((CharSequence) "d").setSpan(wo2Var, 0, 1, 0);
        if (i >= 0 || !this.i0) {
            spannableStringBuilder.append((CharSequence) " ").setSpan(new RelativeSizeSpan(0.8f), 1, 2, 0);
            spannableStringBuilder.append((CharSequence) kh6.E(i, ','));
        }
        l96 l96Var = this.e;
        if (z) {
            SpannableStringBuilder spannableStringBuilder2 = l96Var.f;
            l96Var.f = spannableStringBuilder;
            TextPaint textPaint = l96Var.c;
            ArrayList arrayList = l96Var.h;
            if (l96Var.d != null) {
                arrayList.clear();
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(l96Var.f);
                int length = l96Var.f.length() - 1;
                int i2 = 0;
                while (length >= 0) {
                    char charAt = length < spannableStringBuilder2.length() ? spannableStringBuilder2.charAt(length) : ' ';
                    if (charAt != l96Var.f.charAt(length) && Character.isDigit(l96Var.f.charAt(length))) {
                        k96 k96Var = new k96();
                        arrayList.add(k96Var);
                        k96Var.e = l96Var.d.getSecondaryHorizontal(length);
                        k96Var.a = true;
                        if (i2 >= 1) {
                            i2 = 0;
                        }
                        int i3 = i2 + 1;
                        String valueOf = String.valueOf(charAt);
                        int i4 = (int) l96Var.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, i4, alignment, 1.0f, 0.0f, false);
                        ArrayList arrayList2 = k96Var.b;
                        arrayList2.add(staticLayout);
                        arrayList2.add(new StaticLayout(String.valueOf(l96Var.f.charAt(length)), textPaint, (int) l96Var.e, alignment, 1.0f, 0.0f, false));
                        spannableStringBuilder3.setSpan(new m03(b2), length, length + 1, 0);
                        i2 = i3;
                    }
                    length--;
                }
                l96Var.n = new StaticLayout(spannableStringBuilder3, textPaint, bm.M(12.0f) + ((int) l96Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    l96Var.r = true;
                    k96 k96Var2 = (k96) arrayList.get(i5);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    k96Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new i96(l96Var, k96Var2, b));
                    k96Var2.f.addListener(new j96(l96Var, k96Var2, b2));
                    k96Var2.f.setInterpolator(t63.g);
                    k96Var2.f.setDuration(250L);
                    k96Var2.f.setStartDelay(((arrayList.size() - 1) - i5) * 60);
                    k96Var2.f.start();
                }
            }
        } else {
            l96Var.f = spannableStringBuilder;
        }
        l96Var.requestLayout();
    }

    public final void k(TL_stars.StarGiftUpgradePrice starGiftUpgradePrice, long j, TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2) {
        this.N = true;
        setRatingPaintColorKey(nwb.Di);
        this.a = bm.A1(j, starGiftUpgradePrice.upgrade_stars, starGiftUpgradePrice2.upgrade_stars);
        this.O.setText(kh6.H(',', "Stars", (int) starGiftUpgradePrice.upgrade_stars));
        String H = kh6.H(',', "Stars", (int) starGiftUpgradePrice2.upgrade_stars);
        io ioVar = this.w;
        ioVar.setText(H);
        ((FrameLayout.LayoutParams) ioVar.getLayoutParams()).gravity = 5;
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02de  */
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
        l96 l96Var = this.e;
        if (!z4 && !this.U && (this.d || l96Var == null || !this.I || this.K)) {
            if (this.Q) {
                if (this.V || this.W) {
                    return;
                }
                l96Var.setAlpha(1.0f);
                l96Var.setScaleX(1.0f);
                l96Var.setScaleY(1.0f);
                return;
            }
            if (!this.K) {
                if (l96Var != null) {
                    l96Var.setAlpha(0.0f);
                    return;
                }
                return;
            }
            float measuredWidth2 = (((getMeasuredWidth() - (r0 << 1)) * 0.5f) + bm.M(14.0f)) - (l96Var.getMeasuredWidth() / 2.0f);
            if (this.d) {
                l96Var.setAlpha(1.0f);
                l96Var.setScaleX(1.0f);
                l96Var.setScaleY(1.0f);
            } else if (this.I) {
                this.d = true;
                l96Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator()).start();
            } else {
                l96Var.setAlpha(0.0f);
                l96Var.setScaleX(0.0f);
                l96Var.setScaleY(0.0f);
            }
            l96Var.setTranslationX(measuredWidth2);
            return;
        }
        int M = bm.M(14.0f);
        boolean z5 = this.U || this.a0;
        this.a0 = false;
        this.U = false;
        float translationX = z5 ? l96Var.getTranslationX() : 0.0f;
        float f8 = M;
        int i5 = M << 1;
        float max = (Math.max(this.n, (getMeasuredWidth() - i5) * this.y) + f8) - (l96Var.getMeasuredWidth() / 2.0f);
        if (this.R) {
            float f9 = l96Var.s;
            measuredWidth = Utilities.i(max, (getMeasuredWidth() - M) - l96Var.getMeasuredWidth(), f8);
            int i6 = this.n;
            if (i6 <= 0) {
                f4 = measuredWidth;
                f2 = f9;
                f3 = 0.0f;
            } else if (i6 >= getMeasuredWidth() - i5) {
                f = f9;
                f4 = measuredWidth;
                f2 = f;
                f3 = 1.0f;
            } else {
                f3 = Utilities.i((this.n - (measuredWidth - f8)) / l96Var.getMeasuredWidth(), 1.0f, 0.0f);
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
            if (f8 > (getMeasuredWidth() - M) - l96Var.getMeasuredWidth()) {
                measuredWidth = (getMeasuredWidth() - M) - l96Var.getMeasuredWidth();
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
            l96Var.setAlpha(1.0f);
        }
        l96Var.setTranslationX(translationX);
        l96Var.setPivotX(l96Var.getMeasuredWidth() / 2.0f);
        l96Var.setPivotY(l96Var.getMeasuredHeight());
        if (!z5) {
            l96Var.setScaleX(0.0f);
            l96Var.setScaleY(0.0f);
            TextPaint textPaint2 = l96Var.c;
            ArrayList arrayList = l96Var.h;
            arrayList.clear();
            LimitPreviewView limitPreviewView = l96Var.E;
            if (!limitPreviewView.Q || limitPreviewView.b != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l96Var.f);
                int i7 = 0;
                int i8 = 0;
                boolean z8 = true;
                while (i7 < l96Var.f.length()) {
                    if (Character.isDigit(l96Var.f.charAt(i7))) {
                        k96 k96Var = new k96();
                        arrayList.add(k96Var);
                        f6 = f2;
                        k96Var.e = l96Var.d.getSecondaryHorizontal(i7);
                        k96Var.d = z8;
                        if (i8 >= 1) {
                            z8 = !z8;
                            i8 = 0;
                        }
                        i8++;
                        int charAt = l96Var.f.charAt(i7) - '0';
                        if (charAt == 0) {
                            charAt = 10;
                        }
                        z3 = z5;
                        int i9 = 1;
                        while (i9 <= charAt) {
                            int i10 = charAt;
                            TextPaint textPaint3 = textPaint2;
                            k96Var.b.add(new StaticLayout(String.valueOf(i9 == 10 ? 0 : i9), textPaint3, (int) l96Var.e, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
                            i9++;
                            textPaint2 = textPaint3;
                            charAt = i10;
                        }
                        textPaint = textPaint2;
                        spannableStringBuilder.setSpan(new m03((byte) 1), i7, i7 + 1, 0);
                    } else {
                        f6 = f2;
                        z3 = z5;
                        textPaint = textPaint2;
                    }
                    i7++;
                    textPaint2 = textPaint;
                    f2 = f6;
                    z5 = z3;
                }
                f5 = f2;
                z2 = z5;
                l96Var.n = new StaticLayout(spannableStringBuilder, textPaint2, bm.M(12.0f) + ((int) l96Var.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    l96Var.r = true;
                    k96 k96Var2 = (k96) arrayList.get(i11);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    k96Var2.f = ofFloat;
                    ofFloat.addUpdateListener(new i96(l96Var, k96Var2, (byte) 1));
                    k96Var2.f.addListener(new j96(l96Var, k96Var2, (byte) 0));
                    k96Var2.f.setInterpolator(t63.g);
                    k96Var2.f.setDuration(750L);
                    k96Var2.f.setStartDelay(((arrayList.size() - 1) - i11) * 60);
                    k96Var2.f.start();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.j0 = ofFloat2;
                final float f10 = this.n;
                if (z2) {
                    this.n = this.b0;
                }
                final boolean z9 = !this.k0;
                this.k0 = true;
                final float f11 = f5;
                final boolean z10 = z2;
                final float f12 = f3;
                final float f13 = translationX;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: g96
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i12 = LimitPreviewView.p0;
                        LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                        l96 l96Var2 = limitPreviewView2.e;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float min = Math.min(1.0f, floatValue);
                        if (floatValue > 1.0f && z9) {
                            if (!limitPreviewView2.H) {
                                limitPreviewView2.H = true;
                                try {
                                    l96Var2.performHapticFeedback(3);
                                } catch (Exception unused) {
                                }
                            }
                            l96Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.c0);
                        } else if (!limitPreviewView2.k0) {
                            l96Var2.setRotation(limitPreviewView2.c0);
                        }
                        if (valueAnimator == limitPreviewView2.j0) {
                            l96Var2.setTranslationX(bm.U1(f13, f4, min));
                            float U1 = bm.U1(f11, f12, min);
                            if (l96Var2.s != U1) {
                                l96Var2.s = U1;
                                l96Var2.w = true;
                                l96Var2.invalidate();
                            }
                            l96Var2.setPivotX(l96Var2.getMeasuredWidth() * U1);
                        }
                        float min2 = Math.min(1.0f, 2.0f * min);
                        if (z10) {
                            limitPreviewView2.n = (int) bm.U1(limitPreviewView2.b0, f10, min);
                            limitPreviewView2.J.invalidate();
                        } else {
                            l96Var2.setScaleX(min2);
                            l96Var2.setScaleY(min2);
                        }
                        if (z6) {
                            l96Var2.setScaleX(bm.U1(0.6f, 1.0f, floatValue));
                            l96Var2.setScaleY(bm.U1(0.6f, 1.0f, floatValue));
                            l96Var2.setAlpha(floatValue);
                        } else if (z7) {
                            float f14 = 1.0f - floatValue;
                            l96Var2.setScaleX(bm.U1(0.6f, 1.0f, f14));
                            l96Var2.setScaleY(bm.U1(0.6f, 1.0f, f14));
                            l96Var2.setAlpha(f14);
                        }
                    }
                });
                this.j0.addListener(new si4((byte) 10, this, z9));
                this.j0.setInterpolator(new OvershootInterpolator());
                if (this.a0) {
                    ValueAnimator valueAnimator = this.j0;
                    if (z7) {
                        valueAnimator.setInterpolator(t63.i);
                        this.j0.setDuration(320L);
                    } else if (z6) {
                        valueAnimator.setInterpolator(t63.h);
                        this.j0.setDuration(500L);
                    } else {
                        valueAnimator.setDuration(1000L);
                        this.j0.setStartDelay(200L);
                    }
                } else {
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new gc4((Object) this, (byte) 29));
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
        final float f112 = f5;
        final boolean z102 = z2;
        final float f122 = f3;
        final float f132 = translationX;
        ofFloat22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: g96
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i12 = LimitPreviewView.p0;
                LimitPreviewView limitPreviewView2 = LimitPreviewView.this;
                l96 l96Var2 = limitPreviewView2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float min = Math.min(1.0f, floatValue);
                if (floatValue > 1.0f && z92) {
                    if (!limitPreviewView2.H) {
                        limitPreviewView2.H = true;
                        try {
                            l96Var2.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    l96Var2.setRotation(((floatValue - 1.0f) * 60.0f) + limitPreviewView2.c0);
                } else if (!limitPreviewView2.k0) {
                    l96Var2.setRotation(limitPreviewView2.c0);
                }
                if (valueAnimator2 == limitPreviewView2.j0) {
                    l96Var2.setTranslationX(bm.U1(f132, f4, min));
                    float U1 = bm.U1(f112, f122, min);
                    if (l96Var2.s != U1) {
                        l96Var2.s = U1;
                        l96Var2.w = true;
                        l96Var2.invalidate();
                    }
                    l96Var2.setPivotX(l96Var2.getMeasuredWidth() * U1);
                }
                float min2 = Math.min(1.0f, 2.0f * min);
                if (z102) {
                    limitPreviewView2.n = (int) bm.U1(limitPreviewView2.b0, f102, min);
                    limitPreviewView2.J.invalidate();
                } else {
                    l96Var2.setScaleX(min2);
                    l96Var2.setScaleY(min2);
                }
                if (z6) {
                    l96Var2.setScaleX(bm.U1(0.6f, 1.0f, floatValue));
                    l96Var2.setScaleY(bm.U1(0.6f, 1.0f, floatValue));
                    l96Var2.setAlpha(floatValue);
                } else if (z7) {
                    float f14 = 1.0f - floatValue;
                    l96Var2.setScaleX(bm.U1(0.6f, 1.0f, f14));
                    l96Var2.setScaleY(bm.U1(0.6f, 1.0f, f14));
                    l96Var2.setAlpha(f14);
                }
            }
        });
        this.j0.addListener(new si4((byte) 10, this, z92));
        this.j0.setInterpolator(new OvershootInterpolator());
        if (this.a0) {
        }
        this.j0.start();
        this.d = true;
    }

    public void setBagePosition(float f) {
        this.y = r2f.a(f, 0.1f, 0.9f);
    }

    public void setDarkGradientProvider(m96 m96Var) {
        this.f0 = m96Var;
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
        setRatingPaintColorKey(nwb.Di);
        long j = tl_starsRating.current_level_stars;
        long j2 = tl_starsRating.stars;
        io ioVar = this.O;
        io ioVar2 = this.w;
        if (j2 <= 0) {
            this.a = 0.5f;
            ioVar.setText("");
            ioVar2.setText(kh6.M0(2131744763, null));
            setRatingPaintColorKey(nwb.lk);
            this.M = true;
        } else {
            if (tl_starsRating.next_level_stars == 0) {
                this.a = 1.0f;
                ioVar.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level - 1)));
                ioVar2.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level)));
            } else {
                this.a = r2f.a((j2 - j) / (r12 - j), 0.0f, 1.0f);
                ioVar.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level)));
                ioVar2.setText(kh6.a0(null, null, 2131744764, Integer.valueOf(tl_starsRating.level + 1)));
            }
        }
        ((FrameLayout.LayoutParams) ioVar2.getLayoutParams()).gravity = 5;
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

    public void setStaticGradinet(bt8 bt8Var) {
        this.F = bt8Var;
    }

    public void setStatus(int i, int i2, boolean z) {
        if (this.b == i) {
            z = false;
        }
        this.b = i;
        this.a = r2f.a(i / i2, 0.0f, 1.0f);
        if (z) {
            this.a0 = true;
            this.b0 = this.n;
            this.J.requestLayout();
            requestLayout();
        }
        io ioVar = this.w;
        ((FrameLayout.LayoutParams) ioVar.getLayoutParams()).gravity = 5;
        this.x.setVisibility(8);
        this.P.setVisibility(8);
        this.O.setText("0");
        ioVar.setText(String.valueOf(i2));
        j(i, false);
        this.Q = true;
        this.R = true;
    }

    public void setType(int i) {
        io ioVar = this.w;
        int i2 = this.r;
        l96 l96Var = this.e;
        if (i == 6) {
            if (l96Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "d ").setSpan(new wo2(i2, 0), 0, 1, 0);
                spannableStringBuilder.append((CharSequence) (njc.h(njc.t0).p() ? "4 GB" : "2 GB"));
                l96Var.f = spannableStringBuilder;
            }
            ioVar.setText("4 GB");
            return;
        }
        if (i == 11) {
            if (l96Var != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d").setSpan(new wo2(i2, 0), 0, 1, 0);
                l96Var.f = spannableStringBuilder2;
            }
            ioVar.setText("");
        }
    }

    @Override // fwb
    public final void updateColors() {
        io ioVar;
        io ioVar2;
        iwb iwbVar = this.T;
        try {
            if (this.o0 && (ioVar2 = this.O) != null) {
                ioVar2.setTextColor(nwb.w0(nwb.G6, iwbVar));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            if (this.m0 && (ioVar = this.w) != null) {
                ioVar.setTextColor(nwb.w0(nwb.G6, iwbVar));
            }
            int i = this.n0;
            if (i >= 0) {
                this.L.setColor(nwb.w0(i, iwbVar));
                rp0 rp0Var = this.J;
                if (rp0Var != null) {
                    rp0Var.invalidate();
                }
                l96 l96Var = this.e;
                if (l96Var != null) {
                    l96Var.invalidate();
                }
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public LimitPreviewView(Context context, int i, int i2, int i3, iwb iwbVar) {
        this(context, i, i2, i3, 0.5f, iwbVar);
    }
}

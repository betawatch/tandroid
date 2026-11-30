// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ua6 extends FrameLayout implements qrb {
    public final /* synthetic */ wa6 E;
    public final dh0 a;
    public final SpannableStringBuilder b;
    public final ah2 c;
    public final TextView d;
    public final ah2 e;
    public final TextView f;
    public final m2a h;
    public final sa6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ua6(wa6 wa6Var, Context context) {
        super(context);
        this.E = wa6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(xd6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        ls2.s(textView, 1, 15.0f);
        int i = xrb.L6;
        vsb.X(textView, i, null);
        textView.setGravity(xd6.a0 ? 5 : 3);
        textView.setText(xd6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, rwe.r(-2, -2, 16));
        ah2 ah2Var = new ah2(context, z, false, 0 == true ? 1 : 0);
        ah2Var.w = xrb.b0(hl.M(4.0f), xrb.p1(0.15f, xrb.w0(null, i, false)));
        this.c = ah2Var;
        ah2Var.setTypeface(hl.o());
        ah2Var.setPadding(hl.M(5.33f), hl.M(2.0f), hl.M(5.33f), hl.M(2.0f));
        ah2Var.setTextSize(hl.M(12.0f));
        vsb.U(ah2Var, i, null);
        linearLayout.addView(ah2Var, rwe.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, rwe.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        m2a m2aVar = new m2a(null, context, true);
        this.h = m2aVar;
        m2aVar.setReportChanges(true);
        m2aVar.setDelegate(new zh4(this, (byte) 11));
        m2aVar.setProgress(oa6.c() / 100.0f);
        m2aVar.setImportantForAccessibility(2);
        addView(m2aVar, rwe.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = xrb.y6;
        textView2.setTextColor(xrb.w0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(xd6.M0(2131748620, null));
        frameLayout.addView(textView2, rwe.e(-2, -2, 19));
        ah2 ah2Var2 = new ah2(this, context);
        this.e = ah2Var2;
        ah2Var2.b(0.45f, 240L, v43.h);
        ah2Var2.setGravity(1);
        ah2Var2.setTextSize(hl.M(13.0f));
        vsb.U(ah2Var2, xrb.n6, null);
        frameLayout.addView(ah2Var2, rwe.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        dh0 dh0Var = new dh0();
        this.a = dh0Var;
        dh0Var.a = ah2Var2.getPaint();
        dh0Var.f = hl.M(1.5f);
        dh0Var.setBounds(hl.M(3.0f), hl.M(-20.0f), hl.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(dh0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(xrb.w0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(xd6.M0(2131748619, null));
        frameLayout.addView(textView3, rwe.e(-2, -2, 21));
        addView(frameLayout, rwe.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new sa6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = oa6.c();
        ah2 ah2Var = this.e;
        ah2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            ah2Var.c(xd6.M0(2131748622, null), !xd6.a0, true);
        } else if (c >= 100) {
            ah2Var.c(xd6.M0(2131748621, null), !xd6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            ah2Var.c(hl.H2(xd6.M0(2131748613, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !xd6.a0, true);
        }
        String upperCase = xd6.M0(oa6.f() ? 2131748619 : 2131748620, null).toUpperCase();
        ah2 ah2Var2 = this.c;
        ah2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            ah2Var2.clearAnimation();
            tn8.t(ah2Var2.animate().alpha(z ? 1.0f : 0.0f), v43.h, 220L);
        }
        float f2 = c >= 100 ? 1.0f : 0.0f;
        if (this.s != f2) {
            this.s = f2;
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.w = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, f2);
            this.w = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ra6
                public final /* synthetic */ ua6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    ua6 ua6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ua6Var.f;
                            int w0 = xrb.w0(null, xrb.y6, false);
                            int w02 = xrb.w0(null, xrb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ua6Var.s = floatValue;
                            textView.setTextColor(fn2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = ua6Var.d;
                            int w03 = xrb.w0(null, xrb.y6, false);
                            int w04 = xrb.w0(null, xrb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ua6Var.x = floatValue2;
                            textView2.setTextColor(fn2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.w.addListener(new ta6(this, f2, (byte) 0));
            this.w.setInterpolator(v43.h);
            this.w.setDuration(320L);
            this.w.start();
        }
        float f3 = c <= 0 ? 1.0f : 0.0f;
        if (this.x != f3) {
            this.x = f3;
            ValueAnimator valueAnimator2 = this.y;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.y = null;
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.x, f3);
            this.y = ofFloat2;
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ra6
                public final /* synthetic */ ua6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    ua6 ua6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ua6Var.f;
                            int w0 = xrb.w0(null, xrb.y6, false);
                            int w02 = xrb.w0(null, xrb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ua6Var.s = floatValue;
                            textView.setTextColor(fn2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = ua6Var.d;
                            int w03 = xrb.w0(null, xrb.y6, false);
                            int w04 = xrb.w0(null, xrb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ua6Var.x = floatValue2;
                            textView2.setTextColor(fn2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.y.addListener(new ta6(this, f3, (byte) 1));
            this.y.setInterpolator(v43.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.y6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(112.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        this.n.onPopulateAccessibilityEvent(this, accessibilityEvent);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return this.n.performAccessibilityAction(this, i, bundle);
    }

    @Override // qrb
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(fn2.f(this.s, xrb.w0(null, xrb.y6, false), xrb.w0(null, xrb.n6, false)));
                }
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(fn2.f(this.x, xrb.w0(null, xrb.y6, false), xrb.w0(null, xrb.n6, false)));
        }
        ah2 ah2Var = this.c;
        if (ah2Var != null) {
            ah2Var.invalidate();
        }
    }
}

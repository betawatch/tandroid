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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ml6 extends FrameLayout implements ypd {
    public final /* synthetic */ ol6 H;
    public final vj0 a;
    public final SpannableStringBuilder b;
    public final xk2 c;
    public final TextView d;
    public final xk2 e;
    public final TextView f;
    public final wfa h;
    public final kl6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ml6(ol6 ol6Var, Context context) {
        super(context);
        this.H = ol6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(oo6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        rw2.t(textView, 1, 15.0f);
        int i = fqd.F6;
        hrd.X(textView, i, null);
        textView.setGravity(oo6.a0 ? 5 : 3);
        textView.setText(oo6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, hyg.r(-2, -2, 16));
        xk2 xk2Var = new xk2(context, z, false, 0 == true ? 1 : 0);
        xk2Var.w = fqd.Z(an.M(4.0f), fqd.q1(0.15f, fqd.v0(null, i, false)));
        this.c = xk2Var;
        xk2Var.setTypeface(an.o());
        xk2Var.setPadding(an.M(5.33f), an.M(2.0f), an.M(5.33f), an.M(2.0f));
        xk2Var.setTextSize(an.M(12.0f));
        hrd.U(xk2Var, i, null);
        linearLayout.addView(xk2Var, hyg.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, hyg.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        wfa wfaVar = new wfa(null, context, true);
        this.h = wfaVar;
        wfaVar.setReportChanges(true);
        wfaVar.setDelegate(new al3(this, (byte) 16));
        wfaVar.setProgress(gl6.c() / 100.0f);
        wfaVar.setImportantForAccessibility(2);
        addView(wfaVar, hyg.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = fqd.s6;
        textView2.setTextColor(fqd.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(oo6.M0(2131748513, null));
        frameLayout.addView(textView2, hyg.e(-2, -2, 19));
        xk2 xk2Var2 = new xk2(this, context);
        this.e = xk2Var2;
        xk2Var2.b(0.45f, 240L, c93.h);
        xk2Var2.setGravity(1);
        xk2Var2.setTextSize(an.M(13.0f));
        hrd.U(xk2Var2, fqd.h6, null);
        frameLayout.addView(xk2Var2, hyg.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        vj0 vj0Var = new vj0();
        this.a = vj0Var;
        vj0Var.a = xk2Var2.getPaint();
        vj0Var.f = an.M(1.5f);
        vj0Var.setBounds(an.M(3.0f), an.M(-20.0f), an.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(vj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(fqd.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(oo6.M0(2131748512, null));
        frameLayout.addView(textView3, hyg.e(-2, -2, 21));
        addView(frameLayout, hyg.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new kl6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = gl6.c();
        xk2 xk2Var = this.e;
        xk2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            xk2Var.c(oo6.M0(2131748515, null), !oo6.a0, true);
        } else if (c >= 100) {
            xk2Var.c(oo6.M0(2131748514, null), !oo6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            xk2Var.c(an.L2(oo6.M0(2131748506, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !oo6.a0, true);
        }
        String upperCase = oo6.M0(gl6.f() ? 2131748512 : 2131748513, null).toUpperCase();
        xk2 xk2Var2 = this.c;
        xk2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            xk2Var2.clearAnimation();
            g09.u(xk2Var2.animate().alpha(z ? 1.0f : 0.0f), c93.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jl6
                public final /* synthetic */ ml6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    ml6 ml6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ml6Var.f;
                            int v0 = fqd.v0(null, fqd.s6, false);
                            int v02 = fqd.v0(null, fqd.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ml6Var.s = floatValue;
                            textView.setTextColor(fr2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = ml6Var.d;
                            int v03 = fqd.v0(null, fqd.s6, false);
                            int v04 = fqd.v0(null, fqd.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ml6Var.x = floatValue2;
                            textView2.setTextColor(fr2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new ll6(this, f2, (byte) 0));
            this.w.setInterpolator(c93.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jl6
                public final /* synthetic */ ml6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    ml6 ml6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ml6Var.f;
                            int v0 = fqd.v0(null, fqd.s6, false);
                            int v02 = fqd.v0(null, fqd.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ml6Var.s = floatValue;
                            textView.setTextColor(fr2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = ml6Var.d;
                            int v03 = fqd.v0(null, fqd.s6, false);
                            int v04 = fqd.v0(null, fqd.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ml6Var.x = floatValue2;
                            textView2.setTextColor(fr2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new ll6(this, f3, (byte) 1));
            this.y.setInterpolator(c93.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.s6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(112.0f), TLObject.FLAG_30));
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

    @Override // ypd
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(fr2.f(this.s, fqd.v0(null, fqd.s6, false), fqd.v0(null, fqd.h6, false)));
                }
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(fr2.f(this.x, fqd.v0(null, fqd.s6, false), fqd.v0(null, fqd.h6, false)));
        }
        xk2 xk2Var = this.c;
        if (xk2Var != null) {
            xk2Var.invalidate();
        }
    }
}

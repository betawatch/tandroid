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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ge6 extends FrameLayout implements bwb {
    public final /* synthetic */ ie6 E;
    public final mi0 a;
    public final SpannableStringBuilder b;
    public final pi2 c;
    public final TextView d;
    public final pi2 e;
    public final TextView f;
    public final l6a h;
    public final ee6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ge6(ie6 ie6Var, Context context) {
        super(context);
        this.E = ie6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(jh6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        ku2.s(textView, 1, 15.0f);
        int i = jwb.L6;
        hxb.X(textView, i, null);
        textView.setGravity(jh6.a0 ? 5 : 3);
        textView.setText(jh6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, b1f.r(-2, -2, 16));
        pi2 pi2Var = new pi2(context, z, false, 0 == true ? 1 : 0);
        pi2Var.w = jwb.b0(am.M(4.0f), jwb.r1(0.15f, jwb.x0(null, i, false)));
        this.c = pi2Var;
        pi2Var.setTypeface(am.o());
        pi2Var.setPadding(am.M(5.33f), am.M(2.0f), am.M(5.33f), am.M(2.0f));
        pi2Var.setTextSize(am.M(12.0f));
        hxb.U(pi2Var, i, null);
        linearLayout.addView(pi2Var, b1f.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, b1f.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        l6a l6aVar = new l6a(null, context, true);
        this.h = l6aVar;
        l6aVar.setReportChanges(true);
        l6aVar.setDelegate(new w64(this, (byte) 15));
        l6aVar.setProgress(ae6.c() / 100.0f);
        l6aVar.setImportantForAccessibility(2);
        addView(l6aVar, b1f.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = jwb.y6;
        textView2.setTextColor(jwb.x0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(jh6.M0(2131748601, null));
        frameLayout.addView(textView2, b1f.e(-2, -2, 19));
        pi2 pi2Var2 = new pi2(this, context);
        this.e = pi2Var2;
        pi2Var2.b(0.45f, 240L, r63.h);
        pi2Var2.setGravity(1);
        pi2Var2.setTextSize(am.M(13.0f));
        hxb.U(pi2Var2, jwb.n6, null);
        frameLayout.addView(pi2Var2, b1f.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        mi0 mi0Var = new mi0();
        this.a = mi0Var;
        mi0Var.a = pi2Var2.getPaint();
        mi0Var.f = am.M(1.5f);
        mi0Var.setBounds(am.M(3.0f), am.M(-20.0f), am.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(mi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(jwb.x0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(jh6.M0(2131748600, null));
        frameLayout.addView(textView3, b1f.e(-2, -2, 21));
        addView(frameLayout, b1f.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new ee6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = ae6.c();
        pi2 pi2Var = this.e;
        pi2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            pi2Var.c(jh6.M0(2131748603, null), !jh6.a0, true);
        } else if (c >= 100) {
            pi2Var.c(jh6.M0(2131748602, null), !jh6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            pi2Var.c(am.J2(jh6.M0(2131748594, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !jh6.a0, true);
        }
        String upperCase = jh6.M0(ae6.f() ? 2131748600 : 2131748601, null).toUpperCase();
        pi2 pi2Var2 = this.c;
        pi2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            pi2Var2.clearAnimation();
            zr8.t(pi2Var2.animate().alpha(z ? 1.0f : 0.0f), r63.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: de6
                public final /* synthetic */ ge6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    ge6 ge6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ge6Var.f;
                            int x0 = jwb.x0(null, jwb.y6, false);
                            int x02 = jwb.x0(null, jwb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ge6Var.s = floatValue;
                            textView.setTextColor(vo2.f(floatValue, x0, x02));
                            break;
                        default:
                            TextView textView2 = ge6Var.d;
                            int x03 = jwb.x0(null, jwb.y6, false);
                            int x04 = jwb.x0(null, jwb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ge6Var.x = floatValue2;
                            textView2.setTextColor(vo2.f(floatValue2, x03, x04));
                            break;
                    }
                }
            });
            this.w.addListener(new fe6(this, f2, (byte) 0));
            this.w.setInterpolator(r63.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: de6
                public final /* synthetic */ ge6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    ge6 ge6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ge6Var.f;
                            int x0 = jwb.x0(null, jwb.y6, false);
                            int x02 = jwb.x0(null, jwb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ge6Var.s = floatValue;
                            textView.setTextColor(vo2.f(floatValue, x0, x02));
                            break;
                        default:
                            TextView textView2 = ge6Var.d;
                            int x03 = jwb.x0(null, jwb.y6, false);
                            int x04 = jwb.x0(null, jwb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ge6Var.x = floatValue2;
                            textView2.setTextColor(vo2.f(floatValue2, x03, x04));
                            break;
                    }
                }
            });
            this.y.addListener(new fe6(this, f3, (byte) 1));
            this.y.setInterpolator(r63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.y6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(112.0f), TLObject.FLAG_30));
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

    @Override // bwb
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(vo2.f(this.s, jwb.x0(null, jwb.y6, false), jwb.x0(null, jwb.n6, false)));
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(vo2.f(this.x, jwb.x0(null, jwb.y6, false), jwb.x0(null, jwb.n6, false)));
        }
        pi2 pi2Var = this.c;
        if (pi2Var != null) {
            pi2Var.invalidate();
        }
    }
}

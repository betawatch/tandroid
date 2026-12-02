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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mc6 extends FrameLayout implements ptb {
    public final /* synthetic */ oc6 E;
    public final ai0 a;
    public final SpannableStringBuilder b;
    public final gi2 c;
    public final TextView d;
    public final gi2 e;
    public final TextView f;
    public final f4a h;
    public final kc6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public mc6(oc6 oc6Var, Context context) {
        super(context);
        this.E = oc6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(pf6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        wt2.t(textView, 1, 15.0f);
        int i = xtb.L6;
        vub.X(textView, i, null);
        textView.setGravity(pf6.a0 ? 5 : 3);
        textView.setText(pf6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, tye.r(-2, -2, 16));
        gi2 gi2Var = new gi2(context, z, false, 0 == true ? 1 : 0);
        gi2Var.w = xtb.b0(ol.M(4.0f), xtb.p1(0.15f, xtb.w0(null, i, false)));
        this.c = gi2Var;
        gi2Var.setTypeface(ol.o());
        gi2Var.setPadding(ol.M(5.33f), ol.M(2.0f), ol.M(5.33f), ol.M(2.0f));
        gi2Var.setTextSize(ol.M(12.0f));
        vub.U(gi2Var, i, null);
        linearLayout.addView(gi2Var, tye.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, tye.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        f4a f4aVar = new f4a(null, context, true);
        this.h = f4aVar;
        f4aVar.setReportChanges(true);
        f4aVar.setDelegate(new nz3(this, (byte) 15));
        f4aVar.setProgress(gc6.c() / 100.0f);
        f4aVar.setImportantForAccessibility(2);
        addView(f4aVar, tye.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = xtb.y6;
        textView2.setTextColor(xtb.w0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(pf6.M0(2131748617, null));
        frameLayout.addView(textView2, tye.e(-2, -2, 19));
        gi2 gi2Var2 = new gi2(this, context);
        this.e = gi2Var2;
        gi2Var2.b(0.45f, 240L, j63.h);
        gi2Var2.setGravity(1);
        gi2Var2.setTextSize(ol.M(13.0f));
        vub.U(gi2Var2, xtb.n6, null);
        frameLayout.addView(gi2Var2, tye.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        ai0 ai0Var = new ai0();
        this.a = ai0Var;
        ai0Var.a = gi2Var2.getPaint();
        ai0Var.f = ol.M(1.5f);
        ai0Var.setBounds(ol.M(3.0f), ol.M(-20.0f), ol.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(ai0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(xtb.w0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(pf6.M0(2131748616, null));
        frameLayout.addView(textView3, tye.e(-2, -2, 21));
        addView(frameLayout, tye.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new kc6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = gc6.c();
        gi2 gi2Var = this.e;
        gi2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            gi2Var.c(pf6.M0(2131748619, null), !pf6.a0, true);
        } else if (c >= 100) {
            gi2Var.c(pf6.M0(2131748618, null), !pf6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            gi2Var.c(ol.H2(pf6.M0(2131748610, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !pf6.a0, true);
        }
        String upperCase = pf6.M0(gc6.f() ? 2131748616 : 2131748617, null).toUpperCase();
        gi2 gi2Var2 = this.c;
        gi2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            gi2Var2.clearAnimation();
            op8.t(gi2Var2.animate().alpha(z ? 1.0f : 0.0f), j63.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jc6
                public final /* synthetic */ mc6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    mc6 mc6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = mc6Var.f;
                            int w0 = xtb.w0(null, xtb.y6, false);
                            int w02 = xtb.w0(null, xtb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            mc6Var.s = floatValue;
                            textView.setTextColor(lo2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = mc6Var.d;
                            int w03 = xtb.w0(null, xtb.y6, false);
                            int w04 = xtb.w0(null, xtb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            mc6Var.x = floatValue2;
                            textView2.setTextColor(lo2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.w.addListener(new lc6(this, f2, (byte) 0));
            this.w.setInterpolator(j63.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jc6
                public final /* synthetic */ mc6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    mc6 mc6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = mc6Var.f;
                            int w0 = xtb.w0(null, xtb.y6, false);
                            int w02 = xtb.w0(null, xtb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            mc6Var.s = floatValue;
                            textView.setTextColor(lo2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = mc6Var.d;
                            int w03 = xtb.w0(null, xtb.y6, false);
                            int w04 = xtb.w0(null, xtb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            mc6Var.x = floatValue2;
                            textView2.setTextColor(lo2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.y.addListener(new lc6(this, f3, (byte) 1));
            this.y.setInterpolator(j63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.y6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(112.0f), TLObject.FLAG_30));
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

    @Override // ptb
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(lo2.f(this.s, xtb.w0(null, xtb.y6, false), xtb.w0(null, xtb.n6, false)));
                }
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(lo2.f(this.x, xtb.w0(null, xtb.y6, false), xtb.w0(null, xtb.n6, false)));
        }
        gi2 gi2Var = this.c;
        if (gi2Var != null) {
            gi2Var.invalidate();
        }
    }
}

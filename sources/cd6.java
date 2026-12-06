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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cd6 extends FrameLayout implements kvb {
    public final /* synthetic */ ed6 E;
    public final gi0 a;
    public final SpannableStringBuilder b;
    public final li2 c;
    public final TextView d;
    public final li2 e;
    public final TextView f;
    public final x5a h;
    public final ad6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cd6(ed6 ed6Var, Context context) {
        super(context);
        this.E = ed6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(fg6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        gu2.s(textView, 1, 15.0f);
        int i = svb.L6;
        qwb.X(textView, i, null);
        textView.setGravity(fg6.a0 ? 5 : 3);
        textView.setText(fg6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, n0f.r(-2, -2, 16));
        li2 li2Var = new li2(context, z, false, 0 == true ? 1 : 0);
        li2Var.w = svb.b0(ul.M(4.0f), svb.r1(0.15f, svb.x0(null, i, false)));
        this.c = li2Var;
        li2Var.setTypeface(ul.o());
        li2Var.setPadding(ul.M(5.33f), ul.M(2.0f), ul.M(5.33f), ul.M(2.0f));
        li2Var.setTextSize(ul.M(12.0f));
        qwb.U(li2Var, i, null);
        linearLayout.addView(li2Var, n0f.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, n0f.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        x5a x5aVar = new x5a(null, context, true);
        this.h = x5aVar;
        x5aVar.setReportChanges(true);
        x5aVar.setDelegate(new ad3(this, (byte) 18));
        x5aVar.setProgress(wc6.c() / 100.0f);
        x5aVar.setImportantForAccessibility(2);
        addView(x5aVar, n0f.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = svb.y6;
        textView2.setTextColor(svb.x0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(fg6.M0(2131748618, null));
        frameLayout.addView(textView2, n0f.e(-2, -2, 19));
        li2 li2Var2 = new li2(this, context);
        this.e = li2Var2;
        li2Var2.b(0.45f, 240L, n63.h);
        li2Var2.setGravity(1);
        li2Var2.setTextSize(ul.M(13.0f));
        qwb.U(li2Var2, svb.n6, null);
        frameLayout.addView(li2Var2, n0f.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        gi0 gi0Var = new gi0();
        this.a = gi0Var;
        gi0Var.a = li2Var2.getPaint();
        gi0Var.f = ul.M(1.5f);
        gi0Var.setBounds(ul.M(3.0f), ul.M(-20.0f), ul.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(gi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(svb.x0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(fg6.M0(2131748617, null));
        frameLayout.addView(textView3, n0f.e(-2, -2, 21));
        addView(frameLayout, n0f.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new ad6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = wc6.c();
        li2 li2Var = this.e;
        li2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            li2Var.c(fg6.M0(2131748620, null), !fg6.a0, true);
        } else if (c >= 100) {
            li2Var.c(fg6.M0(2131748619, null), !fg6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            li2Var.c(ul.I2(fg6.M0(2131748611, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !fg6.a0, true);
        }
        String upperCase = fg6.M0(wc6.f() ? 2131748617 : 2131748618, null).toUpperCase();
        li2 li2Var2 = this.c;
        li2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            li2Var2.clearAnimation();
            er8.t(li2Var2.animate().alpha(z ? 1.0f : 0.0f), n63.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zc6
                public final /* synthetic */ cd6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    cd6 cd6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = cd6Var.f;
                            int x0 = svb.x0(null, svb.y6, false);
                            int x02 = svb.x0(null, svb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            cd6Var.s = floatValue;
                            textView.setTextColor(qo2.f(floatValue, x0, x02));
                            break;
                        default:
                            TextView textView2 = cd6Var.d;
                            int x03 = svb.x0(null, svb.y6, false);
                            int x04 = svb.x0(null, svb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            cd6Var.x = floatValue2;
                            textView2.setTextColor(qo2.f(floatValue2, x03, x04));
                            break;
                    }
                }
            });
            this.w.addListener(new bd6(this, f2, (byte) 0));
            this.w.setInterpolator(n63.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zc6
                public final /* synthetic */ cd6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    cd6 cd6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = cd6Var.f;
                            int x0 = svb.x0(null, svb.y6, false);
                            int x02 = svb.x0(null, svb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            cd6Var.s = floatValue;
                            textView.setTextColor(qo2.f(floatValue, x0, x02));
                            break;
                        default:
                            TextView textView2 = cd6Var.d;
                            int x03 = svb.x0(null, svb.y6, false);
                            int x04 = svb.x0(null, svb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            cd6Var.x = floatValue2;
                            textView2.setTextColor(qo2.f(floatValue2, x03, x04));
                            break;
                    }
                }
            });
            this.y.addListener(new bd6(this, f3, (byte) 1));
            this.y.setInterpolator(n63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.y6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(112.0f), TLObject.FLAG_30));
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

    @Override // kvb
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(qo2.f(this.s, svb.x0(null, svb.y6, false), svb.x0(null, svb.n6, false)));
                }
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(qo2.f(this.x, svb.x0(null, svb.y6, false), svb.x0(null, svb.n6, false)));
        }
        li2 li2Var = this.c;
        if (li2Var != null) {
            li2Var.invalidate();
        }
    }
}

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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ul6 extends FrameLayout implements e8c {
    public final /* synthetic */ wl6 H;
    public final yj0 a;
    public final SpannableStringBuilder b;
    public final hl2 c;
    public final TextView d;
    public final hl2 e;
    public final TextView f;
    public final dha h;
    public final sl6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ul6(wl6 wl6Var, Context context) {
        super(context);
        this.H = wl6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(xo6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        ax2.t(textView, 1, 15.0f);
        int i = l8c.F6;
        n9c.X(textView, i, null);
        textView.setGravity(xo6.a0 ? 5 : 3);
        textView.setText(xo6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, mgf.r(-2, -2, 16));
        hl2 hl2Var = new hl2(context, z, false, 0 == true ? 1 : 0);
        hl2Var.w = l8c.Z(cn.M(4.0f), l8c.q1(0.15f, l8c.v0(null, i, false)));
        this.c = hl2Var;
        hl2Var.setTypeface(cn.o());
        hl2Var.setPadding(cn.M(5.33f), cn.M(2.0f), cn.M(5.33f), cn.M(2.0f));
        hl2Var.setTextSize(cn.M(12.0f));
        n9c.U(hl2Var, i, null);
        linearLayout.addView(hl2Var, mgf.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, mgf.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        dha dhaVar = new dha(null, context, true);
        this.h = dhaVar;
        dhaVar.setReportChanges(true);
        dhaVar.setDelegate(new ei3(this));
        dhaVar.setProgress(ol6.c() / 100.0f);
        dhaVar.setImportantForAccessibility(2);
        addView(dhaVar, mgf.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = l8c.s6;
        textView2.setTextColor(l8c.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(xo6.M0(2131748510, null));
        frameLayout.addView(textView2, mgf.e(-2, -2, 19));
        hl2 hl2Var2 = new hl2(this, context);
        this.e = hl2Var2;
        hl2Var2.b(0.45f, 240L, m93.h);
        hl2Var2.setGravity(1);
        hl2Var2.setTextSize(cn.M(13.0f));
        n9c.U(hl2Var2, l8c.h6, null);
        frameLayout.addView(hl2Var2, mgf.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        yj0 yj0Var = new yj0();
        this.a = yj0Var;
        yj0Var.a = hl2Var2.getPaint();
        yj0Var.f = cn.M(1.5f);
        yj0Var.setBounds(cn.M(3.0f), cn.M(-20.0f), cn.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(yj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(l8c.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(xo6.M0(2131748509, null));
        frameLayout.addView(textView3, mgf.e(-2, -2, 21));
        addView(frameLayout, mgf.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new sl6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = ol6.c();
        hl2 hl2Var = this.e;
        hl2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            hl2Var.c(xo6.M0(2131748512, null), !xo6.a0, true);
        } else if (c >= 100) {
            hl2Var.c(xo6.M0(2131748511, null), !xo6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            hl2Var.c(cn.K2(xo6.M0(2131748503, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !xo6.a0, true);
        }
        String upperCase = xo6.M0(ol6.f() ? 2131748509 : 2131748510, null).toUpperCase();
        hl2 hl2Var2 = this.c;
        hl2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            hl2Var2.clearAnimation();
            j19.u(hl2Var2.animate().alpha(z ? 1.0f : 0.0f), m93.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rl6
                public final /* synthetic */ ul6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    ul6 ul6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ul6Var.f;
                            int v0 = l8c.v0(null, l8c.s6, false);
                            int v02 = l8c.v0(null, l8c.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ul6Var.s = floatValue;
                            textView.setTextColor(or2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = ul6Var.d;
                            int v03 = l8c.v0(null, l8c.s6, false);
                            int v04 = l8c.v0(null, l8c.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ul6Var.x = floatValue2;
                            textView2.setTextColor(or2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new tl6(this, f2, (byte) 0));
            this.w.setInterpolator(m93.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rl6
                public final /* synthetic */ ul6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    ul6 ul6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ul6Var.f;
                            int v0 = l8c.v0(null, l8c.s6, false);
                            int v02 = l8c.v0(null, l8c.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ul6Var.s = floatValue;
                            textView.setTextColor(or2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = ul6Var.d;
                            int v03 = l8c.v0(null, l8c.s6, false);
                            int v04 = l8c.v0(null, l8c.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ul6Var.x = floatValue2;
                            textView2.setTextColor(or2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new tl6(this, f3, (byte) 1));
            this.y.setInterpolator(m93.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.s6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(112.0f), TLObject.FLAG_30));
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

    @Override // e8c
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(or2.f(this.s, l8c.v0(null, l8c.s6, false), l8c.v0(null, l8c.h6, false)));
                }
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(or2.f(this.x, l8c.v0(null, l8c.s6, false), l8c.v0(null, l8c.h6, false)));
        }
        hl2 hl2Var = this.c;
        if (hl2Var != null) {
            hl2Var.invalidate();
        }
    }
}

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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ol6 extends FrameLayout implements hrd {
    public final /* synthetic */ ql6 H;
    public final vj0 a;
    public final SpannableStringBuilder b;
    public final yk2 c;
    public final TextView d;
    public final yk2 e;
    public final TextView f;
    public final vga h;
    public final ml6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ol6(ql6 ql6Var, Context context) {
        super(context);
        this.H = ql6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(qo6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        sw2.t(textView, 1, 15.0f);
        int i = ord.F6;
        qsd.X(textView, i, null);
        textView.setGravity(qo6.a0 ? 5 : 3);
        textView.setText(qo6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, tzg.r(-2, -2, 16));
        yk2 yk2Var = new yk2(context, z, false, 0 == true ? 1 : 0);
        yk2Var.w = ord.Z(an.M(4.0f), ord.q1(0.15f, ord.v0(null, i, false)));
        this.c = yk2Var;
        yk2Var.setTypeface(an.o());
        yk2Var.setPadding(an.M(5.33f), an.M(2.0f), an.M(5.33f), an.M(2.0f));
        yk2Var.setTextSize(an.M(12.0f));
        qsd.U(yk2Var, i, null);
        linearLayout.addView(yk2Var, tzg.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, tzg.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        vga vgaVar = new vga(null, context, true);
        this.h = vgaVar;
        vgaVar.setReportChanges(true);
        vgaVar.setDelegate(new bl3(this, (byte) 16));
        vgaVar.setProgress(il6.c() / 100.0f);
        vgaVar.setImportantForAccessibility(2);
        addView(vgaVar, tzg.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = ord.s6;
        textView2.setTextColor(ord.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(qo6.M0(2131748513, null));
        frameLayout.addView(textView2, tzg.e(-2, -2, 19));
        yk2 yk2Var2 = new yk2(this, context);
        this.e = yk2Var2;
        yk2Var2.b(0.45f, 240L, d93.h);
        yk2Var2.setGravity(1);
        yk2Var2.setTextSize(an.M(13.0f));
        qsd.U(yk2Var2, ord.h6, null);
        frameLayout.addView(yk2Var2, tzg.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        vj0 vj0Var = new vj0();
        this.a = vj0Var;
        vj0Var.a = yk2Var2.getPaint();
        vj0Var.f = an.M(1.5f);
        vj0Var.setBounds(an.M(3.0f), an.M(-20.0f), an.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(vj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(ord.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(qo6.M0(2131748512, null));
        frameLayout.addView(textView3, tzg.e(-2, -2, 21));
        addView(frameLayout, tzg.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new ml6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = il6.c();
        yk2 yk2Var = this.e;
        yk2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            yk2Var.c(qo6.M0(2131748515, null), !qo6.a0, true);
        } else if (c >= 100) {
            yk2Var.c(qo6.M0(2131748514, null), !qo6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            yk2Var.c(an.L2(qo6.M0(2131748506, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !qo6.a0, true);
        }
        String upperCase = qo6.M0(il6.f() ? 2131748512 : 2131748513, null).toUpperCase();
        yk2 yk2Var2 = this.c;
        yk2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            yk2Var2.clearAnimation();
            g19.u(yk2Var2.animate().alpha(z ? 1.0f : 0.0f), d93.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ll6
                public final /* synthetic */ ol6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    ol6 ol6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ol6Var.f;
                            int v0 = ord.v0(null, ord.s6, false);
                            int v02 = ord.v0(null, ord.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ol6Var.s = floatValue;
                            textView.setTextColor(gr2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = ol6Var.d;
                            int v03 = ord.v0(null, ord.s6, false);
                            int v04 = ord.v0(null, ord.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ol6Var.x = floatValue2;
                            textView2.setTextColor(gr2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new nl6(this, f2, (byte) 0));
            this.w.setInterpolator(d93.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ll6
                public final /* synthetic */ ol6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    ol6 ol6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ol6Var.f;
                            int v0 = ord.v0(null, ord.s6, false);
                            int v02 = ord.v0(null, ord.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ol6Var.s = floatValue;
                            textView.setTextColor(gr2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = ol6Var.d;
                            int v03 = ord.v0(null, ord.s6, false);
                            int v04 = ord.v0(null, ord.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ol6Var.x = floatValue2;
                            textView2.setTextColor(gr2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new nl6(this, f3, (byte) 1));
            this.y.setInterpolator(d93.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.s6));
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

    @Override // hrd
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(gr2.f(this.s, ord.v0(null, ord.s6, false), ord.v0(null, ord.h6, false)));
                }
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(gr2.f(this.x, ord.v0(null, ord.s6, false), ord.v0(null, ord.h6, false)));
        }
        yk2 yk2Var = this.c;
        if (yk2Var != null) {
            yk2Var.invalidate();
        }
    }
}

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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class if6 extends FrameLayout implements tie {
    public final /* synthetic */ kf6 H;
    public final cj0 a;
    public final SpannableStringBuilder b;
    public final li2 c;
    public final TextView d;
    public final li2 e;
    public final TextView f;
    public final a7a h;
    public final gf6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public if6(kf6 kf6Var, Context context) {
        super(context);
        this.H = kf6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(ki6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        du2.t(textView, 1, 15.0f);
        int i = aje.F6;
        cke.X(textView, i, null);
        textView.setGravity(ki6.a0 ? 5 : 3);
        textView.setText(ki6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, nqh.r(-2, -2, 16));
        li2 li2Var = new li2(context, z, false, 0 == true ? 1 : 0);
        li2Var.w = aje.Z(nm.M(4.0f), aje.q1(0.15f, aje.v0(null, i, false)));
        this.c = li2Var;
        li2Var.setTypeface(nm.o());
        li2Var.setPadding(nm.M(5.33f), nm.M(2.0f), nm.M(5.33f), nm.M(2.0f));
        li2Var.setTextSize(nm.M(12.0f));
        cke.U(li2Var, i, null);
        linearLayout.addView(li2Var, nqh.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, nqh.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        a7a a7aVar = new a7a(null, context, true);
        this.h = a7aVar;
        a7aVar.setReportChanges(true);
        a7aVar.setDelegate(new ae3(this, (byte) 18));
        a7aVar.setProgress(crh.c() / 100.0f);
        a7aVar.setImportantForAccessibility(2);
        addView(a7aVar, nqh.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = aje.s6;
        textView2.setTextColor(aje.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(ki6.M0(2131748513, null));
        frameLayout.addView(textView2, nqh.e(-2, -2, 19));
        li2 li2Var2 = new li2(this, context);
        this.e = li2Var2;
        li2Var2.b(0.45f, 240L, h63.h);
        li2Var2.setGravity(1);
        li2Var2.setTextSize(nm.M(13.0f));
        cke.U(li2Var2, aje.h6, null);
        frameLayout.addView(li2Var2, nqh.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        cj0 cj0Var = new cj0();
        this.a = cj0Var;
        cj0Var.a = li2Var2.getPaint();
        cj0Var.f = nm.M(1.5f);
        cj0Var.setBounds(nm.M(3.0f), nm.M(-20.0f), nm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(cj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(aje.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(ki6.M0(2131748512, null));
        frameLayout.addView(textView3, nqh.e(-2, -2, 21));
        addView(frameLayout, nqh.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new gf6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = crh.c();
        li2 li2Var = this.e;
        li2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            li2Var.c(ki6.M0(2131748515, null), !ki6.a0, true);
        } else if (c >= 100) {
            li2Var.c(ki6.M0(2131748514, null), !ki6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            li2Var.c(nm.L2(ki6.M0(2131748506, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !ki6.a0, true);
        }
        String upperCase = ki6.M0(crh.f() ? 2131748512 : 2131748513, null).toUpperCase();
        li2 li2Var2 = this.c;
        li2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            li2Var2.clearAnimation();
            vs8.u(li2Var2.animate().alpha(z ? 1.0f : 0.0f), h63.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ff6
                public final /* synthetic */ if6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    if6 if6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = if6Var.f;
                            int v0 = aje.v0(null, aje.s6, false);
                            int v02 = aje.v0(null, aje.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            if6Var.s = floatValue;
                            textView.setTextColor(ro2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = if6Var.d;
                            int v03 = aje.v0(null, aje.s6, false);
                            int v04 = aje.v0(null, aje.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            if6Var.x = floatValue2;
                            textView2.setTextColor(ro2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new hf6(this, f2, (byte) 0));
            this.w.setInterpolator(h63.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ff6
                public final /* synthetic */ if6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    if6 if6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = if6Var.f;
                            int v0 = aje.v0(null, aje.s6, false);
                            int v02 = aje.v0(null, aje.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            if6Var.s = floatValue;
                            textView.setTextColor(ro2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = if6Var.d;
                            int v03 = aje.v0(null, aje.s6, false);
                            int v04 = aje.v0(null, aje.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            if6Var.x = floatValue2;
                            textView2.setTextColor(ro2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new hf6(this, f3, (byte) 1));
            this.y.setInterpolator(h63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.s6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(112.0f), TLObject.FLAG_30));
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

    @Override // tie
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(ro2.f(this.s, aje.v0(null, aje.s6, false), aje.v0(null, aje.h6, false)));
                }
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(ro2.f(this.x, aje.v0(null, aje.s6, false), aje.v0(null, aje.h6, false)));
        }
        li2 li2Var = this.c;
        if (li2Var != null) {
            li2Var.invalidate();
        }
    }
}

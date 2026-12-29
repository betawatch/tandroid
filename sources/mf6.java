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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mf6 extends FrameLayout implements rle {
    public final /* synthetic */ of6 H;
    public final cj0 a;
    public final SpannableStringBuilder b;
    public final mi2 c;
    public final TextView d;
    public final mi2 e;
    public final TextView f;
    public final w8a h;
    public final kf6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public mf6(of6 of6Var, Context context) {
        super(context);
        this.H = of6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(fj6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        eu2.t(textView, 1, 15.0f);
        int i = yle.F6;
        ane.X(textView, i, null);
        textView.setGravity(fj6.a0 ? 5 : 3);
        textView.setText(fj6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, euh.r(-2, -2, 16));
        mi2 mi2Var = new mi2(context, z, false, 0 == true ? 1 : 0);
        mi2Var.w = yle.Z(nm.M(4.0f), yle.q1(0.15f, yle.v0(null, i, false)));
        this.c = mi2Var;
        mi2Var.setTypeface(nm.o());
        mi2Var.setPadding(nm.M(5.33f), nm.M(2.0f), nm.M(5.33f), nm.M(2.0f));
        mi2Var.setTextSize(nm.M(12.0f));
        ane.U(mi2Var, i, null);
        linearLayout.addView(mi2Var, euh.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, euh.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        w8a w8aVar = new w8a(null, context, true);
        this.h = w8aVar;
        w8aVar.setReportChanges(true);
        w8aVar.setDelegate(new be3(this, (byte) 18));
        w8aVar.setProgress(tuh.c() / 100.0f);
        w8aVar.setImportantForAccessibility(2);
        addView(w8aVar, euh.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = yle.s6;
        textView2.setTextColor(yle.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(fj6.M0(2131748510, null));
        frameLayout.addView(textView2, euh.e(-2, -2, 19));
        mi2 mi2Var2 = new mi2(this, context);
        this.e = mi2Var2;
        mi2Var2.b(0.45f, 240L, i63.h);
        mi2Var2.setGravity(1);
        mi2Var2.setTextSize(nm.M(13.0f));
        ane.U(mi2Var2, yle.h6, null);
        frameLayout.addView(mi2Var2, euh.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        cj0 cj0Var = new cj0();
        this.a = cj0Var;
        cj0Var.a = mi2Var2.getPaint();
        cj0Var.f = nm.M(1.5f);
        cj0Var.setBounds(nm.M(3.0f), nm.M(-20.0f), nm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(cj0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(yle.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(fj6.M0(2131748509, null));
        frameLayout.addView(textView3, euh.e(-2, -2, 21));
        addView(frameLayout, euh.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new kf6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = tuh.c();
        mi2 mi2Var = this.e;
        mi2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            mi2Var.c(fj6.M0(2131748512, null), !fj6.a0, true);
        } else if (c >= 100) {
            mi2Var.c(fj6.M0(2131748511, null), !fj6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            mi2Var.c(nm.L2(fj6.M0(2131748503, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !fj6.a0, true);
        }
        String upperCase = fj6.M0(tuh.f() ? 2131748509 : 2131748510, null).toUpperCase();
        mi2 mi2Var2 = this.c;
        mi2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            mi2Var2.clearAnimation();
            nu8.u(mi2Var2.animate().alpha(z ? 1.0f : 0.0f), i63.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jf6
                public final /* synthetic */ mf6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    mf6 mf6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = mf6Var.f;
                            int v0 = yle.v0(null, yle.s6, false);
                            int v02 = yle.v0(null, yle.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            mf6Var.s = floatValue;
                            textView.setTextColor(so2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = mf6Var.d;
                            int v03 = yle.v0(null, yle.s6, false);
                            int v04 = yle.v0(null, yle.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            mf6Var.x = floatValue2;
                            textView2.setTextColor(so2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new lf6(this, f2, (byte) 0));
            this.w.setInterpolator(i63.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jf6
                public final /* synthetic */ mf6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    mf6 mf6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = mf6Var.f;
                            int v0 = yle.v0(null, yle.s6, false);
                            int v02 = yle.v0(null, yle.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            mf6Var.s = floatValue;
                            textView.setTextColor(so2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = mf6Var.d;
                            int v03 = yle.v0(null, yle.s6, false);
                            int v04 = yle.v0(null, yle.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            mf6Var.x = floatValue2;
                            textView2.setTextColor(so2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new lf6(this, f3, (byte) 1));
            this.y.setInterpolator(i63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.s6));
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

    @Override // rle
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(so2.f(this.s, yle.v0(null, yle.s6, false), yle.v0(null, yle.h6, false)));
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(so2.f(this.x, yle.v0(null, yle.s6, false), yle.v0(null, yle.h6, false)));
        }
        mi2 mi2Var = this.c;
        if (mi2Var != null) {
            mi2Var.invalidate();
        }
    }
}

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ff6 extends FrameLayout implements xxb {
    public final /* synthetic */ hf6 E;
    public final mi0 a;
    public final SpannableStringBuilder b;
    public final bj2 c;
    public final TextView d;
    public final bj2 e;
    public final TextView f;
    public final t7a h;
    public final df6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ff6(hf6 hf6Var, Context context) {
        super(context);
        this.E = hf6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(ii6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        zu2.r(textView, 1, 15.0f);
        int i = eyb.F6;
        gzb.X(textView, i, null);
        textView.setGravity(ii6.a0 ? 5 : 3);
        textView.setText(ii6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, j3f.r(-2, -2, 16));
        bj2 bj2Var = new bj2(context, z, false, 0 == true ? 1 : 0);
        bj2Var.w = eyb.Y(bm.M(4.0f), eyb.p1(0.15f, eyb.v0(null, i, false)));
        this.c = bj2Var;
        bj2Var.setTypeface(bm.o());
        bj2Var.setPadding(bm.M(5.33f), bm.M(2.0f), bm.M(5.33f), bm.M(2.0f));
        bj2Var.setTextSize(bm.M(12.0f));
        gzb.U(bj2Var, i, null);
        linearLayout.addView(bj2Var, j3f.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, j3f.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        t7a t7aVar = new t7a(null, context, true);
        this.h = t7aVar;
        t7aVar.setReportChanges(true);
        t7aVar.setDelegate(new pd3(this, (byte) 18));
        t7aVar.setProgress(ze6.c() / 100.0f);
        t7aVar.setImportantForAccessibility(2);
        addView(t7aVar, j3f.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = eyb.s6;
        textView2.setTextColor(eyb.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(ii6.M0(2131748592, null));
        frameLayout.addView(textView2, j3f.e(-2, -2, 19));
        bj2 bj2Var2 = new bj2(this, context);
        this.e = bj2Var2;
        bj2Var2.b(0.45f, 240L, f73.h);
        bj2Var2.setGravity(1);
        bj2Var2.setTextSize(bm.M(13.0f));
        gzb.U(bj2Var2, eyb.h6, null);
        frameLayout.addView(bj2Var2, j3f.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        mi0 mi0Var = new mi0();
        this.a = mi0Var;
        mi0Var.a = bj2Var2.getPaint();
        mi0Var.f = bm.M(1.5f);
        mi0Var.setBounds(bm.M(3.0f), bm.M(-20.0f), bm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(mi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(eyb.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(ii6.M0(2131748591, null));
        frameLayout.addView(textView3, j3f.e(-2, -2, 21));
        addView(frameLayout, j3f.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new df6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = ze6.c();
        bj2 bj2Var = this.e;
        bj2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            bj2Var.c(ii6.M0(2131748594, null), !ii6.a0, true);
        } else if (c >= 100) {
            bj2Var.c(ii6.M0(2131748593, null), !ii6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            bj2Var.c(bm.J2(ii6.M0(2131748585, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !ii6.a0, true);
        }
        String upperCase = ii6.M0(ze6.f() ? 2131748591 : 2131748592, null).toUpperCase();
        bj2 bj2Var2 = this.c;
        bj2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            bj2Var2.clearAnimation();
            dt8.u(bj2Var2.animate().alpha(z ? 1.0f : 0.0f), f73.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: cf6
                public final /* synthetic */ ff6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    ff6 ff6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ff6Var.f;
                            int v0 = eyb.v0(null, eyb.s6, false);
                            int v02 = eyb.v0(null, eyb.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ff6Var.s = floatValue;
                            textView.setTextColor(hp2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = ff6Var.d;
                            int v03 = eyb.v0(null, eyb.s6, false);
                            int v04 = eyb.v0(null, eyb.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ff6Var.x = floatValue2;
                            textView2.setTextColor(hp2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new ef6(this, f2, (byte) 0));
            this.w.setInterpolator(f73.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: cf6
                public final /* synthetic */ ff6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    ff6 ff6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = ff6Var.f;
                            int v0 = eyb.v0(null, eyb.s6, false);
                            int v02 = eyb.v0(null, eyb.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ff6Var.s = floatValue;
                            textView.setTextColor(hp2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = ff6Var.d;
                            int v03 = eyb.v0(null, eyb.s6, false);
                            int v04 = eyb.v0(null, eyb.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            ff6Var.x = floatValue2;
                            textView2.setTextColor(hp2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new ef6(this, f3, (byte) 1));
            this.y.setInterpolator(f73.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.s6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(112.0f), TLObject.FLAG_30));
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

    @Override // xxb
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(hp2.f(this.s, eyb.v0(null, eyb.s6, false), eyb.v0(null, eyb.h6, false)));
                }
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(hp2.f(this.x, eyb.v0(null, eyb.s6, false), eyb.v0(null, eyb.h6, false)));
        }
        bj2 bj2Var = this.c;
        if (bj2Var != null) {
            bj2Var.invalidate();
        }
    }
}

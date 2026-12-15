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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cf6 extends FrameLayout implements oxb {
    public final /* synthetic */ ef6 E;
    public final mi0 a;
    public final SpannableStringBuilder b;
    public final bj2 c;
    public final TextView d;
    public final bj2 e;
    public final TextView f;
    public final p7a h;
    public final af6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cf6(ef6 ef6Var, Context context) {
        super(context);
        this.E = ef6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(fi6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        zu2.r(textView, 1, 15.0f);
        int i = vxb.F6;
        xyb.X(textView, i, null);
        textView.setGravity(fi6.a0 ? 5 : 3);
        textView.setText(fi6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, x2f.r(-2, -2, 16));
        bj2 bj2Var = new bj2(context, z, false, 0 == true ? 1 : 0);
        bj2Var.w = vxb.Y(bm.M(4.0f), vxb.p1(0.15f, vxb.v0(null, i, false)));
        this.c = bj2Var;
        bj2Var.setTypeface(bm.o());
        bj2Var.setPadding(bm.M(5.33f), bm.M(2.0f), bm.M(5.33f), bm.M(2.0f));
        bj2Var.setTextSize(bm.M(12.0f));
        xyb.U(bj2Var, i, null);
        linearLayout.addView(bj2Var, x2f.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, x2f.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        p7a p7aVar = new p7a(null, context, true);
        this.h = p7aVar;
        p7aVar.setReportChanges(true);
        p7aVar.setDelegate(new pd3(this, (byte) 18));
        p7aVar.setProgress(we6.c() / 100.0f);
        p7aVar.setImportantForAccessibility(2);
        addView(p7aVar, x2f.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = vxb.s6;
        textView2.setTextColor(vxb.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(fi6.M0(2131748592, null));
        frameLayout.addView(textView2, x2f.e(-2, -2, 19));
        bj2 bj2Var2 = new bj2(this, context);
        this.e = bj2Var2;
        bj2Var2.b(0.45f, 240L, f73.h);
        bj2Var2.setGravity(1);
        bj2Var2.setTextSize(bm.M(13.0f));
        xyb.U(bj2Var2, vxb.h6, null);
        frameLayout.addView(bj2Var2, x2f.e(-2, -2, 17));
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
        textView3.setTextColor(vxb.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(fi6.M0(2131748591, null));
        frameLayout.addView(textView3, x2f.e(-2, -2, 21));
        addView(frameLayout, x2f.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new af6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = we6.c();
        bj2 bj2Var = this.e;
        bj2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            bj2Var.c(fi6.M0(2131748594, null), !fi6.a0, true);
        } else if (c >= 100) {
            bj2Var.c(fi6.M0(2131748593, null), !fi6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            bj2Var.c(bm.J2(fi6.M0(2131748585, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !fi6.a0, true);
        }
        String upperCase = fi6.M0(we6.f() ? 2131748591 : 2131748592, null).toUpperCase();
        bj2 bj2Var2 = this.c;
        bj2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            bj2Var2.clearAnimation();
            zs8.u(bj2Var2.animate().alpha(z ? 1.0f : 0.0f), f73.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ze6
                public final /* synthetic */ cf6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    cf6 cf6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = cf6Var.f;
                            int v0 = vxb.v0(null, vxb.s6, false);
                            int v02 = vxb.v0(null, vxb.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            cf6Var.s = floatValue;
                            textView.setTextColor(hp2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = cf6Var.d;
                            int v03 = vxb.v0(null, vxb.s6, false);
                            int v04 = vxb.v0(null, vxb.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            cf6Var.x = floatValue2;
                            textView2.setTextColor(hp2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new bf6(this, f2, (byte) 0));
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ze6
                public final /* synthetic */ cf6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    cf6 cf6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = cf6Var.f;
                            int v0 = vxb.v0(null, vxb.s6, false);
                            int v02 = vxb.v0(null, vxb.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            cf6Var.s = floatValue;
                            textView.setTextColor(hp2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = cf6Var.d;
                            int v03 = vxb.v0(null, vxb.s6, false);
                            int v04 = vxb.v0(null, vxb.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            cf6Var.x = floatValue2;
                            textView2.setTextColor(hp2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new bf6(this, f3, (byte) 1));
            this.y.setInterpolator(f73.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.s6));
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

    @Override // oxb
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(hp2.f(this.s, vxb.v0(null, vxb.s6, false), vxb.v0(null, vxb.h6, false)));
                }
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(hp2.f(this.x, vxb.v0(null, vxb.s6, false), vxb.v0(null, vxb.h6, false)));
        }
        bj2 bj2Var = this.c;
        if (bj2Var != null) {
            bj2Var.invalidate();
        }
    }
}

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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nc6 extends FrameLayout implements ptb {
    public final /* synthetic */ pc6 E;
    public final bi0 a;
    public final SpannableStringBuilder b;
    public final hi2 c;
    public final TextView d;
    public final hi2 e;
    public final TextView f;
    public final f4a h;
    public final lc6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public nc6(pc6 pc6Var, Context context) {
        super(context);
        this.E = pc6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(qf6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        zt2.s(textView, 1, 15.0f);
        int i = wtb.L6;
        uub.X(textView, i, null);
        textView.setGravity(qf6.a0 ? 5 : 3);
        textView.setText(qf6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, sye.r(-2, -2, 16));
        hi2 hi2Var = new hi2(context, z, false, 0 == true ? 1 : 0);
        hi2Var.w = wtb.b0(pl.M(4.0f), wtb.p1(0.15f, wtb.w0(null, i, false)));
        this.c = hi2Var;
        hi2Var.setTypeface(pl.o());
        hi2Var.setPadding(pl.M(5.33f), pl.M(2.0f), pl.M(5.33f), pl.M(2.0f));
        hi2Var.setTextSize(pl.M(12.0f));
        uub.U(hi2Var, i, null);
        linearLayout.addView(hi2Var, sye.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, sye.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        f4a f4aVar = new f4a(null, context, true);
        this.h = f4aVar;
        f4aVar.setReportChanges(true);
        f4aVar.setDelegate(new oz3(this, (byte) 15));
        f4aVar.setProgress(hc6.c() / 100.0f);
        f4aVar.setImportantForAccessibility(2);
        addView(f4aVar, sye.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = wtb.y6;
        textView2.setTextColor(wtb.w0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(qf6.M0(2131748617, null));
        frameLayout.addView(textView2, sye.e(-2, -2, 19));
        hi2 hi2Var2 = new hi2(this, context);
        this.e = hi2Var2;
        hi2Var2.b(0.45f, 240L, k63.h);
        hi2Var2.setGravity(1);
        hi2Var2.setTextSize(pl.M(13.0f));
        uub.U(hi2Var2, wtb.n6, null);
        frameLayout.addView(hi2Var2, sye.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        bi0 bi0Var = new bi0();
        this.a = bi0Var;
        bi0Var.a = hi2Var2.getPaint();
        bi0Var.f = pl.M(1.5f);
        bi0Var.setBounds(pl.M(3.0f), pl.M(-20.0f), pl.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(bi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(wtb.w0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(qf6.M0(2131748616, null));
        frameLayout.addView(textView3, sye.e(-2, -2, 21));
        addView(frameLayout, sye.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new lc6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = hc6.c();
        hi2 hi2Var = this.e;
        hi2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            hi2Var.c(qf6.M0(2131748619, null), !qf6.a0, true);
        } else if (c >= 100) {
            hi2Var.c(qf6.M0(2131748618, null), !qf6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            hi2Var.c(pl.I2(qf6.M0(2131748610, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !qf6.a0, true);
        }
        String upperCase = qf6.M0(hc6.f() ? 2131748616 : 2131748617, null).toUpperCase();
        hi2 hi2Var2 = this.c;
        hi2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            hi2Var2.clearAnimation();
            op8.t(hi2Var2.animate().alpha(z ? 1.0f : 0.0f), k63.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kc6
                public final /* synthetic */ nc6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    nc6 nc6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = nc6Var.f;
                            int w0 = wtb.w0(null, wtb.y6, false);
                            int w02 = wtb.w0(null, wtb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            nc6Var.s = floatValue;
                            textView.setTextColor(mo2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = nc6Var.d;
                            int w03 = wtb.w0(null, wtb.y6, false);
                            int w04 = wtb.w0(null, wtb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            nc6Var.x = floatValue2;
                            textView2.setTextColor(mo2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.w.addListener(new mc6(this, f2, (byte) 0));
            this.w.setInterpolator(k63.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kc6
                public final /* synthetic */ nc6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    nc6 nc6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = nc6Var.f;
                            int w0 = wtb.w0(null, wtb.y6, false);
                            int w02 = wtb.w0(null, wtb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            nc6Var.s = floatValue;
                            textView.setTextColor(mo2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = nc6Var.d;
                            int w03 = wtb.w0(null, wtb.y6, false);
                            int w04 = wtb.w0(null, wtb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            nc6Var.x = floatValue2;
                            textView2.setTextColor(mo2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.y.addListener(new mc6(this, f3, (byte) 1));
            this.y.setInterpolator(k63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.y6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(112.0f), TLObject.FLAG_30));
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
                    textView.setTextColor(mo2.f(this.s, wtb.w0(null, wtb.y6, false), wtb.w0(null, wtb.n6, false)));
                }
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(mo2.f(this.x, wtb.w0(null, wtb.y6, false), wtb.w0(null, wtb.n6, false)));
        }
        hi2 hi2Var = this.c;
        if (hi2Var != null) {
            hi2Var.invalidate();
        }
    }
}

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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lk6 extends FrameLayout implements c6c {
    public final /* synthetic */ nk6 H;
    public final yi0 a;
    public final SpannableStringBuilder b;
    public final ek2 c;
    public final TextView d;
    public final ek2 e;
    public final TextView f;
    public final nfa h;
    public final jk6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lk6(nk6 nk6Var, Context context) {
        super(context);
        this.H = nk6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(on6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        xv2.t(textView, 1, 15.0f);
        int i = j6c.F6;
        m7c.X(textView, i, null);
        textView.setGravity(on6.a0 ? 5 : 3);
        textView.setText(on6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, zdf.r(-2, -2, 16));
        ek2 ek2Var = new ek2(context, z, false, 0 == true ? 1 : 0);
        ek2Var.w = j6c.Y(cm.M(4.0f), j6c.p1(0.15f, j6c.v0(null, i, false)));
        this.c = ek2Var;
        ek2Var.setTypeface(cm.o());
        ek2Var.setPadding(cm.M(5.33f), cm.M(2.0f), cm.M(5.33f), cm.M(2.0f));
        ek2Var.setTextSize(cm.M(12.0f));
        m7c.U(ek2Var, i, null);
        linearLayout.addView(ek2Var, zdf.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, zdf.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        nfa nfaVar = new nfa(null, context, true);
        this.h = nfaVar;
        nfaVar.setReportChanges(true);
        nfaVar.setDelegate(new ah3(this));
        nfaVar.setProgress(fk6.c() / 100.0f);
        nfaVar.setImportantForAccessibility(2);
        addView(nfaVar, zdf.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = j6c.s6;
        textView2.setTextColor(j6c.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(on6.M0(2131748556, null));
        frameLayout.addView(textView2, zdf.e(-2, -2, 19));
        ek2 ek2Var2 = new ek2(this, context);
        this.e = ek2Var2;
        ek2Var2.b(0.45f, 240L, i83.h);
        ek2Var2.setGravity(1);
        ek2Var2.setTextSize(cm.M(13.0f));
        m7c.U(ek2Var2, j6c.h6, null);
        frameLayout.addView(ek2Var2, zdf.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        yi0 yi0Var = new yi0();
        this.a = yi0Var;
        yi0Var.a = ek2Var2.getPaint();
        yi0Var.f = cm.M(1.5f);
        yi0Var.setBounds(cm.M(3.0f), cm.M(-20.0f), cm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(yi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(j6c.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(on6.M0(2131748555, null));
        frameLayout.addView(textView3, zdf.e(-2, -2, 21));
        addView(frameLayout, zdf.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new jk6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = fk6.c();
        ek2 ek2Var = this.e;
        ek2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            ek2Var.c(on6.M0(2131748558, null), !on6.a0, true);
        } else if (c >= 100) {
            ek2Var.c(on6.M0(2131748557, null), !on6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            ek2Var.c(cm.J2(on6.M0(2131748549, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !on6.a0, true);
        }
        String upperCase = on6.M0(fk6.f() ? 2131748555 : 2131748556, null).toUpperCase();
        ek2 ek2Var2 = this.c;
        ek2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            ek2Var2.clearAnimation();
            wz8.u(ek2Var2.animate().alpha(z ? 1.0f : 0.0f), i83.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ik6
                public final /* synthetic */ lk6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    lk6 lk6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = lk6Var.f;
                            int v0 = j6c.v0(null, j6c.s6, false);
                            int v02 = j6c.v0(null, j6c.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            lk6Var.s = floatValue;
                            textView.setTextColor(lq2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = lk6Var.d;
                            int v03 = j6c.v0(null, j6c.s6, false);
                            int v04 = j6c.v0(null, j6c.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            lk6Var.x = floatValue2;
                            textView2.setTextColor(lq2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new kk6(this, f2, (byte) 0));
            this.w.setInterpolator(i83.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ik6
                public final /* synthetic */ lk6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    lk6 lk6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = lk6Var.f;
                            int v0 = j6c.v0(null, j6c.s6, false);
                            int v02 = j6c.v0(null, j6c.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            lk6Var.s = floatValue;
                            textView.setTextColor(lq2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = lk6Var.d;
                            int v03 = j6c.v0(null, j6c.s6, false);
                            int v04 = j6c.v0(null, j6c.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            lk6Var.x = floatValue2;
                            textView2.setTextColor(lq2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new kk6(this, f3, (byte) 1));
            this.y.setInterpolator(i83.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.s6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(112.0f), TLObject.FLAG_30));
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

    @Override // c6c
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(lq2.f(this.s, j6c.v0(null, j6c.s6, false), j6c.v0(null, j6c.h6, false)));
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(lq2.f(this.x, j6c.v0(null, j6c.s6, false), j6c.v0(null, j6c.h6, false)));
        }
        ek2 ek2Var = this.c;
        if (ek2Var != null) {
            ek2Var.invalidate();
        }
    }
}

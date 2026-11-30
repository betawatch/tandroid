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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r96 extends FrameLayout implements hqb {
    public final /* synthetic */ t96 E;
    public final dh0 a;
    public final SpannableStringBuilder b;
    public final zg2 c;
    public final TextView d;
    public final zg2 e;
    public final TextView f;
    public final f1a h;
    public final p96 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public r96(t96 t96Var, Context context) {
        super(context);
        this.E = t96Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(sc6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        ks2.t(textView, 1, 15.0f);
        int i = pqb.L6;
        nrb.X(textView, i, null);
        textView.setGravity(sc6.a0 ? 5 : 3);
        textView.setText(sc6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, que.r(-2, -2, 16));
        zg2 zg2Var = new zg2(context, z, false, 0 == true ? 1 : 0);
        zg2Var.w = pqb.b0(gl.M(4.0f), pqb.p1(0.15f, pqb.w0(null, i, false)));
        this.c = zg2Var;
        zg2Var.setTypeface(gl.o());
        zg2Var.setPadding(gl.M(5.33f), gl.M(2.0f), gl.M(5.33f), gl.M(2.0f));
        zg2Var.setTextSize(gl.M(12.0f));
        nrb.U(zg2Var, i, null);
        linearLayout.addView(zg2Var, que.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, que.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        f1a f1aVar = new f1a(null, context, true);
        this.h = f1aVar;
        f1aVar.setReportChanges(true);
        f1aVar.setDelegate(new e44(this, (byte) 11));
        f1aVar.setProgress(l96.c() / 100.0f);
        f1aVar.setImportantForAccessibility(2);
        addView(f1aVar, que.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = pqb.y6;
        textView2.setTextColor(pqb.w0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(sc6.M0(2131748620, null));
        frameLayout.addView(textView2, que.e(-2, -2, 19));
        zg2 zg2Var2 = new zg2(this, context);
        this.e = zg2Var2;
        zg2Var2.b(0.45f, 240L, t43.h);
        zg2Var2.setGravity(1);
        zg2Var2.setTextSize(gl.M(13.0f));
        nrb.U(zg2Var2, pqb.n6, null);
        frameLayout.addView(zg2Var2, que.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        dh0 dh0Var = new dh0();
        this.a = dh0Var;
        dh0Var.a = zg2Var2.getPaint();
        dh0Var.f = gl.M(1.5f);
        dh0Var.setBounds(gl.M(3.0f), gl.M(-20.0f), gl.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(dh0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(pqb.w0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(sc6.M0(2131748619, null));
        frameLayout.addView(textView3, que.e(-2, -2, 21));
        addView(frameLayout, que.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new p96(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = l96.c();
        zg2 zg2Var = this.e;
        zg2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            zg2Var.c(sc6.M0(2131748622, null), !sc6.a0, true);
        } else if (c >= 100) {
            zg2Var.c(sc6.M0(2131748621, null), !sc6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            zg2Var.c(gl.H2(sc6.M0(2131748613, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !sc6.a0, true);
        }
        String upperCase = sc6.M0(l96.f() ? 2131748619 : 2131748620, null).toUpperCase();
        zg2 zg2Var2 = this.c;
        zg2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            zg2Var2.clearAnimation();
            km8.t(zg2Var2.animate().alpha(z ? 1.0f : 0.0f), t43.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: o96
                public final /* synthetic */ r96 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    r96 r96Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = r96Var.f;
                            int w0 = pqb.w0(null, pqb.y6, false);
                            int w02 = pqb.w0(null, pqb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            r96Var.s = floatValue;
                            textView.setTextColor(en2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = r96Var.d;
                            int w03 = pqb.w0(null, pqb.y6, false);
                            int w04 = pqb.w0(null, pqb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            r96Var.x = floatValue2;
                            textView2.setTextColor(en2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.w.addListener(new q96(this, f2, (byte) 0));
            this.w.setInterpolator(t43.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: o96
                public final /* synthetic */ r96 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    r96 r96Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = r96Var.f;
                            int w0 = pqb.w0(null, pqb.y6, false);
                            int w02 = pqb.w0(null, pqb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            r96Var.s = floatValue;
                            textView.setTextColor(en2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = r96Var.d;
                            int w03 = pqb.w0(null, pqb.y6, false);
                            int w04 = pqb.w0(null, pqb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            r96Var.x = floatValue2;
                            textView2.setTextColor(en2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.y.addListener(new q96(this, f3, (byte) 1));
            this.y.setInterpolator(t43.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.y6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(112.0f), TLObject.FLAG_30));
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

    @Override // hqb
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(en2.f(this.s, pqb.w0(null, pqb.y6, false), pqb.w0(null, pqb.n6, false)));
                }
            } catch (Exception e) {
                yc4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(en2.f(this.x, pqb.w0(null, pqb.y6, false), pqb.w0(null, pqb.n6, false)));
        }
        zg2 zg2Var = this.c;
        if (zg2Var != null) {
            zg2Var.invalidate();
        }
    }
}

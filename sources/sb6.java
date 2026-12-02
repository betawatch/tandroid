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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sb6 extends FrameLayout implements xsb {
    public final /* synthetic */ ub6 E;
    public final nh0 a;
    public final SpannableStringBuilder b;
    public final th2 c;
    public final TextView d;
    public final th2 e;
    public final TextView f;
    public final p3a h;
    public final qb6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public sb6(ub6 ub6Var, Context context) {
        super(context);
        this.E = ub6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(ue6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        et2.s(textView, 1, 15.0f);
        int i = etb.L6;
        cub.X(textView, i, null);
        textView.setGravity(ue6.a0 ? 5 : 3);
        textView.setText(ue6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, vxe.r(-2, -2, 16));
        th2 th2Var = new th2(context, z, false, 0 == true ? 1 : 0);
        th2Var.w = etb.b0(gl.M(4.0f), etb.p1(0.15f, etb.w0(null, i, false)));
        this.c = th2Var;
        th2Var.setTypeface(gl.o());
        th2Var.setPadding(gl.M(5.33f), gl.M(2.0f), gl.M(5.33f), gl.M(2.0f));
        th2Var.setTextSize(gl.M(12.0f));
        cub.U(th2Var, i, null);
        linearLayout.addView(th2Var, vxe.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, vxe.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        p3a p3aVar = new p3a(null, context, true);
        this.h = p3aVar;
        p3aVar.setReportChanges(true);
        p3aVar.setDelegate(new sq3(this));
        p3aVar.setProgress(mb6.c() / 100.0f);
        p3aVar.setImportantForAccessibility(2);
        addView(p3aVar, vxe.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = etb.y6;
        textView2.setTextColor(etb.w0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(ue6.M0(2131748617, null));
        frameLayout.addView(textView2, vxe.e(-2, -2, 19));
        th2 th2Var2 = new th2(this, context);
        this.e = th2Var2;
        th2Var2.b(0.45f, 240L, q53.h);
        th2Var2.setGravity(1);
        th2Var2.setTextSize(gl.M(13.0f));
        cub.U(th2Var2, etb.n6, null);
        frameLayout.addView(th2Var2, vxe.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        nh0 nh0Var = new nh0();
        this.a = nh0Var;
        nh0Var.a = th2Var2.getPaint();
        nh0Var.f = gl.M(1.5f);
        nh0Var.setBounds(gl.M(3.0f), gl.M(-20.0f), gl.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(nh0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(etb.w0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(ue6.M0(2131748616, null));
        frameLayout.addView(textView3, vxe.e(-2, -2, 21));
        addView(frameLayout, vxe.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new qb6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = mb6.c();
        th2 th2Var = this.e;
        th2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            th2Var.c(ue6.M0(2131748619, null), !ue6.a0, true);
        } else if (c >= 100) {
            th2Var.c(ue6.M0(2131748618, null), !ue6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            th2Var.c(gl.H2(ue6.M0(2131748610, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !ue6.a0, true);
        }
        String upperCase = ue6.M0(mb6.f() ? 2131748616 : 2131748617, null).toUpperCase();
        th2 th2Var2 = this.c;
        th2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            th2Var2.clearAnimation();
            zo8.t(th2Var2.animate().alpha(z ? 1.0f : 0.0f), q53.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pb6
                public final /* synthetic */ sb6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    sb6 sb6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = sb6Var.f;
                            int w0 = etb.w0(null, etb.y6, false);
                            int w02 = etb.w0(null, etb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            sb6Var.s = floatValue;
                            textView.setTextColor(yn2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = sb6Var.d;
                            int w03 = etb.w0(null, etb.y6, false);
                            int w04 = etb.w0(null, etb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            sb6Var.x = floatValue2;
                            textView2.setTextColor(yn2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.w.addListener(new rb6(this, f2, (byte) 0));
            this.w.setInterpolator(q53.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pb6
                public final /* synthetic */ sb6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    sb6 sb6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = sb6Var.f;
                            int w0 = etb.w0(null, etb.y6, false);
                            int w02 = etb.w0(null, etb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            sb6Var.s = floatValue;
                            textView.setTextColor(yn2.f(floatValue, w0, w02));
                            break;
                        default:
                            TextView textView2 = sb6Var.d;
                            int w03 = etb.w0(null, etb.y6, false);
                            int w04 = etb.w0(null, etb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            sb6Var.x = floatValue2;
                            textView2.setTextColor(yn2.f(floatValue2, w03, w04));
                            break;
                    }
                }
            });
            this.y.addListener(new rb6(this, f3, (byte) 1));
            this.y.setInterpolator(q53.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.y6));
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

    @Override // xsb
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(yn2.f(this.s, etb.w0(null, etb.y6, false), etb.w0(null, etb.n6, false)));
                }
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(yn2.f(this.x, etb.w0(null, etb.y6, false), etb.w0(null, etb.n6, false)));
        }
        th2 th2Var = this.c;
        if (th2Var != null) {
            th2Var.invalidate();
        }
    }
}

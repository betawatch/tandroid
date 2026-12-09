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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class he6 extends FrameLayout implements fwb {
    public final /* synthetic */ je6 E;
    public final li0 a;
    public final SpannableStringBuilder b;
    public final pi2 c;
    public final TextView d;
    public final pi2 e;
    public final TextView f;
    public final r6a h;
    public final fe6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public he6(je6 je6Var, Context context) {
        super(context);
        this.E = je6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(kh6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        lu2.s(textView, 1, 15.0f);
        int i = nwb.L6;
        lxb.X(textView, i, null);
        textView.setGravity(kh6.a0 ? 5 : 3);
        textView.setText(kh6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, k1f.r(-2, -2, 16));
        pi2 pi2Var = new pi2(context, z, false, 0 == true ? 1 : 0);
        pi2Var.w = nwb.b0(bm.M(4.0f), nwb.r1(0.15f, nwb.x0(null, i, false)));
        this.c = pi2Var;
        pi2Var.setTypeface(bm.o());
        pi2Var.setPadding(bm.M(5.33f), bm.M(2.0f), bm.M(5.33f), bm.M(2.0f));
        pi2Var.setTextSize(bm.M(12.0f));
        lxb.U(pi2Var, i, null);
        linearLayout.addView(pi2Var, k1f.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, k1f.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        r6a r6aVar = new r6a(null, context, true);
        this.h = r6aVar;
        r6aVar.setReportChanges(true);
        r6aVar.setDelegate(new tm4(this, (byte) 11));
        r6aVar.setProgress(be6.c() / 100.0f);
        r6aVar.setImportantForAccessibility(2);
        addView(r6aVar, k1f.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = nwb.y6;
        textView2.setTextColor(nwb.x0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(kh6.M0(2131748609, null));
        frameLayout.addView(textView2, k1f.e(-2, -2, 19));
        pi2 pi2Var2 = new pi2(this, context);
        this.e = pi2Var2;
        pi2Var2.b(0.45f, 240L, t63.h);
        pi2Var2.setGravity(1);
        pi2Var2.setTextSize(bm.M(13.0f));
        lxb.U(pi2Var2, nwb.n6, null);
        frameLayout.addView(pi2Var2, k1f.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        li0 li0Var = new li0();
        this.a = li0Var;
        li0Var.a = pi2Var2.getPaint();
        li0Var.f = bm.M(1.5f);
        li0Var.setBounds(bm.M(3.0f), bm.M(-20.0f), bm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(li0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(nwb.x0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(kh6.M0(2131748608, null));
        frameLayout.addView(textView3, k1f.e(-2, -2, 21));
        addView(frameLayout, k1f.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new fe6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = be6.c();
        pi2 pi2Var = this.e;
        pi2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            pi2Var.c(kh6.M0(2131748611, null), !kh6.a0, true);
        } else if (c >= 100) {
            pi2Var.c(kh6.M0(2131748610, null), !kh6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            pi2Var.c(bm.J2(kh6.M0(2131748602, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !kh6.a0, true);
        }
        String upperCase = kh6.M0(be6.f() ? 2131748608 : 2131748609, null).toUpperCase();
        pi2 pi2Var2 = this.c;
        pi2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            pi2Var2.clearAnimation();
            js8.t(pi2Var2.animate().alpha(z ? 1.0f : 0.0f), t63.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ee6
                public final /* synthetic */ he6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    he6 he6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = he6Var.f;
                            int x0 = nwb.x0(null, nwb.y6, false);
                            int x02 = nwb.x0(null, nwb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            he6Var.s = floatValue;
                            textView.setTextColor(vo2.f(floatValue, x0, x02));
                            break;
                        default:
                            TextView textView2 = he6Var.d;
                            int x03 = nwb.x0(null, nwb.y6, false);
                            int x04 = nwb.x0(null, nwb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            he6Var.x = floatValue2;
                            textView2.setTextColor(vo2.f(floatValue2, x03, x04));
                            break;
                    }
                }
            });
            this.w.addListener(new ge6(this, f2, (byte) 0));
            this.w.setInterpolator(t63.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ee6
                public final /* synthetic */ he6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    he6 he6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = he6Var.f;
                            int x0 = nwb.x0(null, nwb.y6, false);
                            int x02 = nwb.x0(null, nwb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            he6Var.s = floatValue;
                            textView.setTextColor(vo2.f(floatValue, x0, x02));
                            break;
                        default:
                            TextView textView2 = he6Var.d;
                            int x03 = nwb.x0(null, nwb.y6, false);
                            int x04 = nwb.x0(null, nwb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            he6Var.x = floatValue2;
                            textView2.setTextColor(vo2.f(floatValue2, x03, x04));
                            break;
                    }
                }
            });
            this.y.addListener(new ge6(this, f3, (byte) 1));
            this.y.setInterpolator(t63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.y6));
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

    @Override // fwb
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(vo2.f(this.s, nwb.x0(null, nwb.y6, false), nwb.x0(null, nwb.n6, false)));
                }
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(vo2.f(this.x, nwb.x0(null, nwb.y6, false), nwb.x0(null, nwb.n6, false)));
        }
        pi2 pi2Var = this.c;
        if (pi2Var != null) {
            pi2Var.invalidate();
        }
    }
}

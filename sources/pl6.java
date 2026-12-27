// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pl6 extends FrameLayout {
    public final /* synthetic */ ql6 H;
    public final ImageView a;
    public final LinearLayout b;
    public final ac c;
    public final ip d;
    public final ImageView e;
    public final Switch f;
    public final wk2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl6(ql6 ql6Var, Context context) {
        super(context);
        this.H = ql6Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i = ord.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView, i, null, mode);
        imageView.setVisibility(8);
        addView(imageView, tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        ac acVar = new ac(context, (byte) 23);
        this.c = acVar;
        acVar.setLines(1);
        acVar.setSingleLine(true);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        acVar.setTextSize(1, 16.0f);
        int i2 = ord.A6;
        qsd.X(acVar, i2, null);
        acVar.setGravity(qo6.a0 ? 5 : 3);
        acVar.setImportantForAccessibility(2);
        ip ipVar = new ip(context, false, true, true);
        this.d = ipVar;
        ipVar.b(0.35f, 200L, d93.h);
        ipVar.setTypeface(an.o());
        ipVar.setTextSize(an.M(14.0f));
        qsd.U(ipVar, i2, null);
        ipVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        qsd.s(imageView2, i2, null, mode);
        imageView2.setImageResource(R.drawable.arrow_more);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(qo6.a0 ? 5 : 3);
        if (qo6.a0) {
            linearLayout.addView(imageView2, tzg.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(ipVar, tzg.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(acVar, tzg.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(acVar, tzg.p(-2, -2, 1.0f, 16));
            linearLayout.addView(ipVar, tzg.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, tzg.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        addView(linearLayout, tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i3 = ord.G6;
        int i4 = ord.H6;
        int i5 = ord.X5;
        r3.d(i3, i4, i5, i5);
        r3.setImportantForAccessibility(2);
        addView(r3, tzg.d(37, 50.0f, (qo6.a0 ? 3 : 5) | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        wk2 wk2Var = new wk2(21, null, context);
        this.h = wk2Var;
        wk2Var.b(ord.b7, ord.d7, ord.e7);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(true, false);
        wk2Var.setDrawBackgroundAsArc(10);
        wk2Var.setVisibility(8);
        wk2Var.setImportantForAccessibility(2);
        boolean z = qo6.a0;
        addView(wk2Var, tzg.d(21, 21.0f, (z ? 5 : 3) | 16, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
        setFocusable(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if ((r3 & org.telegram.tgnet.TLObject.FLAG_14) > 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0031, code lost:
    
        r0 = r0 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x002f, code lost:
    
        if ((r3 & 4) > 0) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(int i) {
        boolean p = this.H.getUserConfig().p();
        int bitCount = Integer.bitCount(i);
        if (p) {
            if ((i & TLObject.FLAG_12) > 0) {
                bitCount--;
            }
            if ((i & TLObject.FLAG_13) > 0) {
                bitCount--;
            }
        } else {
            if ((i & 16) > 0) {
                bitCount--;
            }
            if ((i & 8) > 0) {
                bitCount--;
            }
        }
        if (!pxa.e() && (i & 256) > 0) {
            bitCount--;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (pxa.o() < 1) {
                boolean z = a41.a;
            }
            return (xqd.c() || (i & 65536) <= 0) ? bitCount : bitCount - 1;
        }
        if ((262144 & i) > 0) {
            bitCount--;
        }
        if (xqd.c()) {
            return bitCount;
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.s != z) {
            this.s = z;
            wk2 wk2Var = this.h;
            Switch r1 = this.f;
            LinearLayout linearLayout = this.b;
            ImageView imageView = this.a;
            if (z2) {
                imageView.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                linearLayout.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                r1.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                g19.t(wk2Var.animate(), z ? 0.5f : 1.0f, 220L);
            } else {
                imageView.setAlpha(z ? 0.5f : 1.0f);
                linearLayout.setAlpha(z ? 0.5f : 1.0f);
                r1.setAlpha(z ? 0.5f : 1.0f);
                wk2Var.setAlpha(z ? 0.5f : 1.0f);
            }
            setEnabled(!z);
        }
    }

    public final void c(kl6 kl6Var, boolean z) {
        int d = il6.d(true);
        int i = kl6Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !qo6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean z = qo6.a0;
        boolean z2 = this.r;
        ac acVar = this.c;
        if (z) {
            if (z2) {
                float M = an.M(75.0f);
                canvas.drawRect(M - an.M(0.66f), (getMeasuredHeight() - an.M(20.0f)) / 2.0f, M, (an.M(20.0f) + getMeasuredHeight()) / 2.0f, ord.h0);
            }
            if (this.n) {
                canvas.drawLine((getMeasuredWidth() - an.M(64.0f)) + (acVar.getTranslationX() < 0.0f ? an.M(-32.0f) : 0), getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, ord.h0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - an.M(75.0f);
            canvas.drawRect(measuredWidth - an.M(0.66f), (getMeasuredHeight() - an.M(20.0f)) / 2.0f, measuredWidth, (an.M(20.0f) + getMeasuredHeight()) / 2.0f, ord.h0);
        }
        if (this.n) {
            canvas.drawLine(acVar.getTranslationX() + an.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        wk2 wk2Var = this.h;
        accessibilityNodeInfo.setClassName(wk2Var.getVisibility() == 0 ? "android.widget.CheckBox" : "android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (wk2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(wk2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(qo6.a0("Of", null, 2131747394, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }
}

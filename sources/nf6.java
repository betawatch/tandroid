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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nf6 extends FrameLayout {
    public final /* synthetic */ of6 H;
    public final ImageView a;
    public final LinearLayout b;
    public final yb c;
    public final vo d;
    public final ImageView e;
    public final Switch f;
    public final ki2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf6(of6 of6Var, Context context) {
        super(context);
        this.H = of6Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i = yle.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i, null, mode);
        imageView.setVisibility(8);
        addView(imageView, euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        yb ybVar = new yb(context, (byte) 27);
        this.c = ybVar;
        ybVar.setLines(1);
        ybVar.setSingleLine(true);
        ybVar.setEllipsize(TextUtils.TruncateAt.END);
        ybVar.setTextSize(1, 16.0f);
        int i2 = yle.A6;
        ane.X(ybVar, i2, null);
        ybVar.setGravity(fj6.a0 ? 5 : 3);
        ybVar.setImportantForAccessibility(2);
        vo voVar = new vo(context, false, true, true);
        this.d = voVar;
        voVar.b(0.35f, 200L, i63.h);
        voVar.setTypeface(nm.o());
        voVar.setTextSize(nm.M(14.0f));
        ane.U(voVar, i2, null);
        voVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        ane.s(imageView2, i2, null, mode);
        imageView2.setImageResource(R.drawable.arrow_more);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(fj6.a0 ? 5 : 3);
        if (fj6.a0) {
            linearLayout.addView(imageView2, euh.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(voVar, euh.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(ybVar, euh.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(ybVar, euh.p(-2, -2, 1.0f, 16));
            linearLayout.addView(voVar, euh.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, euh.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        addView(linearLayout, euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i3 = yle.G6;
        int i4 = yle.H6;
        int i5 = yle.X5;
        r3.d(i3, i4, i5, i5);
        r3.setImportantForAccessibility(2);
        addView(r3, euh.d(37, 50.0f, (fj6.a0 ? 3 : 5) | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        ki2 ki2Var = new ki2(21, null, context);
        this.h = ki2Var;
        ki2Var.b(yle.b7, yle.d7, yle.e7);
        ki2Var.setDrawUnchecked(true);
        ki2Var.a(true, false);
        ki2Var.setDrawBackgroundAsArc(10);
        ki2Var.setVisibility(8);
        ki2Var.setImportantForAccessibility(2);
        boolean z = fj6.a0;
        addView(ki2Var, euh.d(21, 21.0f, (z ? 5 : 3) | 16, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
        if (!apa.e() && (i & 256) > 0) {
            bitCount--;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (apa.o() < 1) {
                boolean z = z21.a;
            }
            return (hle.c() || (i & 65536) <= 0) ? bitCount : bitCount - 1;
        }
        if ((262144 & i) > 0) {
            bitCount--;
        }
        if (hle.c()) {
            return bitCount;
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.s != z) {
            this.s = z;
            ki2 ki2Var = this.h;
            Switch r1 = this.f;
            LinearLayout linearLayout = this.b;
            ImageView imageView = this.a;
            if (z2) {
                imageView.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                linearLayout.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                r1.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                nu8.t(ki2Var.animate(), z ? 0.5f : 1.0f, 220L);
            } else {
                imageView.setAlpha(z ? 0.5f : 1.0f);
                linearLayout.setAlpha(z ? 0.5f : 1.0f);
                r1.setAlpha(z ? 0.5f : 1.0f);
                ki2Var.setAlpha(z ? 0.5f : 1.0f);
            }
            setEnabled(!z);
        }
    }

    public final void c(if6 if6Var, boolean z) {
        int d = tuh.d(true);
        int i = if6Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !fj6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean z = fj6.a0;
        boolean z2 = this.r;
        yb ybVar = this.c;
        if (z) {
            if (z2) {
                float M = nm.M(75.0f);
                canvas.drawRect(M - nm.M(0.66f), (getMeasuredHeight() - nm.M(20.0f)) / 2.0f, M, (nm.M(20.0f) + getMeasuredHeight()) / 2.0f, yle.h0);
            }
            if (this.n) {
                canvas.drawLine((getMeasuredWidth() - nm.M(64.0f)) + (ybVar.getTranslationX() < 0.0f ? nm.M(-32.0f) : 0), getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, yle.h0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - nm.M(75.0f);
            canvas.drawRect(measuredWidth - nm.M(0.66f), (getMeasuredHeight() - nm.M(20.0f)) / 2.0f, measuredWidth, (nm.M(20.0f) + getMeasuredHeight()) / 2.0f, yle.h0);
        }
        if (this.n) {
            canvas.drawLine(ybVar.getTranslationX() + nm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ki2 ki2Var = this.h;
        accessibilityNodeInfo.setClassName(ki2Var.getVisibility() == 0 ? "android.widget.CheckBox" : "android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (ki2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(ki2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(fj6.a0("Of", null, 2131747361, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }
}

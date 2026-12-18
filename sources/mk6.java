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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mk6 extends FrameLayout {
    public final /* synthetic */ nk6 H;
    public final ImageView a;
    public final LinearLayout b;
    public final ac c;
    public final ko d;
    public final ImageView e;
    public final Switch f;
    public final ck2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk6(nk6 nk6Var, Context context) {
        super(context);
        this.H = nk6Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i = j6c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i, null, mode);
        imageView.setVisibility(8);
        addView(imageView, zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        ac acVar = new ac(context, (byte) 23);
        this.c = acVar;
        acVar.setLines(1);
        acVar.setSingleLine(true);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        acVar.setTextSize(1, 16.0f);
        int i2 = j6c.A6;
        m7c.X(acVar, i2, null);
        acVar.setGravity(on6.a0 ? 5 : 3);
        acVar.setImportantForAccessibility(2);
        ko koVar = new ko(context, false, true, true);
        this.d = koVar;
        koVar.b(0.35f, 200L, i83.h);
        koVar.setTypeface(cm.o());
        koVar.setTextSize(cm.M(14.0f));
        m7c.U(koVar, i2, null);
        koVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        m7c.s(imageView2, i2, null, mode);
        imageView2.setImageResource(R.drawable.arrow_more);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(on6.a0 ? 5 : 3);
        if (on6.a0) {
            linearLayout.addView(imageView2, zdf.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(koVar, zdf.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(acVar, zdf.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(acVar, zdf.p(-2, -2, 1.0f, 16));
            linearLayout.addView(koVar, zdf.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, zdf.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        addView(linearLayout, zdf.d(-1, -2.0f, (on6.a0 ? 5 : 3) | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i3 = j6c.G6;
        int i4 = j6c.H6;
        int i5 = j6c.X5;
        r3.d(i3, i4, i5, i5);
        r3.setImportantForAccessibility(2);
        addView(r3, zdf.d(37, 50.0f, (on6.a0 ? 3 : 5) | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        ck2 ck2Var = new ck2(21, null, context);
        this.h = ck2Var;
        ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(true, false);
        ck2Var.setDrawBackgroundAsArc(10);
        ck2Var.setVisibility(8);
        ck2Var.setImportantForAccessibility(2);
        boolean z = on6.a0;
        addView(ck2Var, zdf.d(21, 21.0f, (z ? 5 : 3) | 16, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
        if (!hwa.e() && (i & 256) > 0) {
            bitCount--;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (hwa.o() < 1) {
                boolean z = g31.a;
            }
            return (r5c.c() || (i & 65536) <= 0) ? bitCount : bitCount - 1;
        }
        if ((262144 & i) > 0) {
            bitCount--;
        }
        if (r5c.c()) {
            return bitCount;
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.s != z) {
            this.s = z;
            ck2 ck2Var = this.h;
            Switch r1 = this.f;
            LinearLayout linearLayout = this.b;
            ImageView imageView = this.a;
            if (z2) {
                imageView.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                linearLayout.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                r1.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                wz8.t(ck2Var.animate(), z ? 0.5f : 1.0f, 220L);
            } else {
                imageView.setAlpha(z ? 0.5f : 1.0f);
                linearLayout.setAlpha(z ? 0.5f : 1.0f);
                r1.setAlpha(z ? 0.5f : 1.0f);
                ck2Var.setAlpha(z ? 0.5f : 1.0f);
            }
            setEnabled(!z);
        }
    }

    public final void c(hk6 hk6Var, boolean z) {
        int d = fk6.d(true);
        int i = hk6Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !on6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean z = on6.a0;
        boolean z2 = this.r;
        ac acVar = this.c;
        if (z) {
            if (z2) {
                float M = cm.M(75.0f);
                canvas.drawRect(M - cm.M(0.66f), (getMeasuredHeight() - cm.M(20.0f)) / 2.0f, M, (cm.M(20.0f) + getMeasuredHeight()) / 2.0f, j6c.h0);
            }
            if (this.n) {
                canvas.drawLine((getMeasuredWidth() - cm.M(64.0f)) + (acVar.getTranslationX() < 0.0f ? cm.M(-32.0f) : 0), getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, j6c.h0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - cm.M(75.0f);
            canvas.drawRect(measuredWidth - cm.M(0.66f), (getMeasuredHeight() - cm.M(20.0f)) / 2.0f, measuredWidth, (cm.M(20.0f) + getMeasuredHeight()) / 2.0f, j6c.h0);
        }
        if (this.n) {
            canvas.drawLine(acVar.getTranslationX() + cm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ck2 ck2Var = this.h;
        accessibilityNodeInfo.setClassName(ck2Var.getVisibility() == 0 ? "android.widget.CheckBox" : "android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (ck2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(ck2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(on6.a0("Of", null, 2131747435, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
    }
}

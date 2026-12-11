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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class he6 extends FrameLayout {
    public final /* synthetic */ ie6 E;
    public final ImageView a;
    public final LinearLayout b;
    public final zb c;
    public final io d;
    public final ImageView e;
    public final Switch f;
    public final mi2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he6(ie6 ie6Var, Context context) {
        super(context);
        this.E = ie6Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i = jwb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i, null, mode);
        imageView.setVisibility(8);
        addView(imageView, b1f.d(24, 24.0f, (jh6.a0 ? 5 : 3) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        zb zbVar = new zb(context, (byte) 23);
        this.c = zbVar;
        zbVar.setLines(1);
        zbVar.setSingleLine(true);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        zbVar.setTextSize(1, 16.0f);
        int i2 = jwb.G6;
        hxb.X(zbVar, i2, null);
        zbVar.setGravity(jh6.a0 ? 5 : 3);
        zbVar.setImportantForAccessibility(2);
        io ioVar = new io(context, false, true, true);
        this.d = ioVar;
        ioVar.b(0.35f, 200L, r63.h);
        ioVar.setTypeface(am.o());
        ioVar.setTextSize(am.M(14.0f));
        hxb.U(ioVar, i2, null);
        ioVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        hxb.s(imageView2, i2, null, mode);
        imageView2.setImageResource(R.drawable.arrow_more);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(jh6.a0 ? 5 : 3);
        if (jh6.a0) {
            linearLayout.addView(imageView2, b1f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(ioVar, b1f.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(zbVar, b1f.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(zbVar, b1f.p(-2, -2, 1.0f, 16));
            linearLayout.addView(ioVar, b1f.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, b1f.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        addView(linearLayout, b1f.d(-1, -2.0f, (jh6.a0 ? 5 : 3) | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i3 = jwb.M6;
        int i4 = jwb.N6;
        int i5 = jwb.d6;
        r3.d(i3, i4, i5, i5);
        r3.setImportantForAccessibility(2);
        addView(r3, b1f.d(37, 50.0f, (jh6.a0 ? 3 : 5) | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        mi2 mi2Var = new mi2(21, null, context);
        this.h = mi2Var;
        mi2Var.b(jwb.h7, jwb.j7, jwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(true, false);
        mi2Var.setDrawBackgroundAsArc(10);
        mi2Var.setVisibility(8);
        mi2Var.setImportantForAccessibility(2);
        boolean z = jh6.a0;
        addView(mi2Var, b1f.d(21, 21.0f, (z ? 5 : 3) | 16, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
        boolean p = this.E.getUserConfig().p();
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
        if (!uma.e() && (i & 256) > 0) {
            bitCount--;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (uma.o() < 1) {
                boolean z = o21.a;
            }
            return (rvb.c() || (i & 65536) <= 0) ? bitCount : bitCount - 1;
        }
        if ((262144 & i) > 0) {
            bitCount--;
        }
        if (rvb.c()) {
            return bitCount;
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.s != z) {
            this.s = z;
            mi2 mi2Var = this.h;
            Switch r1 = this.f;
            LinearLayout linearLayout = this.b;
            ImageView imageView = this.a;
            if (z2) {
                imageView.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                linearLayout.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                r1.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                zr8.s(mi2Var.animate(), z ? 0.5f : 1.0f, 220L);
            } else {
                imageView.setAlpha(z ? 0.5f : 1.0f);
                linearLayout.setAlpha(z ? 0.5f : 1.0f);
                r1.setAlpha(z ? 0.5f : 1.0f);
                mi2Var.setAlpha(z ? 0.5f : 1.0f);
            }
            setEnabled(!z);
        }
    }

    public final void c(ce6 ce6Var, boolean z) {
        int d = ae6.d(true);
        int i = ce6Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !jh6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean z = jh6.a0;
        boolean z2 = this.r;
        zb zbVar = this.c;
        if (z) {
            if (z2) {
                float M = am.M(75.0f);
                canvas.drawRect(M - am.M(0.66f), (getMeasuredHeight() - am.M(20.0f)) / 2.0f, M, (am.M(20.0f) + getMeasuredHeight()) / 2.0f, jwb.j0);
            }
            if (this.n) {
                canvas.drawLine((getMeasuredWidth() - am.M(64.0f)) + (zbVar.getTranslationX() < 0.0f ? am.M(-32.0f) : 0), getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, jwb.j0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - am.M(75.0f);
            canvas.drawRect(measuredWidth - am.M(0.66f), (getMeasuredHeight() - am.M(20.0f)) / 2.0f, measuredWidth, (am.M(20.0f) + getMeasuredHeight()) / 2.0f, jwb.j0);
        }
        if (this.n) {
            canvas.drawLine(zbVar.getTranslationX() + am.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mi2 mi2Var = this.h;
        accessibilityNodeInfo.setClassName(mi2Var.getVisibility() == 0 ? "android.widget.CheckBox" : "android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (mi2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(mi2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(jh6.a0("Of", null, 2131747487, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
    }
}

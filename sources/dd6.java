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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dd6 extends FrameLayout {
    public final /* synthetic */ ed6 E;
    public final ImageView a;
    public final LinearLayout b;
    public final zb c;
    public final ao d;
    public final ImageView e;
    public final Switch f;
    public final ii2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd6(ed6 ed6Var, Context context) {
        super(context);
        this.E = ed6Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i = svb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView, i, null, mode);
        imageView.setVisibility(8);
        addView(imageView, n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        zb zbVar = new zb(context, (byte) 23);
        this.c = zbVar;
        zbVar.setLines(1);
        zbVar.setSingleLine(true);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        zbVar.setTextSize(1, 16.0f);
        int i2 = svb.G6;
        qwb.X(zbVar, i2, null);
        zbVar.setGravity(fg6.a0 ? 5 : 3);
        zbVar.setImportantForAccessibility(2);
        ao aoVar = new ao(context, false, true, true);
        this.d = aoVar;
        aoVar.b(0.35f, 200L, n63.h);
        aoVar.setTypeface(ul.o());
        aoVar.setTextSize(ul.M(14.0f));
        qwb.U(aoVar, i2, null);
        aoVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        qwb.s(imageView2, i2, null, mode);
        imageView2.setImageResource(R.drawable.arrow_more);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(fg6.a0 ? 5 : 3);
        if (fg6.a0) {
            linearLayout.addView(imageView2, n0f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(aoVar, n0f.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(zbVar, n0f.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(zbVar, n0f.p(-2, -2, 1.0f, 16));
            linearLayout.addView(aoVar, n0f.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, n0f.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        addView(linearLayout, n0f.d(-1, -2.0f, (fg6.a0 ? 5 : 3) | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i3 = svb.M6;
        int i4 = svb.N6;
        int i5 = svb.d6;
        r3.d(i3, i4, i5, i5);
        r3.setImportantForAccessibility(2);
        addView(r3, n0f.d(37, 50.0f, (fg6.a0 ? 3 : 5) | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        ii2 ii2Var = new ii2(21, null, context);
        this.h = ii2Var;
        ii2Var.b(svb.h7, svb.j7, svb.k7);
        ii2Var.setDrawUnchecked(true);
        ii2Var.a(true, false);
        ii2Var.setDrawBackgroundAsArc(10);
        ii2Var.setVisibility(8);
        ii2Var.setImportantForAccessibility(2);
        boolean z = fg6.a0;
        addView(ii2Var, n0f.d(21, 21.0f, (z ? 5 : 3) | 16, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
        if (!fma.e() && (i & 256) > 0) {
            bitCount--;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (fma.o() < 1) {
                boolean z = j21.a;
            }
            return (avb.c() || (i & 65536) <= 0) ? bitCount : bitCount - 1;
        }
        if ((262144 & i) > 0) {
            bitCount--;
        }
        if (avb.c()) {
            return bitCount;
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.s != z) {
            this.s = z;
            ii2 ii2Var = this.h;
            Switch r1 = this.f;
            LinearLayout linearLayout = this.b;
            ImageView imageView = this.a;
            if (z2) {
                imageView.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                linearLayout.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                r1.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                er8.s(ii2Var.animate(), z ? 0.5f : 1.0f, 220L);
            } else {
                imageView.setAlpha(z ? 0.5f : 1.0f);
                linearLayout.setAlpha(z ? 0.5f : 1.0f);
                r1.setAlpha(z ? 0.5f : 1.0f);
                ii2Var.setAlpha(z ? 0.5f : 1.0f);
            }
            setEnabled(!z);
        }
    }

    public final void c(yc6 yc6Var, boolean z) {
        int d = wc6.d(true);
        int i = yc6Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !fg6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean z = fg6.a0;
        boolean z2 = this.r;
        zb zbVar = this.c;
        if (z) {
            if (z2) {
                float M = ul.M(75.0f);
                canvas.drawRect(M - ul.M(0.66f), (getMeasuredHeight() - ul.M(20.0f)) / 2.0f, M, (ul.M(20.0f) + getMeasuredHeight()) / 2.0f, svb.j0);
            }
            if (this.n) {
                canvas.drawLine((getMeasuredWidth() - ul.M(64.0f)) + (zbVar.getTranslationX() < 0.0f ? ul.M(-32.0f) : 0), getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, svb.j0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - ul.M(75.0f);
            canvas.drawRect(measuredWidth - ul.M(0.66f), (getMeasuredHeight() - ul.M(20.0f)) / 2.0f, measuredWidth, (ul.M(20.0f) + getMeasuredHeight()) / 2.0f, svb.j0);
        }
        if (this.n) {
            canvas.drawLine(zbVar.getTranslationX() + ul.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ii2 ii2Var = this.h;
        accessibilityNodeInfo.setClassName(ii2Var.getVisibility() == 0 ? "android.widget.CheckBox" : "android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (ii2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(ii2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(fg6.a0("Of", null, 2131747504, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
    }
}

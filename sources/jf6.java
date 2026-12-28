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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jf6 extends FrameLayout {
    public final /* synthetic */ kf6 H;
    public final ImageView a;
    public final LinearLayout b;
    public final yb c;
    public final vo d;
    public final ImageView e;
    public final Switch f;
    public final ji2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf6(kf6 kf6Var, Context context) {
        super(context);
        this.H = kf6Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i = aje.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView, i, null, mode);
        imageView.setVisibility(8);
        addView(imageView, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        yb ybVar = new yb(context, (byte) 27);
        this.c = ybVar;
        ybVar.setLines(1);
        ybVar.setSingleLine(true);
        ybVar.setEllipsize(TextUtils.TruncateAt.END);
        ybVar.setTextSize(1, 16.0f);
        int i2 = aje.A6;
        cke.X(ybVar, i2, null);
        ybVar.setGravity(ki6.a0 ? 5 : 3);
        ybVar.setImportantForAccessibility(2);
        vo voVar = new vo(context, false, true, true);
        this.d = voVar;
        voVar.b(0.35f, 200L, h63.h);
        voVar.setTypeface(nm.o());
        voVar.setTextSize(nm.M(14.0f));
        cke.U(voVar, i2, null);
        voVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        cke.s(imageView2, i2, null, mode);
        imageView2.setImageResource(R.drawable.arrow_more);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(ki6.a0 ? 5 : 3);
        if (ki6.a0) {
            linearLayout.addView(imageView2, nqh.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(voVar, nqh.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(ybVar, nqh.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(ybVar, nqh.p(-2, -2, 1.0f, 16));
            linearLayout.addView(voVar, nqh.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, nqh.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        addView(linearLayout, nqh.d(-1, -2.0f, (ki6.a0 ? 5 : 3) | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i3 = aje.G6;
        int i4 = aje.H6;
        int i5 = aje.X5;
        r3.d(i3, i4, i5, i5);
        r3.setImportantForAccessibility(2);
        addView(r3, nqh.d(37, 50.0f, (ki6.a0 ? 3 : 5) | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        ji2 ji2Var = new ji2(21, null, context);
        this.h = ji2Var;
        ji2Var.b(aje.b7, aje.d7, aje.e7);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(true, false);
        ji2Var.setDrawBackgroundAsArc(10);
        ji2Var.setVisibility(8);
        ji2Var.setImportantForAccessibility(2);
        boolean z = ki6.a0;
        addView(ji2Var, nqh.d(21, 21.0f, (z ? 5 : 3) | 16, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
        if (!fna.e() && (i & 256) > 0) {
            bitCount--;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (fna.o() < 1) {
                boolean z = y21.a;
            }
            return (jie.c() || (i & 65536) <= 0) ? bitCount : bitCount - 1;
        }
        if ((262144 & i) > 0) {
            bitCount--;
        }
        if (jie.c()) {
            return bitCount;
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.s != z) {
            this.s = z;
            ji2 ji2Var = this.h;
            Switch r1 = this.f;
            LinearLayout linearLayout = this.b;
            ImageView imageView = this.a;
            if (z2) {
                imageView.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                linearLayout.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                r1.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                vs8.t(ji2Var.animate(), z ? 0.5f : 1.0f, 220L);
            } else {
                imageView.setAlpha(z ? 0.5f : 1.0f);
                linearLayout.setAlpha(z ? 0.5f : 1.0f);
                r1.setAlpha(z ? 0.5f : 1.0f);
                ji2Var.setAlpha(z ? 0.5f : 1.0f);
            }
            setEnabled(!z);
        }
    }

    public final void c(ef6 ef6Var, boolean z) {
        int d = crh.d(true);
        int i = ef6Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !ki6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean z = ki6.a0;
        boolean z2 = this.r;
        yb ybVar = this.c;
        if (z) {
            if (z2) {
                float M = nm.M(75.0f);
                canvas.drawRect(M - nm.M(0.66f), (getMeasuredHeight() - nm.M(20.0f)) / 2.0f, M, (nm.M(20.0f) + getMeasuredHeight()) / 2.0f, aje.h0);
            }
            if (this.n) {
                canvas.drawLine((getMeasuredWidth() - nm.M(64.0f)) + (ybVar.getTranslationX() < 0.0f ? nm.M(-32.0f) : 0), getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, aje.h0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - nm.M(75.0f);
            canvas.drawRect(measuredWidth - nm.M(0.66f), (getMeasuredHeight() - nm.M(20.0f)) / 2.0f, measuredWidth, (nm.M(20.0f) + getMeasuredHeight()) / 2.0f, aje.h0);
        }
        if (this.n) {
            canvas.drawLine(ybVar.getTranslationX() + nm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ji2 ji2Var = this.h;
        accessibilityNodeInfo.setClassName(ji2Var.getVisibility() == 0 ? "android.widget.CheckBox" : "android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (ji2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(ji2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(ki6.a0("Of", null, 2131747394, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }
}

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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uf6 extends FrameLayout {
    public final /* synthetic */ vf6 E;
    public final ImageView a;
    public final LinearLayout b;
    public final ac c;
    public final jo d;
    public final ImageView e;
    public final Switch f;
    public final yi2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf6(vf6 vf6Var, Context context) {
        super(context);
        this.E = vf6Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i = p0c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i, null, mode);
        imageView.setVisibility(8);
        addView(imageView, n6f.d(24, 24.0f, (wi6.a0 ? 5 : 3) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        ac acVar = new ac(context, (byte) 23);
        this.c = acVar;
        acVar.setLines(1);
        acVar.setSingleLine(true);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        acVar.setTextSize(1, 16.0f);
        int i2 = p0c.A6;
        r1c.X(acVar, i2, null);
        acVar.setGravity(wi6.a0 ? 5 : 3);
        acVar.setImportantForAccessibility(2);
        jo joVar = new jo(context, false, true, true);
        this.d = joVar;
        joVar.b(0.35f, 200L, a73.h);
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(14.0f));
        r1c.U(joVar, i2, null);
        joVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        r1c.s(imageView2, i2, null, mode);
        imageView2.setImageResource(R.drawable.arrow_more);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(wi6.a0 ? 5 : 3);
        if (wi6.a0) {
            linearLayout.addView(imageView2, n6f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(joVar, n6f.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(acVar, n6f.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(acVar, n6f.p(-2, -2, 1.0f, 16));
            linearLayout.addView(joVar, n6f.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, n6f.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        addView(linearLayout, n6f.d(-1, -2.0f, (wi6.a0 ? 5 : 3) | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i3 = p0c.G6;
        int i4 = p0c.H6;
        int i5 = p0c.X5;
        r3.d(i3, i4, i5, i5);
        r3.setImportantForAccessibility(2);
        addView(r3, n6f.d(37, 50.0f, (wi6.a0 ? 3 : 5) | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        yi2 yi2Var = new yi2(21, null, context);
        this.h = yi2Var;
        yi2Var.b(p0c.b7, p0c.d7, p0c.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(true, false);
        yi2Var.setDrawBackgroundAsArc(10);
        yi2Var.setVisibility(8);
        yi2Var.setImportantForAccessibility(2);
        boolean z = wi6.a0;
        addView(yi2Var, n6f.d(21, 21.0f, (z ? 5 : 3) | 16, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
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
        if (!hqa.e() && (i & 256) > 0) {
            bitCount--;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (hqa.o() < 1) {
                boolean z = l21.a;
            }
            return (wzb.c() || (i & 65536) <= 0) ? bitCount : bitCount - 1;
        }
        if ((262144 & i) > 0) {
            bitCount--;
        }
        if (wzb.c()) {
            return bitCount;
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.s != z) {
            this.s = z;
            yi2 yi2Var = this.h;
            Switch r1 = this.f;
            LinearLayout linearLayout = this.b;
            ImageView imageView = this.a;
            if (z2) {
                imageView.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                linearLayout.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                r1.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                vu8.t(yi2Var.animate(), z ? 0.5f : 1.0f, 220L);
            } else {
                imageView.setAlpha(z ? 0.5f : 1.0f);
                linearLayout.setAlpha(z ? 0.5f : 1.0f);
                r1.setAlpha(z ? 0.5f : 1.0f);
                yi2Var.setAlpha(z ? 0.5f : 1.0f);
            }
            setEnabled(!z);
        }
    }

    public final void c(pf6 pf6Var, boolean z) {
        int d = nf6.d(true);
        int i = pf6Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !wi6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean z = wi6.a0;
        boolean z2 = this.r;
        ac acVar = this.c;
        if (z) {
            if (z2) {
                float M = bm.M(75.0f);
                canvas.drawRect(M - bm.M(0.66f), (getMeasuredHeight() - bm.M(20.0f)) / 2.0f, M, (bm.M(20.0f) + getMeasuredHeight()) / 2.0f, p0c.h0);
            }
            if (this.n) {
                canvas.drawLine((getMeasuredWidth() - bm.M(64.0f)) + (acVar.getTranslationX() < 0.0f ? bm.M(-32.0f) : 0), getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, p0c.h0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - bm.M(75.0f);
            canvas.drawRect(measuredWidth - bm.M(0.66f), (getMeasuredHeight() - bm.M(20.0f)) / 2.0f, measuredWidth, (bm.M(20.0f) + getMeasuredHeight()) / 2.0f, p0c.h0);
        }
        if (this.n) {
            canvas.drawLine(acVar.getTranslationX() + bm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, p0c.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yi2 yi2Var = this.h;
        accessibilityNodeInfo.setClassName(yi2Var.getVisibility() == 0 ? "android.widget.CheckBox" : "android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (yi2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(yi2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(wi6.a0("Of", null, 2131747422, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }
}

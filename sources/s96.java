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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s96 extends FrameLayout {
    public final /* synthetic */ t96 E;
    public final ImageView a;
    public final LinearLayout b;
    public final wb c;
    public final hn d;
    public final ImageView e;
    public final Switch f;
    public final xg2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s96(t96 t96Var, Context context) {
        super(context);
        this.E = t96Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i = pqb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i, null, mode);
        imageView.setVisibility(8);
        addView(imageView, que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        wb wbVar = new wb(context, (byte) 23);
        this.c = wbVar;
        wbVar.setLines(1);
        wbVar.setSingleLine(true);
        wbVar.setEllipsize(TextUtils.TruncateAt.END);
        wbVar.setTextSize(1, 16.0f);
        int i2 = pqb.G6;
        nrb.X(wbVar, i2, null);
        wbVar.setGravity(sc6.a0 ? 5 : 3);
        wbVar.setImportantForAccessibility(2);
        hn hnVar = new hn(context, false, true, true);
        this.d = hnVar;
        hnVar.b(0.35f, 200L, t43.h);
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(14.0f));
        nrb.U(hnVar, i2, null);
        hnVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        nrb.s(imageView2, i2, null, mode);
        imageView2.setImageResource(R.drawable.arrow_more);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(sc6.a0 ? 5 : 3);
        if (sc6.a0) {
            linearLayout.addView(imageView2, que.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(hnVar, que.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(wbVar, que.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(wbVar, que.p(-2, -2, 1.0f, 16));
            linearLayout.addView(hnVar, que.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, que.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        addView(linearLayout, que.d(-1, -2.0f, (sc6.a0 ? 5 : 3) | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i3 = pqb.M6;
        int i4 = pqb.N6;
        int i5 = pqb.d6;
        r3.d(i3, i4, i5, i5);
        r3.setImportantForAccessibility(2);
        addView(r3, que.d(37, 50.0f, (sc6.a0 ? 3 : 5) | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        xg2 xg2Var = new xg2(21, null, context);
        this.h = xg2Var;
        xg2Var.b(pqb.h7, pqb.j7, pqb.k7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(true, false);
        xg2Var.setDrawBackgroundAsArc(10);
        xg2Var.setVisibility(8);
        xg2Var.setImportantForAccessibility(2);
        boolean z = sc6.a0;
        addView(xg2Var, que.d(21, 21.0f, (z ? 5 : 3) | 16, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
        setFocusable(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if ((r4 & org.telegram.tgnet.TLObject.FLAG_14) > 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0031, code lost:
    
        r0 = r0 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x002f, code lost:
    
        if ((r4 & 4) > 0) goto L21;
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
        if (kha.o() < 1 && (i & 256) > 0) {
            bitCount--;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (kha.o() < 1) {
                boolean z = g11.a;
            }
            return (xpb.c() || (i & 65536) <= 0) ? bitCount : bitCount - 1;
        }
        if ((262144 & i) > 0) {
            bitCount--;
        }
        if (xpb.c()) {
            return bitCount;
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.s != z) {
            this.s = z;
            xg2 xg2Var = this.h;
            Switch r1 = this.f;
            LinearLayout linearLayout = this.b;
            ImageView imageView = this.a;
            if (z2) {
                imageView.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                linearLayout.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                r1.animate().alpha(z ? 0.5f : 1.0f).setDuration(220L).start();
                km8.s(xg2Var.animate(), z ? 0.5f : 1.0f, 220L);
            } else {
                imageView.setAlpha(z ? 0.5f : 1.0f);
                linearLayout.setAlpha(z ? 0.5f : 1.0f);
                r1.setAlpha(z ? 0.5f : 1.0f);
                xg2Var.setAlpha(z ? 0.5f : 1.0f);
            }
            setEnabled(!z);
        }
    }

    public final void c(n96 n96Var, boolean z) {
        int d = l96.d(true);
        int i = n96Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !sc6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        boolean z = sc6.a0;
        boolean z2 = this.r;
        wb wbVar = this.c;
        if (z) {
            if (z2) {
                float M = gl.M(75.0f);
                canvas.drawRect(M - gl.M(0.66f), (getMeasuredHeight() - gl.M(20.0f)) / 2.0f, M, (gl.M(20.0f) + getMeasuredHeight()) / 2.0f, pqb.j0);
            }
            if (this.n) {
                canvas.drawLine((getMeasuredWidth() - gl.M(64.0f)) + (wbVar.getTranslationX() < 0.0f ? gl.M(-32.0f) : 0), getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, pqb.j0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - gl.M(75.0f);
            canvas.drawRect(measuredWidth - gl.M(0.66f), (getMeasuredHeight() - gl.M(20.0f)) / 2.0f, measuredWidth, (gl.M(20.0f) + getMeasuredHeight()) / 2.0f, pqb.j0);
        }
        if (this.n) {
            canvas.drawLine(wbVar.getTranslationX() + gl.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, pqb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xg2 xg2Var = this.h;
        accessibilityNodeInfo.setClassName(xg2Var.getVisibility() == 0 ? "android.widget.CheckBox" : "android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (xg2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(xg2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(sc6.a0("Of", null, 2131747548, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }
}

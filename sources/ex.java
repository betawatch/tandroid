// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ex extends View implements bhe, mx {
    public kx a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final kp5 e;
    public final my f;

    public ex(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.e = kp5Var;
        this.f = myVar;
    }

    @Override // mx
    public int getBoundLeft() {
        kx kxVar = this.a;
        if (kxVar == null) {
            return -1;
        }
        return vs8.i(this.e, 18.0f, kxVar.m() + kxVar.s);
    }

    @Override // mx
    public int getBoundRight() {
        kx kxVar = this.a;
        if (kxVar == null) {
            return -1;
        }
        return vs8.D(this.e, 18.0f, kxVar.n() + kxVar.s);
    }

    @Override // mx
    public int getLastLineBoundRight() {
        kx kxVar = this.a;
        if (kxVar == null) {
            return -1;
        }
        return vs8.D(this.e, 18.0f, kxVar.o() + kxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vs8.a(this);
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        kx kxVar = this.a;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.a;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.a;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b == null || this.a == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.c, this.d);
        l.s(this.e, canvas, this, 0);
        this.a.d(canvas, this);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        kx kxVar = this.a;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754848, l.g(this.e, this.f, kxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ex exVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        kp5 kp5Var = this.e;
        kp5Var.getClass();
        this.c = nm.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                kp5Var.getClass();
                i3 = nm.M(8.0f);
                kp5Var.getClass();
                this.d = nm.M(16.0f);
            } else {
                kp5Var.getClass();
                this.d = nm.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            kp5 kp5Var2 = this.e;
            int i4 = vs8.i(kp5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            my myVar = this.f;
            exVar = this;
            kx n = l.n(kp5Var2, exVar, null, richText, i4, 0, pageblocktitle2, (myVar == null || !myVar.K) ? Layout.Alignment.ALIGN_NORMAL : t8b.a(), 0, this.f);
            exVar.a = n;
            if (n != null) {
                kp5Var.getClass();
                i3 += exVar.a.d.getHeight() + nm.M(16.0f);
                kx kxVar = exVar.a;
                kxVar.s = exVar.c;
                kxVar.w = exVar.d;
            }
        } else {
            exVar = this;
            i3 = 1;
        }
        exVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.e, this.f, motionEvent, this, this.a, this.c, this.d) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockTitle pageblocktitle) {
        this.b = pageblocktitle;
        requestLayout();
    }
}

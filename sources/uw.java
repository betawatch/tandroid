// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uw extends View implements j4c, cx {
    public ax a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final bu5 e;
    public final dy f;

    public uw(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.e = bu5Var;
        this.f = dyVar;
    }

    @Override // cx
    public int getBoundLeft() {
        ax axVar = this.a;
        if (axVar == null) {
            return -1;
        }
        return wz8.h(this.e, 18.0f, axVar.m() + axVar.s);
    }

    @Override // cx
    public int getBoundRight() {
        ax axVar = this.a;
        if (axVar == null) {
            return -1;
        }
        return wz8.D(this.e, 18.0f, axVar.n() + axVar.s);
    }

    @Override // cx
    public int getLastLineBoundRight() {
        ax axVar = this.a;
        if (axVar == null) {
            return -1;
        }
        return wz8.D(this.e, 18.0f, axVar.o() + axVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return wz8.a(this);
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        ax axVar = this.a;
        if (axVar != null) {
            arrayList.add(axVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.a;
        if (axVar != null) {
            axVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.a;
        if (axVar != null) {
            axVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b == null || this.a == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.c, this.d);
        o.s(this.e, canvas, this, 0);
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
        ax axVar = this.a;
        if (axVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, axVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        uw uwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        bu5 bu5Var = this.e;
        bu5Var.getClass();
        this.c = cm.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                bu5Var.getClass();
                i3 = cm.M(8.0f);
                bu5Var.getClass();
                this.d = cm.M(16.0f);
            } else {
                bu5Var.getClass();
                this.d = cm.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            bu5 bu5Var2 = this.e;
            int h = wz8.h(bu5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            dy dyVar = this.f;
            uwVar = this;
            ax n = o.n(bu5Var2, uwVar, null, richText, h, 0, pageblocktitle2, (dyVar == null || !dyVar.K) ? Layout.Alignment.ALIGN_NORMAL : gib.a(), 0, this.f);
            uwVar.a = n;
            if (n != null) {
                bu5Var.getClass();
                i3 += uwVar.a.d.getHeight() + cm.M(16.0f);
                ax axVar = uwVar.a;
                axVar.s = uwVar.c;
                axVar.w = uwVar.d;
            }
        } else {
            uwVar = this;
            i3 = 1;
        }
        uwVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.e, this.f, motionEvent, this, this.a, this.c, this.d) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockTitle pageblocktitle) {
        this.b = pageblocktitle;
        requestLayout();
    }
}

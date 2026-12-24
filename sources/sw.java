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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sw extends View implements pyb, ax {
    public yw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final up5 e;
    public final ay f;

    public sw(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.e = up5Var;
        this.f = ayVar;
    }

    @Override // ax
    public int getBoundLeft() {
        yw ywVar = this.a;
        if (ywVar == null) {
            return -1;
        }
        return vu8.i(this.e, 18.0f, ywVar.m() + ywVar.s);
    }

    @Override // ax
    public int getBoundRight() {
        yw ywVar = this.a;
        if (ywVar == null) {
            return -1;
        }
        return vu8.D(this.e, 18.0f, ywVar.n() + ywVar.s);
    }

    @Override // ax
    public int getLastLineBoundRight() {
        yw ywVar = this.a;
        if (ywVar == null) {
            return -1;
        }
        return vu8.D(this.e, 18.0f, ywVar.o() + ywVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vu8.a(this);
    }

    @Override // pyb
    public final void j(ArrayList arrayList) {
        yw ywVar = this.a;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.a;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.a;
        if (ywVar != null) {
            ywVar.h(this);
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
        yw ywVar = this.a;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, ywVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        sw swVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        up5 up5Var = this.e;
        up5Var.getClass();
        this.c = bm.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                up5Var.getClass();
                i3 = bm.M(8.0f);
                up5Var.getClass();
                this.d = bm.M(16.0f);
            } else {
                up5Var.getClass();
                this.d = bm.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            up5 up5Var2 = this.e;
            int i4 = vu8.i(up5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            ay ayVar = this.f;
            swVar = this;
            yw n = o.n(up5Var2, swVar, null, richText, i4, 0, pageblocktitle2, (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : gcb.a(), 0, this.f);
            swVar.a = n;
            if (n != null) {
                up5Var.getClass();
                i3 += swVar.a.d.getHeight() + bm.M(16.0f);
                yw ywVar = swVar.a;
                ywVar.s = swVar.c;
                ywVar.w = swVar.d;
            }
        } else {
            swVar = this;
            i3 = 1;
        }
        swVar.setMeasuredDimension(size, i3);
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

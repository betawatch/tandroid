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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uv extends View implements drb, cw {
    public aw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final yl5 e;
    public final cx f;

    public uv(Activity activity, yl5 yl5Var, cx cxVar) {
        super(activity);
        this.e = yl5Var;
        this.f = cxVar;
    }

    @Override // cw
    public int getBoundLeft() {
        aw awVar = this.a;
        if (awVar == null) {
            return -1;
        }
        return yo8.h(this.e, 18.0f, awVar.m() + awVar.s);
    }

    @Override // cw
    public int getBoundRight() {
        aw awVar = this.a;
        if (awVar == null) {
            return -1;
        }
        return yo8.C(this.e, 18.0f, awVar.n() + awVar.s);
    }

    @Override // cw
    public int getLastLineBoundRight() {
        aw awVar = this.a;
        if (awVar == null) {
            return -1;
        }
        return yo8.C(this.e, 18.0f, awVar.o() + awVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return yo8.a(this);
    }

    @Override // drb
    public final void k(ArrayList arrayList) {
        aw awVar = this.a;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.a;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.a;
        if (awVar != null) {
            awVar.h(this);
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
        aw awVar = this.a;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, awVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        uv uvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        yl5 yl5Var = this.e;
        yl5Var.getClass();
        this.c = gl.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                yl5Var.getClass();
                i3 = gl.M(8.0f);
                yl5Var.getClass();
                this.d = gl.M(16.0f);
            } else {
                yl5Var.getClass();
                this.d = gl.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            yl5 yl5Var2 = this.e;
            int h = yo8.h(yl5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            cx cxVar = this.f;
            uvVar = this;
            aw n = o.n(yl5Var2, uvVar, null, richText, h, 0, pageblocktitle2, (cxVar == null || !cxVar.H) ? Layout.Alignment.ALIGN_NORMAL : m5b.a(), 0, this.f);
            uvVar.a = n;
            if (n != null) {
                yl5Var.getClass();
                i3 += uvVar.a.d.getHeight() + gl.M(16.0f);
                aw awVar = uvVar.a;
                awVar.s = uvVar.c;
                awVar.w = uvVar.d;
            }
        } else {
            uvVar = this;
            i3 = 1;
        }
        uvVar.setMeasuredDimension(size, i3);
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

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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pv extends View implements frb, cw {
    public final xl5 a;
    public final cx b;
    public aw c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public pv(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.a = xl5Var;
        this.b = cxVar;
    }

    @Override // cw
    public int getBoundLeft() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        return zo8.h(this.a, 18.0f, awVar.m() + awVar.s);
    }

    @Override // cw
    public int getBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        return zo8.C(this.a, 18.0f, awVar.n() + awVar.s);
    }

    @Override // cw
    public int getLastLineBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        return zo8.C(this.a, 18.0f, awVar.o() + awVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return zo8.a(this);
    }

    @Override // frb
    public final void k(ArrayList arrayList) {
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null || this.c == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.d, this.e);
        o.s(this.a, canvas, this, 0);
        this.c.d(canvas, this);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        aw awVar = this.c;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, awVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        pv pvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        xl5 xl5Var = this.a;
        xl5Var.getClass();
        this.d = gl.M(18.0f);
        xl5Var.getClass();
        this.e = gl.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            xl5 xl5Var2 = this.a;
            int h = zo8.h(xl5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            cx cxVar = this.b;
            pvVar = this;
            aw n = o.n(xl5Var2, pvVar, null, richText, h, 0, pageblocksubheader2, (cxVar == null || !cxVar.H) ? Layout.Alignment.ALIGN_NORMAL : n5b.a(), 0, this.b);
            pvVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + pvVar.e;
                int i4 = pvVar.e;
                i3 = height + i4;
                aw awVar = pvVar.c;
                awVar.s = pvVar.d;
                awVar.w = i4;
            } else {
                i3 = 0;
            }
        } else {
            pvVar = this;
            i3 = 1;
        }
        pvVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockSubheader pageblocksubheader) {
        this.f = pageblocksubheader;
        requestLayout();
    }
}

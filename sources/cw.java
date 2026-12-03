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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cw extends View implements xrb, pw {
    public final rm5 a;
    public final px b;
    public nw c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public cw(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.a = rm5Var;
        this.b = pxVar;
    }

    @Override // pw
    public int getBoundLeft() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        return np8.h(this.a, 18.0f, nwVar.m() + nwVar.s);
    }

    @Override // pw
    public int getBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        return np8.C(this.a, 18.0f, nwVar.n() + nwVar.s);
    }

    @Override // pw
    public int getLastLineBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        return np8.C(this.a, 18.0f, nwVar.o() + nwVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return np8.a(this);
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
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
        nw nwVar = this.c;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, nwVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        cw cwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        rm5 rm5Var = this.a;
        rm5Var.getClass();
        this.d = ol.M(18.0f);
        rm5Var.getClass();
        this.e = ol.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            rm5 rm5Var2 = this.a;
            int h = np8.h(rm5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            px pxVar = this.b;
            cwVar = this;
            nw n = o.n(rm5Var2, cwVar, null, richText, h, 0, pageblocksubheader2, (pxVar == null || !pxVar.H) ? Layout.Alignment.ALIGN_NORMAL : f6b.a(), 0, this.b);
            cwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + cwVar.e;
                int i4 = cwVar.e;
                i3 = height + i4;
                nw nwVar = cwVar.c;
                nwVar.s = cwVar.d;
                nwVar.w = i4;
            } else {
                i3 = 0;
            }
        } else {
            cwVar = this;
            i3 = 1;
        }
        cwVar.setMeasuredDimension(size, i3);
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

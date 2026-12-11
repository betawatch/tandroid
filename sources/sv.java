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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sv extends View implements kub, zw {
    public final jo5 a;
    public final zx b;
    public xw c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public sv(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
    }

    @Override // zw
    public int getBoundLeft() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        return zr8.h(this.a, 18.0f, xwVar.m() + xwVar.s);
    }

    @Override // zw
    public int getBoundRight() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        return zr8.C(this.a, 18.0f, xwVar.n() + xwVar.s);
    }

    @Override // zw
    public int getLastLineBoundRight() {
        xw xwVar = this.c;
        if (xwVar == null) {
            return -1;
        }
        return zr8.C(this.a, 18.0f, xwVar.o() + xwVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return zr8.a(this);
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d == null || this.c == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.e, this.f);
        o.s(this.a, canvas, this, 0);
        this.c.d(canvas, this);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        xw xwVar = this.c;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, xwVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        sv svVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        jo5 jo5Var = this.a;
        jo5Var.getClass();
        this.e = am.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = am.M(16.0f);
                i3 = am.M(8.0f);
            } else {
                this.f = am.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            jo5 jo5Var2 = this.a;
            int h = zr8.h(jo5Var2, 36.0f, size);
            int i4 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            zx zxVar = this.b;
            svVar = this;
            xw n = o.n(jo5Var2, svVar, null, richText, h, i4, pageblockkicker2, (zxVar == null || !zxVar.H) ? Layout.Alignment.ALIGN_NORMAL : u8b.a(), 0, this.b);
            svVar.c = n;
            if (n != null) {
                jo5Var.getClass();
                i3 += svVar.c.d.getHeight() + am.M(16.0f);
                xw xwVar = svVar.c;
                xwVar.s = svVar.e;
                xwVar.w = svVar.f;
            }
        } else {
            svVar = this;
            i3 = 1;
        }
        svVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockKicker pageblockkicker) {
        this.d = pageblockkicker;
        requestLayout();
    }
}

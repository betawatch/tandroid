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
public final class rw extends View implements kub, zw {
    public xw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final jo5 e;
    public final zx f;

    public rw(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.e = jo5Var;
        this.f = zxVar;
    }

    @Override // zw
    public int getBoundLeft() {
        xw xwVar = this.a;
        if (xwVar == null) {
            return -1;
        }
        return zr8.h(this.e, 18.0f, xwVar.m() + xwVar.s);
    }

    @Override // zw
    public int getBoundRight() {
        xw xwVar = this.a;
        if (xwVar == null) {
            return -1;
        }
        return zr8.C(this.e, 18.0f, xwVar.n() + xwVar.s);
    }

    @Override // zw
    public int getLastLineBoundRight() {
        xw xwVar = this.a;
        if (xwVar == null) {
            return -1;
        }
        return zr8.C(this.e, 18.0f, xwVar.o() + xwVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return zr8.a(this);
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        xw xwVar = this.a;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.a;
        if (xwVar != null) {
            xwVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.a;
        if (xwVar != null) {
            xwVar.h(this);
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
        xw xwVar = this.a;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, xwVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        rw rwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        jo5 jo5Var = this.e;
        jo5Var.getClass();
        this.c = am.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                jo5Var.getClass();
                i3 = am.M(8.0f);
                jo5Var.getClass();
                this.d = am.M(16.0f);
            } else {
                jo5Var.getClass();
                this.d = am.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            jo5 jo5Var2 = this.e;
            int h = zr8.h(jo5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            zx zxVar = this.f;
            rwVar = this;
            xw n = o.n(jo5Var2, rwVar, null, richText, h, 0, pageblocktitle2, (zxVar == null || !zxVar.H) ? Layout.Alignment.ALIGN_NORMAL : u8b.a(), 0, this.f);
            rwVar.a = n;
            if (n != null) {
                jo5Var.getClass();
                i3 += rwVar.a.d.getHeight() + am.M(16.0f);
                xw xwVar = rwVar.a;
                xwVar.s = rwVar.c;
                xwVar.w = rwVar.d;
            }
        } else {
            rwVar = this;
            i3 = 1;
        }
        rwVar.setMeasuredDimension(size, i3);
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

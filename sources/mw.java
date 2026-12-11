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
public final class mw extends View implements kub, zw {
    public final jo5 a;
    public final zx b;
    public xw c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public mw(Activity activity, jo5 jo5Var, zx zxVar) {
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
        xw xwVar = this.c;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, xwVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        mw mwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        jo5 jo5Var = this.a;
        jo5Var.getClass();
        this.d = am.M(18.0f);
        jo5Var.getClass();
        this.e = am.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            jo5 jo5Var2 = this.a;
            int h = zr8.h(jo5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            zx zxVar = this.b;
            mwVar = this;
            xw n = o.n(jo5Var2, mwVar, null, richText, h, 0, pageblocksubheader2, (zxVar == null || !zxVar.H) ? Layout.Alignment.ALIGN_NORMAL : u8b.a(), 0, this.b);
            mwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + mwVar.e;
                int i4 = mwVar.e;
                i3 = height + i4;
                xw xwVar = mwVar.c;
                xwVar.s = mwVar.d;
                xwVar.w = i4;
            } else {
                i3 = 0;
            }
        } else {
            mwVar = this;
            i3 = 1;
        }
        mwVar.setMeasuredDimension(size, i3);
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
